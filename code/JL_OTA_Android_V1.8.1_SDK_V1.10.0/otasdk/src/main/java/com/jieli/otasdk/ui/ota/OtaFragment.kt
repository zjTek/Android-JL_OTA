package com.jieli.otasdk.ui.ota


import android.Manifest
import android.annotation.SuppressLint
import android.bluetooth.BluetoothDevice
import android.content.ActivityNotFoundException
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.PopupWindow
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import android.content.SharedPreferences
import android.os.PowerManager
import android.view.inputmethod.EditorInfo
import java.io.FileWriter
import java.io.IOException
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.contract.ActivityResultContracts.StartActivityForResult
import androidx.core.content.ContextCompat
import androidx.core.app.ActivityCompat
import androidx.lifecycle.ViewModelProvider
import android.content.pm.PackageManager
import android.graphics.Rect
import androidx.recyclerview.widget.LinearLayoutManager
import kotlinx.coroutines.*
import java.io.File
import java.text.SimpleDateFormat
import java.util.*
import com.jieli.jl_bt_ota.constant.StateCode
import com.jieli.jl_bt_ota.interfaces.IActionCallback
import com.jieli.jl_bt_ota.model.base.BaseError
import com.jieli.jl_bt_ota.util.JL_Log
import com.jieli.otasdk.R
import com.jieli.otasdk.data.model.ota.OTAEnd
import com.jieli.otasdk.data.model.ota.OTAState
import com.jieli.otasdk.databinding.FragmentOtaBinding
import com.jieli.otasdk.ui.base.ContentActivity
import com.jieli.otasdk.ui.device.BaseBluetoothFragment
import com.jieli.otasdk.ui.dialog.DialogDownloadFile
import com.jieli.otasdk.ui.dialog.DialogOTA
import com.jieli.otasdk.ui.home.MainActivity
import com.jieli.otasdk.ui.qr_code.QrCodeFragment
import com.jieli.otasdk.util.AppUtil
import com.jieli.otasdk.util.DeviceUtil
import com.jieli.otasdk.util.PermissionUtil
import com.jieli.otasdk.util.UIHelper
import com.jieli.otasdk.util.getView
import permissions.dispatcher.NeedsPermission
import permissions.dispatcher.OnPermissionDenied
import permissions.dispatcher.OnShowRationale
import permissions.dispatcher.PermissionRequest
import permissions.dispatcher.RuntimePermissions


/**
 * 升级界面
 */
@RuntimePermissions
class OtaFragment : BaseBluetoothFragment() {

    private lateinit var binding: FragmentOtaBinding
    private lateinit var otaViewModel: OTAViewModel
    private lateinit var downloadFileViewModel: DownloadFileViewModel
    private lateinit var adapter: FileAdapter

    private lateinit var filePickerLauncher: ActivityResultLauncher<String>

    // Auto OTA variables
    private var isAutoOTAInProgress = false
    private var isOTAInProgress = false
    private var currentDeviceIndex = 0
    private var discoveredDevices = mutableListOf<BluetoothDevice>()
    private var scanAttempts = 0
    private val maxScanAttempts = 100
    private val scanDuration = 10000L // 10 seconds
    private var autoOTACoroutine: Job? = null

    // Log variables
    private val logBuffer = StringBuilder()
    private val maxLogLines = 1000 // Maximum number of log lines to keep in memory

    // SharedPreferences for BLE filter persistence
    private lateinit var sharedPreferences: SharedPreferences
    private val BLE_FILTER_KEY = "ble_filter_value"
    private val PREF_NAME = "ota_fragment_prefs"

    // Wake lock to keep screen on during auto-OTA
    private var wakeLock: PowerManager.WakeLock? = null
    private val WAKE_LOCK_TAG = "OTA::AutoOTAWakeLock"
    
    // Permission request codes
    private val REQUEST_BLUETOOTH_PERMISSIONS = 1001
    private val REQUEST_STORAGE_PERMISSION = 1002
    private val REQUEST_LOCATION_PERMISSION = 1003


    private val qrCodeLauncher = registerForActivityResult(StartActivityForResult()) { result ->
        if (null == result) return@registerForActivityResult
        if (result.resultCode == QrCodeFragment.QRCODE_HTTP) {
            val httpUrl = result.data?.getStringExtra(QrCodeFragment.QRCODE_HTTP_URL)
                ?: return@registerForActivityResult
            showDownloadDialog()
            downloadFileViewModel.downloadFile(httpUrl)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        FragmentOtaBinding.inflate(inflater, container, false).also {
            binding = it
            return it.root
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        filePickerLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) {
            it?.let { uri ->
                UIHelper.showSaveFileDialog(
                    requireContext(),
                    childFragmentManager,
                    uri,
                    object : IActionCallback<Boolean> {
                        override fun onSuccess(message: Boolean?) {
                            otaViewModel.readFileList()
                        }

                        override fun onError(error: BaseError?) {

                        }
                    })
            }
        }
        otaViewModel = ViewModelProvider(requireActivity())[OTAViewModel::class.java]
        downloadFileViewModel =
            ViewModelProvider(requireActivity())[DownloadFileViewModel::class.java]
        
        // Initialize SharedPreferences
        sharedPreferences = requireContext().getSharedPreferences(PREF_NAME, android.content.Context.MODE_PRIVATE)
        
        initUI()
        observeCallback()
        updateOTAConnectionUI(otaViewModel.isConnected(), otaViewModel.getConnectedDevice())

        setupKeyboardListener()
    }

    private fun setupKeyboardListener() {
        binding.root.viewTreeObserver.addOnGlobalLayoutListener {
            val r = Rect()
            binding.root.getWindowVisibleDisplayFrame(r)
            val screenHeight = binding.root.rootView.height
            val keypadHeight = screenHeight - r.bottom

            if (keypadHeight > screenHeight * 0.15) {
                // Keyboard is visible
            } else {
                // Keyboard is hidden
                binding.etBleFilter.clearFocus()
//                val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
//                imm.hideSoftInputFromWindow(editText.windowToken, 0)
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        JL_Log.i(TAG, "onDestroy", "=== Fragment Destroyed ===")
        JL_Log.i(TAG, "onDestroy", "Stopping auto OTA process if running")

        // Stop auto OTA process if running
        isAutoOTAInProgress = false
        autoOTACoroutine?.cancel()
        otaViewModel.destroy()

        // Release wake lock if still held
        releaseWakeLock()

        // Dismiss EditText
        dismissEditText()

        JL_Log.i(TAG, "onDestroy", "Cleanup completed")
    }
    
    override fun onPause() {
        super.onPause()
        // Dismiss EditText when fragment is paused
        dismissEditText()
    }
    
    override fun onResume() {
        super.onResume()
        // Check if EditText has focus when resuming and clear if keyboard is not visible
        otaViewModel.readFileList()
    }

    @NeedsPermission(Manifest.permission.CAMERA)
    fun toQrScanFragment() {
        ContentActivity.startContentActivity(
            requireContext(),
            QrCodeFragment::class.java.canonicalName, launcher = qrCodeLauncher
        )
    }

    @OnShowRationale(Manifest.permission.CAMERA)
    fun showRelationForCamera(request: PermissionRequest?) {
        request?.proceed()
    }

    @OnPermissionDenied(Manifest.permission.CAMERA)
    fun onCameraDenied() {
        JL_Log.w(TAG, "onCameraDenied", "")
    }

    @NeedsPermission(Manifest.permission.ACCESS_FINE_LOCATION)
    fun startAutoOTAWithLocationPermission() {
        JL_Log.i(
            TAG,
            "startAutoOTAWithLocationPermission",
            "Location permission granted. Starting auto OTA process"
        )
        addLogMessage("Location permission granted. Starting auto OTA process...")
        startAutoOTAProcess()
    }

    @NeedsPermission(
        Manifest.permission.BLUETOOTH_SCAN,
        Manifest.permission.BLUETOOTH_CONNECT
    )
    fun startAutoOTAWithBluetoothPermission() {
        JL_Log.i(
            TAG,
            "startAutoOTAWithBluetoothPermission",
            "Bluetooth permissions granted. Now checking location permissions"
        )
        addLogMessage("蓝牙权限已获取，正在检查定位权限...")
        // After Bluetooth permissions are granted, check location permissions
        checkLocationPermissionAndStart()
    }

    @OnShowRationale(Manifest.permission.ACCESS_FINE_LOCATION)
    fun showRationaleForLocation(request: PermissionRequest?) {
        JL_Log.i(TAG, "showRationaleForLocation", "Showing rationale for location permission")
        addLogMessage("Location permission is required to scan for BLE devices")
        showTips("Location permission is required to scan for BLE devices. Please grant permission to continue.")
        request?.proceed()
    }

    @OnPermissionDenied(Manifest.permission.ACCESS_FINE_LOCATION)
    fun onLocationDenied() {
        JL_Log.w(TAG, "onLocationDenied", "Location permission denied by user")
        addLogMessage("ERROR: Location permission denied. Cannot start BLE scanning")
        addLogMessage("Please grant location permissions in Settings to scan for BLE devices")
        showTips("Location permission denied. Please grant location permissions in Settings to scan for BLE devices.")
    }

    @OnShowRationale(
        Manifest.permission.BLUETOOTH_SCAN,
        Manifest.permission.BLUETOOTH_CONNECT
    )
    fun showRationaleForBluetooth(request: PermissionRequest?) {
        JL_Log.i(TAG, "showRationaleForBluetooth", "Showing rationale for Bluetooth permissions")
        addLogMessage("Bluetooth permissions are required to connect and communicate with devices")
        showTips("Bluetooth permissions are required to connect and communicate with devices. Please grant permissions to continue.")
        request?.proceed()
    }

    @OnPermissionDenied(
        Manifest.permission.BLUETOOTH_SCAN,
        Manifest.permission.BLUETOOTH_CONNECT
    )
    fun onBluetoothDenied() {
        JL_Log.w(TAG, "onBluetoothDenied", "Bluetooth permissions denied by user")
        addLogMessage("ERROR: Bluetooth permissions denied. Cannot connect to devices")
        addLogMessage("Please grant Bluetooth permissions in Settings to connect to devices")
        showTips("Bluetooth permissions denied. Please grant Bluetooth permissions in Settings to connect to devices.")
    }

    private fun initUI() {
        binding.viewTopBar.tvTopTitle.text = getString(R.string.upgrade)

        adapter = FileAdapter(false, mutableListOf())
        adapter.setOnItemClickListener { _, _, position ->
            adapter.setSelectedIndex(position)
        }
        adapter.setOnItemLongClickListener { _, view1, position ->
            val file = this@OtaFragment.adapter.data[position]
            if (this@OtaFragment.adapter.isSelectedFile(file)) return@setOnItemLongClickListener false
            val view = requireContext().getView(R.layout.dialog_file_operation)
            val popupWindow = PopupWindow(
                view,
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT
            )
            popupWindow.isOutsideTouchable = true
            popupWindow.showAsDropDown(view1, 0, -100, Gravity.END or Gravity.BOTTOM)
            view.findViewById<TextView>(R.id.tv_delete_file).setOnClickListener {
                if (file.exists()) {
                    file.delete()
                }
                popupWindow.dismiss()
                otaViewModel.readFileList()
            }
            return@setOnItemLongClickListener true
        }
        adapter.setEmptyView(requireContext().getView(R.layout.view_file_empty))
        binding.rvFileList.layoutManager = LinearLayoutManager(requireContext())
        binding.rvFileList.adapter = adapter

        binding.ibtnFileOperation.setOnClickListener { view ->
            checkStoragePermissionAndLaunchFilePicker()
        }
        binding.btnUpgrade.setOnClickListener {
            if (isAutoOTAInProgress) {
                // If process is running, stop it
                stopAutoOTAProcess()
            } else {
                // If process is not running, check permissions first
                checkBluetoothAndLocationPermissionsAndStartOTA()
            }
        }
        
        // Setup log buttons
        binding.btnSaveLog.setOnClickListener {
            saveLogToFile()
        }
        
        binding.btnClearLog.setOnClickListener {
            clearLog()
        }
        
        // Initialize logging display
        addLogMessage("Auto OTA Fragment initialized")
        addLogMessage("Ready to start auto OTA process")
        
        // Initialize OTA status
        updateOTAStatus("OTA状态: 空闲")

        // Restore saved BLE filter
        val savedFilter = restoreBleFilter()
        if (savedFilter.isNotEmpty()) {
            binding.etBleFilter.setText(savedFilter)
            addLogMessage("已恢复上次的BLE过滤名称: $savedFilter")
        }

        // Setup EditText to ensure keyboard shows up when tapped
        setupEditText()
        
        // Setup touch outside to clear focus
        setupTouchOutsideToClearFocus()
        
        // Setup keyboard visibility listener
        // Temporarily disabled - might be causing focus issues
        // setupKeyboardVisibilityListener()
    }

    @SuppressLint("MissingPermission")
    private fun observeCallback() {
        otaViewModel.fileListMLD.observe(viewLifecycleOwner) { fileList ->
            JL_Log.i(TAG, "fileListMLD", "file size ---> ${fileList.size}")
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                fileList.sortWith { o1, o2 ->
                    if (o1.lastModified() > o2.lastModified()) {
                        -1
                    } else {
                        1
                    }
                }
            }
            adapter.onUpdateDataList(fileList)
            adapter.setList(fileList)
        }
        otaViewModel.otaConnectionMLD.observe(viewLifecycleOwner) { otaConnection ->
            JL_Log.i(TAG, "otaConnectionMLD", "Connection state: ${otaConnection.state}")
            JL_Log.i(
                TAG,
                "otaConnectionMLD",
                "Device: ${otaConnection.device?.name ?: otaConnection.device?.address ?: "Unknown"}"
            )
            addLogMessage("Is connected: ${otaConnection.state == StateCode.CONNECTION_OK}")
            updateOTAConnectionUI(
                otaConnection.state == StateCode.CONNECTION_OK,
                otaConnection.device
            )

            // Check if we're waiting for connection and device is now connected
            if (!isOTAInProgress && otaConnection.state == StateCode.CONNECTION_OK) {
                JL_Log.i(TAG, "otaConnectionMLD", "Device connected! Checking if OTA can start...")

                // Only start OTA if not already in progress
                JL_Log.i(TAG, "otaConnectionMLD", "OTA not in progress. Starting OTA process...")
                addLogMessage("OTA not in progress. Starting OTA process...")
                isOTAInProgress = true
                startOTAOnConnectedDevice(otaConnection.device)
            }
        }
        otaViewModel.mandatoryUpgradeMLD.observe(viewLifecycleOwner) { device ->
            JL_Log.d(
                TAG, "mandatoryUpgrade", "device : ${
                    AppUtil.printBtDeviceInfo(device)
                }"
            )
            // No need to switch fragments since we only show OtaFragment
            if (!otaViewModel.isOTA()) {
                showTips(getString(R.string.device_must_mandatory_upgrade))
            }
        }
        otaViewModel.otaStateMLD.observe(viewLifecycleOwner) { otaState ->
            otaState?.let {
                JL_Log.i(TAG, "otaStateMLD", "OTA State: ${otaState.state}")

                when (otaState.state) {
                    OTAState.OTA_STATE_START -> { //OTA开始
                        JL_Log.i(TAG, "otaStateMLD", "OTA started")
                        addLogMessage("OTA started")
                        isOTAInProgress = true
                        updateOTAStatus("OTA状态: 开始升级")
                    }

                    OTAState.OTA_STATE_WORKING -> { //OTA进行中
                        val otaWorking = otaState as com.jieli.otasdk.data.model.ota.OTAWorking
                        JL_Log.i(
                            TAG,
                            "otaStateMLD",
                            "OTA working. Progress: ${otaWorking.progress}%"
                        )
                        // Don't add progress to log, show in status area instead
                        updateOTAStatus("OTA状态: 升级中 ${otaWorking.progress}%")
                    }

                    OTAState.OTA_STATE_IDLE -> { //OTA结束
                        val otaEnd = otaState as OTAEnd
                        JL_Log.i(
                            TAG,
                            "otaStateMLD",
                            "OTA completed. Error code: ${otaEnd.code}, Message: ${otaEnd.message}"
                        )
                        addLogMessage("OTA completed. Error code: ${otaEnd.code}, Message: ${otaEnd.message}")
                        isOTAInProgress = false
                        updateOTAStatus("OTA状态: 升级完成",)
//                        updateConnectedDeviceInfo(
//                            otaViewModel.isDeviceConnected(otaEnd.device),
//                            otaEnd.device
//                        )

                        // If auto OTA is in progress, move to next device
                        if (isAutoOTAInProgress) {
                            val device = otaEnd.device
                            if (device != null) {
                                JL_Log.i(
                                    TAG,
                                    "otaStateMLD",
                                    "Auto OTA in progress. Moving to next device..."
                                )
                                addLogMessage("Auto OTA in progress. Moving to next device...")
                                onOTACompleted(device)
                            } else {
                                JL_Log.w(
                                    TAG,
                                    "otaStateMLD",
                                    "Auto OTA in progress but device is null. Cannot move to next device."
                                )
                                addLogMessage("WARNING: Auto OTA in progress but device is null. Cannot move to next device.")
                            }
                        }
                    }
                }
            }
        }
    }


    private fun startAutoOTAProcess() {
        JL_Log.i(TAG, "startAutoOTAProcess", "=== Starting Auto OTA Process ===")
        addLogMessage("=== Starting Auto OTA Process ===")

        if (isAutoOTAInProgress) {
            JL_Log.w(TAG, "startAutoOTAProcess", "Auto OTA process is already running")
            showTips("Auto OTA process is already running")
            return
        }

        val bleFilter = binding.etBleFilter.text.toString()
        val pathList = adapter.getSelectedItems()

        JL_Log.i(TAG, "startAutoOTAProcess", "BLE Filter: '$bleFilter'")
        JL_Log.i(TAG, "startAutoOTAProcess", "Selected files count: ${pathList.size}")
        addLogMessage("BLE Filter: '$bleFilter'")
        addLogMessage("Selected files count: ${pathList.size}")

        // Validation
        if (bleFilter.isEmpty()) {
            JL_Log.w(TAG, "startAutoOTAProcess", "Validation failed: BLE filter name is empty")
            showTips("请输入BLE过滤名称")
            return
        }

        if (pathList.isEmpty()) {
            JL_Log.w(TAG, "startAutoOTAProcess", "Validation failed: No OTA file selected")
            showTips(getString(R.string.ota_please_chose_file))
            return
        }

        // Check if BLE filter name matches OTA file name
        val filePath = pathList[0]
        val fileName = File(filePath).name
        JL_Log.i(TAG, "startAutoOTAProcess", "OTA File: '$fileName'")
        addLogMessage("OTA File: '$fileName'")

        if (!fileName.contains(bleFilter.trim(), ignoreCase = true)) {
            JL_Log.w(
                TAG,
                "startAutoOTAProcess",
                "Validation failed: BLE filter '$bleFilter' does not match file '$fileName'"
            )
            showTips("过滤名称 '$bleFilter' 与OTA文件不匹配 '$fileName'")
            return
        }

        // Start auto OTA process
        JL_Log.i(
            TAG,
            "startAutoOTAProcess",
            "All validations passed. Initializing auto OTA process..."
        )
        addLogMessage("All validations passed. Initializing auto OTA process...")
        isAutoOTAInProgress = true
        currentDeviceIndex = 0
        discoveredDevices.clear()
        scanAttempts = 0

        updateOTABtn(false) // Update button state
        updateOTAStatus("自动OTA: 搜索设备中...")
        
        // Acquire wake lock to keep screen on during auto-OTA
        acquireWakeLock()
        
        JL_Log.i(TAG, "startAutoOTAProcess", "Auto OTA process initialized successfully")
        addLogMessage("Auto OTA process initialized successfully")
        startAutoScan()
    }

    private fun startAutoScan() {
        JL_Log.i(TAG, "startAutoScan", "=== Starting BLE Device Scan ===")
        JL_Log.i(
            TAG,
            "startAutoScan",
            "Current scan attempt: $scanAttempts, Max attempts: $maxScanAttempts"
        )
        addLogMessage("=== Starting BLE Device Scan ===")
        addLogMessage("Current scan attempt: $scanAttempts, Max attempts: $maxScanAttempts")

        if (scanAttempts >= maxScanAttempts) {
            addLogMessage("未发现目标设备，自动升级结束")
            isAutoOTAInProgress = false
            updateOTAStatus("自动OTA: 未发现目标设备，已结束")
            updateOTABtn(false) // Re-enable button
            
            // Release wake lock when auto-OTA ends due to no devices found
            releaseWakeLock()
            return
        }

        scanAttempts++
        JL_Log.i(TAG, "startAutoScan", "Starting scan attempt $scanAttempts/$maxScanAttempts")
        JL_Log.i(TAG, "startAutoScan", "Scan duration: ${scanDuration}ms")
        addLogMessage("设备搜索中 (尝试次数 $scanAttempts/$maxScanAttempts)...")

        // Start BLE scan
        val scanStarted = otaViewModel.startScan(scanDuration)
        JL_Log.i(TAG, "startAutoScan", "BLE scan started: $scanStarted")

        // Stop scan after 10 seconds
        Handler(Looper.getMainLooper()).postDelayed({
            JL_Log.i(
                TAG,
                "startAutoScan",
                "Scan timeout reached. Stopping scan and processing devices..."
            )
            stopScanAndProcessDevices()
        }, scanDuration)
    }

    @SuppressLint("MissingPermission")
    private fun stopScanAndProcessDevices() {
        JL_Log.i(TAG, "stopScanAndProcessDevices", "=== Processing Scan Results ===")

        otaViewModel.stopScan()
        JL_Log.i(TAG, "stopScanAndProcessDevices", "BLE scan stopped")

        // Get discovered devices (this would need to be implemented in the ViewModel)
        // For now, we'll simulate getting devices
        val devices = getDiscoveredDevices()
        JL_Log.i(TAG, "stopScanAndProcessDevices", "Discovered devices count: ${devices.size}")
        addLogMessage("找到设备数量: ${devices.size}")

        if (devices.isEmpty()) {
            JL_Log.w(TAG, "stopScanAndProcessDevices", "No devices found in this scan attempt")
            addLogMessage("设备未发现. 准备进行下一次搜索...")
            if (isAutoOTAInProgress) {
                startAutoScan()
            }
        } else {
            // Add new devices to discovered devices list
            discoveredDevices.clear()
            discoveredDevices.addAll(devices)
            currentDeviceIndex = 0

            // Log each discovered device
            devices.forEachIndexed { index, device ->
                JL_Log.i(
                    TAG,
                    "stopScanAndProcessDevices",
                    "Device $index: ${device.name ?: "Unknown"} (${device.address})"
                )
                addLogMessage("Device $index: ${device.name ?: "Unknown"} (${device.address})")
            }

            updateOTAStatus("自动OTA: 发现 ${devices.size} 个设备，准备升级...")
            addLogMessage("共发现 ${devices.size} 设备. 准备升级...")
            JL_Log.i(TAG, "stopScanAndProcessDevices", "Starting OTA process on new devices")
            startOTAOnNextDevice()
        }
    }

    @SuppressLint("MissingPermission")
    private fun getDiscoveredDevices(): List<BluetoothDevice> {
        // Get discovered devices from the ViewModel
        val devices = otaViewModel.getDiscoveredDevices()
        JL_Log.i(TAG, "getDiscoveredDevices", "Retrieved ${devices.size} discovered devices")

        // Filter devices based on BLE filter name if provided
        val bleFilter = binding.etBleFilter.text.toString()
        if (bleFilter.isNotEmpty()) {
            val filteredDevices = devices.filter { device ->
                val deviceName = device.name ?: ""
                deviceName == bleFilter
            }
            JL_Log.i(
                TAG,
                "getDiscoveredDevices",
                "Filtered to ${filteredDevices.size} devices matching filter '$bleFilter'"
            )
            return filteredDevices
        }

        return devices
    }

    private fun checkLocationPermissionAndStart() {
        JL_Log.i(
            TAG,
            "checkLocationPermissionAndStart",
            "Requesting location permissions before starting auto OTA"
        )
        addLogMessage("请求定位权限以开始设备搜索...")
        // Use permission dispatcher to request location permission
        // Note: This function is generated by PermissionsDispatcher
        // If it doesn't exist, clean and rebuild the project
        startAutoOTAWithLocationPermissionWithPermissionCheck()
    }

    private fun checkBluetoothPermissionAndStart() {
        JL_Log.i(
            TAG,
            "checkBluetoothPermissionAndStart",
            "Requesting Bluetooth permissions before starting auto OTA"
        )
        addLogMessage("请求蓝牙权限以连接设备...")

        // Check if Bluetooth permissions are already granted
        if (hasBluetoothPermissions()) {
            JL_Log.i(TAG, "checkBluetoothPermissionAndStart", "Bluetooth permissions already granted")
            addLogMessage("蓝牙权限已获取，正在检查定位权限...")
            checkLocationPermissionAndStart()
        } else {
            // Request Bluetooth permissions
            requestBluetoothPermissions()
        }
    }

    /**
     * Check storage permission and launch file picker
     */
    private fun checkStoragePermissionAndLaunchFilePicker() {
        JL_Log.i(TAG, "checkStoragePermissionAndLaunchFilePicker", "Checking storage permission for file picker")
        addLogMessage("检查存储权限以选择文件...")
        
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU && 
            !PermissionUtil.hasReadStoragePermission(requireContext())) {
            // Request storage permission
            requestStoragePermission()
        } else {
            // Permission already granted or not needed, launch file picker
            launchFilePicker()
        }
    }

    /**
     * Check Bluetooth and Location permissions before starting OTA
     */
    private fun checkBluetoothAndLocationPermissionsAndStartOTA() {
        JL_Log.i(TAG, "checkBluetoothAndLocationPermissionsAndStartOTA", "Checking permissions before starting OTA")
        addLogMessage("检查蓝牙和定位权限以开始OTA...")
        
        // First check Bluetooth permissions
        if (!hasBluetoothPermissions()) {
            JL_Log.i(TAG, "checkBluetoothAndLocationPermissionsAndStartOTA", "Bluetooth permissions not granted, requesting...")
            addLogMessage("请求蓝牙权限...")
            requestBluetoothPermissions()
            return
        }
        
        // Then check Location permissions
        if (!PermissionUtil.hasLocationPermission(requireContext())) {
            JL_Log.i(TAG, "checkBluetoothAndLocationPermissionsAndStartOTA", "Location permissions not granted, requesting...")
            addLogMessage("请求定位权限...")
            requestLocationPermission()
            return
        }
        
        // All permissions granted, start OTA process
        JL_Log.i(TAG, "checkBluetoothAndLocationPermissionsAndStartOTA", "All permissions granted, starting OTA process")
        addLogMessage("所有权限已获取，开始OTA流程...")
        startAutoOTAProcess()
    }

    /**
     * Launch file picker
     */
    private fun launchFilePicker() {
        try {
            JL_Log.i(TAG, "launchFilePicker", "Launching file picker")
            addLogMessage("启动文件选择器...")
            // "application/octet-stream" 在小米手机有兼容性问题，需要用 "application/*" 或者 "*/*"
            filePickerLauncher.launch("application/*")
        } catch (e: ActivityNotFoundException) {
            JL_Log.e(TAG, "launchFilePicker", "Failed to launch file picker: ${e.message}")
            addLogMessage("启动文件选择器失败: ${e.message}")
            showTips(getString(R.string.read_file_failed))
        }
    }

    /**
     * Request storage permission
     */
    private fun requestStoragePermission() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
            val permissions = arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
            requestPermissions(permissions, REQUEST_STORAGE_PERMISSION)
        }
    }

    /**
     * Request location permission
     */
    private fun requestLocationPermission() {
        val permissions = arrayOf(
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION
        )
        requestPermissions(permissions, REQUEST_LOCATION_PERMISSION)
    }
    
    private fun hasBluetoothPermissions(): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.BLUETOOTH_SCAN) == PackageManager.PERMISSION_GRANTED &&
                   ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.BLUETOOTH_CONNECT) == PackageManager.PERMISSION_GRANTED
        } else {
            true
        }
    }
    
    private fun requestBluetoothPermissions() {
        val permissions = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            arrayOf(
                Manifest.permission.BLUETOOTH_SCAN,
                Manifest.permission.BLUETOOTH_CONNECT
            )
        } else {
            emptyArray<String>()
        }

        if (permissions.isEmpty()) {
            // No permissions to request
            JL_Log.i(TAG, "requestBluetoothPermissions", "No Bluetooth permissions to request on this Android version")
            addLogMessage("蓝牙权限不需要请求，正在检查定位权限...")
            checkLocationPermissionAndStart()
            return
        }

        // Check if we should show rationale
        if (shouldShowRequestPermissionRationale(Manifest.permission.BLUETOOTH_SCAN) ||
            shouldShowRequestPermissionRationale(Manifest.permission.BLUETOOTH_CONNECT)) {
            showRationaleForBluetooth(null)
        } else {
            // Request permissions
            requestPermissions(permissions, REQUEST_BLUETOOTH_PERMISSIONS)
        }
    }
    
    override fun shouldShowRequestPermissionRationale(permission: String): Boolean {
        return ActivityCompat.shouldShowRequestPermissionRationale(requireActivity(), permission)
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        
        when (requestCode) {
            REQUEST_STORAGE_PERMISSION -> {
                if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    JL_Log.i(TAG, "onRequestPermissionsResult", "Storage permission granted")
                    addLogMessage("存储权限已获取，启动文件选择器...")
                    launchFilePicker()
                } else {
                    JL_Log.w(TAG, "onRequestPermissionsResult", "Storage permission denied")
                    addLogMessage("存储权限被拒绝，无法选择文件")
                    showTips("需要存储权限才能选择文件")
                }
            }
            REQUEST_LOCATION_PERMISSION -> {
                if (grantResults.isNotEmpty() && grantResults.all { it == PackageManager.PERMISSION_GRANTED }) {
                    JL_Log.i(TAG, "onRequestPermissionsResult", "Location permission granted")
                    addLogMessage("定位权限已获取，开始OTA流程...")
                    startAutoOTAProcess()
                } else {
                    JL_Log.w(TAG, "onRequestPermissionsResult", "Location permission denied")
                    addLogMessage("定位权限被拒绝，无法扫描BLE设备")
                    showTips("需要定位权限才能扫描BLE设备")
                }
            }
            REQUEST_BLUETOOTH_PERMISSIONS -> {
                if (grantResults.isNotEmpty() && grantResults.all { it == PackageManager.PERMISSION_GRANTED }) {
                    JL_Log.i(TAG, "onRequestPermissionsResult", "Bluetooth permissions granted")
                    addLogMessage("蓝牙权限已获取，检查定位权限...")
                    checkLocationPermissionAndStart()
                } else {
                    JL_Log.w(TAG, "onRequestPermissionsResult", "Bluetooth permissions denied")
                    addLogMessage("蓝牙权限被拒绝，无法连接设备")
                    showTips("需要蓝牙权限才能连接设备")
                }
            }
        }
    }

    @SuppressLint("MissingPermission")
    private fun startOTAOnConnectedDevice(device: BluetoothDevice?) {
        JL_Log.i(TAG, "startOTAOnConnectedDevice", "=== Starting OTA on Connected Device ===")
        JL_Log.i(
            TAG,
            "startOTAOnConnectedDevice",
            "Device: ${device?.name ?: device?.address ?: "Unknown"}"
        )
        addLogMessage("=== Starting OTA on Connected Device ===")
        addLogMessage("Device: ${device?.name ?: device?.address ?: "Unknown"}")

        if (device == null) {
            JL_Log.w(TAG, "startOTAOnConnectedDevice", "Device is null, cannot start OTA")
            addLogMessage("ERROR: Device is null, cannot start OTA")
            return
        }

        // Get the selected OTA file
        val pathList = adapter.getSelectedItems()
        if (pathList.isEmpty()) {
            JL_Log.w(TAG, "startOTAOnConnectedDevice", "No OTA file selected")
            addLogMessage("ERROR: No OTA file selected")
            showTips(getString(R.string.ota_please_chose_file))
            return
        }

        val filePath = pathList[0]
        JL_Log.i(TAG, "startOTAOnConnectedDevice", "Starting OTA with file: $filePath")
        addLogMessage("Starting OTA with file: $filePath")


        // Set OTA in progress flag
        isOTAInProgress = true
        JL_Log.i(TAG, "startOTAOnConnectedDevice", "Set OTA in progress flag")
        addLogMessage("Set OTA in progress flag")
        updateOTAStatus("OTA状态: 准备升级设备 ${device.name ?: device.address}")

        // Start OTA on the connected device
        otaViewModel.startOTA(filePath)
    }

    @SuppressLint("MissingPermission")
    private fun startOTAOnNextDevice() {
        JL_Log.i(TAG, "startOTAOnNextDevice", "=== Processing Next Device ===")
        JL_Log.i(
            TAG,
            "startOTAOnNextDevice",
            "Current device index: $currentDeviceIndex, Total devices: ${discoveredDevices.size}"
        )
        addLogMessage("=== Processing Next Device ===")
        addLogMessage("Current device index: $currentDeviceIndex, Total devices: ${discoveredDevices.size}")

        if (currentDeviceIndex >= discoveredDevices.size) {
            // All devices processed, start scanning again
            JL_Log.i(
                TAG,
                "startOTAOnNextDevice",
                "All devices processed. Starting new scan cycle..."
            )
            addLogMessage("All devices processed. Starting new scan cycle...")
            showTips("All devices updated. Starting new scan...")
            currentDeviceIndex = 0
            discoveredDevices.clear()
            // Don't clear processedDevices to avoid re-processing the same devices
            scanAttempts = 0
            startAutoScan()
            return
        }

        val device = discoveredDevices[currentDeviceIndex]
        val deviceAddress = device.address


        JL_Log.i(
            TAG,
            "startOTAOnNextDevice",
            "Processing device: ${device.name ?: "Unknown"} (${device.address})"
        )
        addLogMessage("连接设备 ${device.name ?: device.address}...")

        // Connect to device and start OTA
        connectAndStartOTA(device)
    }

    @SuppressLint("MissingPermission")
    private fun connectAndStartOTA(device: BluetoothDevice) {
        JL_Log.i(TAG, "connectAndStartOTA", "=== Connecting to Device ===")
        JL_Log.i(
            TAG,
            "connectAndStartOTA",
            "Device: ${device.name ?: "Unknown"} (${device.address})"
        )

        // Set waiting flag to wait for connection confirmation
        JL_Log.i(
            TAG,
            "connectAndStartOTA",
            "Set waiting flag. Waiting for connection confirmation..."
        )

        // Connect to the device
        val connected = otaViewModel.connectDevice(device)
        JL_Log.i(TAG, "connectAndStartOTA", "Connection attempt result: $connected")

        if (connected) {
            JL_Log.i(
                TAG,
                "connectAndStartOTA",
                "Connection initiated successfully. Waiting for connection confirmation..."
            )
            addLogMessage("Connection initiated successfully. Waiting for connection confirmation...")
            // OTA will start when connection is confirmed in the observer
        } else {
            JL_Log.w(TAG, "connectAndStartOTA", "Failed to initiate connection to device")
            addLogMessage("ERROR: Failed to initiate connection to device")

            // Move to next device without calling onOTACompleted to avoid duplicate processing
            currentDeviceIndex++
            JL_Log.i(
                TAG,
                "connectAndStartOTA",
                "Moving to next device due to connection failure. New index: $currentDeviceIndex"
            )
            addLogMessage("Moving to next device due to connection failure. New index: $currentDeviceIndex")

            // Start OTA on next device after a short delay
            Handler(Looper.getMainLooper()).postDelayed({
                JL_Log.i(
                    TAG,
                    "connectAndStartOTA",
                    "Delay completed. Starting next device processing..."
                )
                addLogMessage("Delay completed. Starting next device processing...")
                startOTAOnNextDevice()
            }, 2000) // 2 seconds delay
        }
    }

    @SuppressLint("MissingPermission")
    private fun onOTACompleted(device: BluetoothDevice) {
        JL_Log.i(TAG, "onOTACompleted", "=== OTA Process Completed ===")
        JL_Log.i(TAG, "onOTACompleted", "Device: ${device.name ?: "Unknown"} (${device.address})")

        // Disconnect current device
        JL_Log.i(TAG, "onOTACompleted", "Disconnecting from device")
        addLogMessage("断开连接")
        otaViewModel.disconnectDevice(device)
        // Reset scan attempts for new search
        scanAttempts = 0
        JL_Log.i(TAG, "onOTACompleted", "Reset scan attempts for new device search")
        addLogMessage("Reset scan attempts for new device search")

        // Search for devices again after a short delay
        addLogMessage("Scheduling new device search in 2000ms")
        Handler(Looper.getMainLooper()).postDelayed({
            JL_Log.i(TAG, "onOTACompleted", "Delay completed. Starting new device search...")
            addLogMessage("搜索结束. 准备进行下一次搜索...")
            startAutoScan()
        }, 2000) // 2 seconds delay
    }

    private fun updateOTABtn(isConnected: Boolean) {
        binding.btnUpgrade.let {
            // Disable button when auto OTA process is running
            it.visibility = if (otaViewModel.isOTA()) {
                View.INVISIBLE
            } else {
                View.VISIBLE
            }

            // Update button appearance and text based on state
            if (isAutoOTAInProgress) {
                it.setBackgroundResource(R.drawable.background_button)
                it.setTextColor(ContextCompat.getColor(requireContext(), R.color.gray_484848))
                it.text = "停止自动OTA"
            } else {
                it.setBackgroundResource(R.drawable.bg_btn_upgrade)
                it.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))
                it.text = "开始自动OTA"
            }
        }
    }


    private fun addLogMessage(message: String) {
        val timestamp = java.text.SimpleDateFormat("HH:mm:ss", java.util.Locale.getDefault()).format(java.util.Date())
        val logMessage = "[$timestamp] $message"
        
        // Add to log buffer
        synchronized(logBuffer) {
            logBuffer.append(logMessage).append("\n")
            
            // Limit log buffer size to prevent memory issues
            val lines = logBuffer.toString().split("\n")
            if (lines.size > maxLogLines) {
                val newLines = lines.drop(lines.size - maxLogLines)
                logBuffer.clear()
                logBuffer.append(newLines.joinToString("\n"))
            }
        }
        
        // Update UI on main thread
        if (isFragmentValid) {
            Handler(Looper.getMainLooper()).post {
                updateLogDisplay()
            }
        }
    }

    private fun updateLogDisplay() {
        if (!isFragmentValid) return
        
        val logText = synchronized(logBuffer) { logBuffer.toString() }
        binding.tvLogsContent.text = logText
        
        // Auto-scroll to bottom
        binding.svLogContent.post {
            binding.svLogContent.fullScroll(ScrollView.FOCUS_DOWN)
        }
    }
    
    private fun clearLog() {
        synchronized(logBuffer) {
            logBuffer.clear()
        }
        addLogMessage("日志已清空")
    }
    
    private fun saveLogToFile() {
        try {
            val timestamp = java.text.SimpleDateFormat("yyyyMMdd_HHmmss", java.util.Locale.getDefault()).format(java.util.Date())
            val fileName = "ota_log_$timestamp.txt"
            
            // Get external files directory
            val externalDir = requireContext().getExternalFilesDir(null)
            val logFile = java.io.File(externalDir, fileName)
            
            val logContent = synchronized(logBuffer) { logBuffer.toString() }
            
            FileWriter(logFile).use { writer ->
                writer.write("=== OTA Auto Upgrade Log ===\n")
                writer.write("Generated: ${java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(java.util.Date())}\n")
                writer.write("================================\n\n")
                writer.write(logContent)
            }
            
            addLogMessage("日志已保存到: ${logFile.absolutePath}")
            Toast.makeText(requireContext(), "日志已保存到: $fileName", Toast.LENGTH_LONG).show()
            
        } catch (e: IOException) {
            addLogMessage("保存日志失败: ${e.message}")
            Toast.makeText(requireContext(), "保存日志失败: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }


    private fun stopAutoOTAProcess() {
        JL_Log.i(TAG, "stopAutoOTAProcess", "=== Stopping Auto OTA Process ===")
        addLogMessage("=== Stopping Auto OTA Process ===")

        isAutoOTAInProgress = false
        isOTAInProgress = false
        autoOTACoroutine?.cancel()
        otaViewModel.stopScan()

        updateOTABtn(false) // Re-enable button
        updateOTAStatus("OTA状态: 空闲")
        
        // Release wake lock when auto-OTA stops
        releaseWakeLock()
        
        addLogMessage("Auto OTA process stopped")
    }

    private fun updateOTAConnectionUI(isConnected: Boolean, device: BluetoothDevice?) {
        if (!isFragmentValid) return
        updateOTABtn(isConnected)
    }
    
    private fun updateOTAStatus(statusText: String) {
        if (!isFragmentValid) return
        
        binding.tvOtaProgress.text = statusText
    }
    
    private fun saveBleFilter(filter: String) {
        try {
            sharedPreferences.edit()
                .putString(BLE_FILTER_KEY, filter)
                .apply()
            JL_Log.i(TAG, "saveBleFilter", "BLE filter saved: $filter")
        } catch (e: Exception) {
            JL_Log.e(TAG, "saveBleFilter", "Failed to save BLE filter: ${e.message}")
        }
    }
    
    private fun restoreBleFilter(): String {
        return try {
            val savedFilter = sharedPreferences.getString(BLE_FILTER_KEY, "") ?: ""
            JL_Log.i(TAG, "restoreBleFilter", "BLE filter restored: $savedFilter")
            savedFilter
        } catch (e: Exception) {
            JL_Log.e(TAG, "restoreBleFilter", "Failed to restore BLE filter: ${e.message}")
            ""
        }
    }
    
    private fun clearBleFilter() {
        try {
            sharedPreferences.edit()
                .remove(BLE_FILTER_KEY)
                .apply()
            binding.etBleFilter.setText("")
            JL_Log.i(TAG, "clearBleFilter", "BLE filter cleared")
            addLogMessage("BLE过滤名称已清空")
        } catch (e: Exception) {
            JL_Log.e(TAG, "clearBleFilter", "Failed to clear BLE filter: ${e.message}")
        }
    }
    
    private fun acquireWakeLock() {
        try {
            if (wakeLock == null || !wakeLock!!.isHeld) {
                val powerManager = requireContext().getSystemService(android.content.Context.POWER_SERVICE) as PowerManager
                wakeLock = powerManager.newWakeLock(
                    PowerManager.SCREEN_BRIGHT_WAKE_LOCK or PowerManager.ACQUIRE_CAUSES_WAKEUP,
                    WAKE_LOCK_TAG
                )
                wakeLock?.acquire(10 * 60 * 1000L) // 10 minutes timeout as safety measure
                JL_Log.i(TAG, "acquireWakeLock", "Wake lock acquired to keep screen on")
                addLogMessage("屏幕保持常亮已启用")
            }
        } catch (e: Exception) {
            JL_Log.e(TAG, "acquireWakeLock", "Failed to acquire wake lock: ${e.message}")
            addLogMessage("警告: 无法保持屏幕常亮 - ${e.message}")
        }
    }
    
    private fun releaseWakeLock() {
        try {
            if (wakeLock?.isHeld == true) {
                wakeLock?.release()
                JL_Log.i(TAG, "releaseWakeLock", "Wake lock released")
                addLogMessage("屏幕保持常亮已关闭")
            }
            wakeLock = null
        } catch (e: Exception) {
            JL_Log.e(TAG, "releaseWakeLock", "Failed to release wake lock: ${e.message}")
        }
    }

    private fun showOTADialog() {
        DialogOTA.Builder(otaViewModel).build()
            .show(childFragmentManager, DialogOTA::class.simpleName)
    }

    private fun showDownloadDialog() {
        DialogDownloadFile.Builder(downloadFileViewModel).build()
            .show(childFragmentManager, DialogDownloadFile::class.simpleName)
    }

    private fun setupEditText() {
        // Ensure EditText is always focusable and clickable
        binding.etBleFilter.isFocusable = true
        binding.etBleFilter.isFocusableInTouchMode = true
        binding.etBleFilter.isClickable = true
        
        // Let Android handle focus and keyboard naturally
        // Removed custom listeners that might interfere

        // Handle IME action (Done button on keyboard)
        binding.etBleFilter.setOnEditorActionListener { _, actionId, _ ->
            when (actionId) {
                android.view.inputmethod.EditorInfo.IME_ACTION_DONE,
                android.view.inputmethod.EditorInfo.IME_ACTION_GO,
                android.view.inputmethod.EditorInfo.IME_ACTION_SEARCH,
                android.view.inputmethod.EditorInfo.IME_ACTION_SEND -> {
                    // Dismiss EditText for any action
                    dismissEditText()
                    true
                }
                else -> false
            }
        }
        

        // Add TextWatcher to save BLE filter as user types
        binding.etBleFilter.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
                // Not needed
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                // Not needed
            }

            override fun afterTextChanged(s: android.text.Editable?) {
                val filter = s?.toString()?.trim() ?: ""
                if (filter.isNotEmpty()) {
                    saveBleFilter(filter)
                }
            }
        })
    }
    
    private fun showKeyboard() {
        try {
            val imm = requireContext().getSystemService(android.content.Context.INPUT_METHOD_SERVICE) as android.view.inputmethod.InputMethodManager
            // Use post to ensure the view is ready
            binding.etBleFilter.post {
                imm.showSoftInput(binding.etBleFilter, android.view.inputmethod.InputMethodManager.SHOW_IMPLICIT)
            }
        } catch (e: Exception) {
            JL_Log.e(TAG, "showKeyboard", "Failed to show keyboard: ${e.message}")
        }
    }
    
    private fun hideKeyboard() {
        try {
            val imm = requireContext().getSystemService(android.content.Context.INPUT_METHOD_SERVICE) as android.view.inputmethod.InputMethodManager
            imm.hideSoftInputFromWindow(binding.etBleFilter.windowToken, 0)
            
            JL_Log.d(TAG, "hideKeyboard", "Keyboard hidden")
        } catch (e: Exception) {
            JL_Log.e(TAG, "hideKeyboard", "Failed to hide keyboard: ${e.message}")
        }
    }
    
    private fun dismissEditText() {
        try {
            // Clear focus from EditText
            binding.etBleFilter.clearFocus()
            
            // Hide keyboard
            hideKeyboard()
            
            // Clear any selection
            binding.etBleFilter.clearComposingText()
            
            JL_Log.d(TAG, "dismissEditText", "EditText dismissed and focus cleared")
        } catch (e: Exception) {
            JL_Log.e(TAG, "dismissEditText", "Failed to dismiss EditText: ${e.message}")
        }
    }

    
    private fun setupTouchOutsideToClearFocus() {
        // Set up touch listener on the root view to clear focus when touching outside
        binding.root.setOnTouchListener { view, event ->
            if (event.action == android.view.MotionEvent.ACTION_DOWN) {
                // Check if the touch is outside the EditText
                val editTextRect = android.graphics.Rect()
                binding.etBleFilter.getGlobalVisibleRect(editTextRect)
                
                val touchX = event.rawX.toInt()
                val touchY = event.rawY.toInt()
                
                JL_Log.d(TAG, "setupTouchOutsideToClearFocus", "Touch at ($touchX, $touchY), EditText rect: $editTextRect")
                
                if (!editTextRect.contains(touchX, touchY)) {
                    // Touch is outside EditText, dismiss EditText
                    JL_Log.d(TAG, "setupTouchOutsideToClearFocus", "Touch outside EditText, dismissing")
                    dismissEditText()
                } else {
                    // Touch is on EditText, let it handle the touch
                    JL_Log.d(TAG, "setupTouchOutsideToClearFocus", "Touch on EditText, allowing default handling")
                }
            }
            false // Let other touch events continue
        }
    }
}
package com.jieli.otasdk.ui.ota


import android.Manifest
import android.annotation.SuppressLint
import android.bluetooth.BluetoothDevice
import android.content.ActivityNotFoundException
import android.content.SharedPreferences
import android.graphics.Rect
import android.os.Build
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Gravity
import android.view.LayoutInflater
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.PopupWindow
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.contract.ActivityResultContracts.StartActivityForResult
import androidx.lifecycle.ViewModelProvider
import com.jieli.jl_bt_ota.constant.StateCode
import com.jieli.jl_bt_ota.interfaces.IActionCallback
import com.jieli.jl_bt_ota.model.base.BaseError
import com.jieli.jl_bt_ota.util.JL_Log
import com.jieli.otasdk.R
import com.jieli.otasdk.data.model.ota.OTAEnd
import com.jieli.otasdk.data.model.ota.OTAState
import com.jieli.otasdk.databinding.FragmentOtaBinding
import com.jieli.otasdk.ui.base.ContentActivity
import com.jieli.otasdk.ui.dialog.DialogDownloadFile
import com.jieli.otasdk.ui.dialog.DialogOTA
import com.jieli.otasdk.ui.home.MainActivity
import com.jieli.otasdk.ui.qr_code.QrCodeFragment
import com.jieli.otasdk.ui.widget.window.AddFileWayWindow
import com.jieli.otasdk.util.AppUtil
import com.jieli.otasdk.util.DeviceUtil
import com.jieli.otasdk.util.UIHelper
import com.jieli.otasdk.util.getView
import com.jieli.otasdk.data.model.ScanResult
import com.jieli.otasdk.data.model.device.ScanDevice
import com.jieli.otasdk.ui.device.ConnectViewModel
import com.jieli.otasdk.ui.device.BaseBluetoothFragment
import com.jieli.otasdk.util.PermissionUtil
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.lifecycle.lifecycleScope
import com.jieli.otasdk.tool.ota.ble.BleManager
import permissions.dispatcher.NeedsPermission
import permissions.dispatcher.OnNeverAskAgain
import permissions.dispatcher.OnPermissionDenied
import permissions.dispatcher.OnShowRationale
import permissions.dispatcher.PermissionRequest
import permissions.dispatcher.RuntimePermissions
import java.text.SimpleDateFormat
import java.util.*
import android.view.View
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.core.content.ContextCompat.getSystemService
import androidx.recyclerview.widget.LinearLayoutManager
import com.jieli.jl_bt_ota.constant.JL_Constant
import com.jieli.jl_bt_ota.util.CHexConver
import com.jieli.otasdk.ui.ota.adapter.LogAdapter
import com.jieli.otasdk.data.model.LogEntry
import com.jieli.otasdk.data.model.LogLevel
import com.jieli.otasdk.data.model.ota.OTAReconnect
import com.jieli.otasdk.data.model.ota.OTAWorking
import com.jieli.otasdk.util.gone
import com.jieli.otasdk.util.show
import okio.Timeout
import timber.log.Timber
import kotlin.math.roundToInt


/**
 * 升级界面
 */
@RuntimePermissions
class OtaFragment : BaseBluetoothFragment() {

    companion object {
        private const val PREFS_NAME = "ota_fragment_prefs"
        private const val KEY_DEVICE_FILTER = "device_name_filter"
        private const val KEY_SELECTED_FILE = "selected_file_path"
    }

    private lateinit var binding: FragmentOtaBinding
    private lateinit var otaViewModel: OTAViewModel
    private lateinit var downloadFileViewModel: DownloadFileViewModel
    private lateinit var connectViewModel: ConnectViewModel
    private lateinit var adapter: FileAdapter
    private lateinit var logAdapter: LogAdapter
    private lateinit var sharedPreferences: SharedPreferences

    private lateinit var filePickerLauncher: ActivityResultLauncher<String>

    // Auto OTA properties
    private var deviceNameFilter = ""
    private var isAutoScanning = false
    private var isAutoOtaInProgress = false
    private var isOtaInProgress = false

    // Version management
    private var currentScannedDevices = listOf<ScanDevice>()
    private var currentAttempt = 0
    
    // Runnable for delayed filter saving
    private val saveFilterRunnable = Runnable {
        saveDeviceFilter(deviceNameFilter)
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

        // Initialize SharedPreferences
        sharedPreferences = requireContext().getSharedPreferences(PREFS_NAME, android.content.Context.MODE_PRIVATE)

        filePickerLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) {
            it?.let { uri ->
                addInfoLog("File picker launched, URI: $uri")
                UIHelper.showSaveFileDialog(
                    requireContext(),
                    childFragmentManager,
                    uri,
                    object : IActionCallback<Boolean> {
                        override fun onSuccess(message: Boolean?) {
                            addInfoLog("File saved successfully")
                            otaViewModel.readFileList()
                        }

                        override fun onError(error: BaseError?) {
                            addErrorLog("Failed to save file: ${error?.message}")
                        }
                    })
            }
        }
        otaViewModel = ViewModelProvider(requireActivity())[OTAViewModel::class.java]
        downloadFileViewModel =
            ViewModelProvider(requireActivity())[DownloadFileViewModel::class.java]
        connectViewModel = ViewModelProvider(requireActivity())[ConnectViewModel::class.java]
        initUI()
        setupKeyboardListener()
        loadSavedPreferences()
        observeCallback()
        observeAutoModeCallbacks()
    }

    override fun onResume() {
        super.onResume()
        otaViewModel.readFileList()
    }

    private fun setupKeyboardListener() {
        binding.root.viewTreeObserver.addOnGlobalLayoutListener {
            val r = Rect()
            binding.root.getWindowVisibleDisplayFrame(r)
            val screenHeight =  binding.root.rootView.height
            val keypadHeight = screenHeight - r.bottom

            if (keypadHeight > screenHeight * 0.15) {
                // Keyboard is visible
            } else {
                // Keyboard is hidden
                binding.etDeviceFilter.clearFocus()

            }
        }
    }

    @Deprecated("Deprecated in Java")
    @Suppress("DEPRECATION")
    override fun onRequestPermissionsResult(
        requestCode: Int, permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        onRequestPermissionsResult(requestCode, grantResults)

        // Handle external storage permission
        if (requestCode == 1001) {
            if (grantResults.isNotEmpty() && grantResults[0] == android.content.pm.PackageManager.PERMISSION_GRANTED) {
                onStorageSuccess()
            } else {
                onStorageFail()
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        disableAutoMode()
        otaViewModel.destroy()
    }

    private fun initUI() {
        binding.viewTopBar.tvTopTitle.text = getString(R.string.upgrade)

        // Initialize file adapter
        adapter = FileAdapter(false, mutableListOf())
        adapter.setOnItemClickListener { _, _, position ->
            adapter.setSelectedIndex(position)
            // Save selected file
            val selectedFile = adapter.data[position]
            saveSelectedFile(selectedFile.absolutePath)
            addInfoLog("File selected: ${selectedFile.name}")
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

        // Initialize log adapter
        logAdapter = LogAdapter()
        binding.rvLogs.layoutManager = LinearLayoutManager(requireContext())
        binding.rvLogs.adapter = logAdapter

        // Set up clear logs button
        binding.btnClearLogs.setOnClickListener {
            logAdapter.clearLogs()
            addLogEntry(LogLevel.INFO, "Logs cleared")
        }
        
        // Set up device filter text watcher
        binding.etDeviceFilter.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            
            override fun afterTextChanged(s: Editable?) {
                val filter = s?.toString() ?: ""
                if (filter != deviceNameFilter) {
                    deviceNameFilter = filter
                    // Save device filter as user types (with a small delay to avoid too frequent saves)
                    binding.etDeviceFilter.removeCallbacks(saveFilterRunnable)
                    binding.etDeviceFilter.postDelayed(saveFilterRunnable, 1000) // Save after 1 second of no typing
                }
            }
        })

        binding.ibtnFileOperation.setOnClickListener { view ->
            tryToCheckStorageEnvironment {
                if (it == true) {
                    try {
                        // "application/octet-stream" 在小米手机有兼容性问题，需要用 "application/*" 或者 "*/*"
                        filePickerLauncher.launch("application/*")
                    } catch (e: ActivityNotFoundException) {
                        showTips(getString(R.string.read_file_failed))
                    }
                } else {
                    addErrorLog("Storage permission denied")
                }
            }
        }
        
        binding.ibtnClearFiles.setOnClickListener {
            clearAllFiles()
        }
        binding.btnUpgrade.setOnClickListener {
            binding.etDeviceFilter.clearFocus()
            if (isAutoOtaInProgress) {
                disableAutoMode()
            } else {
                val pathList = adapter.getSelectedItems()
                addDebugLog("Upgrade button clicked, selected files: ${pathList.size}")
                if (binding.etDeviceFilter.text.toString().isEmpty()) {
                    showTips("请输入过滤名称")
                } else if (pathList.isEmpty()) {
                    addWarningLog("No file selected for OTA")
                    showTips(getString(R.string.ota_please_chose_file))
                } else {
                    checkSelfBluetoothEnvironment {
                        if (it) {
                            addInfoLog("Starting OTA process with ${pathList.size} file(s)")
                            val filter = binding.etDeviceFilter.text.toString()
                            addInfoLog("Bluetooth environment OK, enabling auto mode with filter: '$filter'")
                            enableAutoMode(filter)
                        } else {
                            addErrorLog("Bluetooth permission denied")
                            showTips(getString(R.string.grant_bluetooth_permission))
                        }

                    }
                }
            }
        }
    }


    private fun checkSelfBluetoothEnvironment(callback: (Boolean) -> Unit) {
        tryToCheckBluetoothEnvironment(true) { isBluetoothOk ->
            callback(isBluetoothOk)
        }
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
            
            // Check if we need to restore a previously selected file
            val savedFilePath = sharedPreferences.getString(KEY_SELECTED_FILE, "")
            if (!savedFilePath.isNullOrEmpty()) {
                selectFileByPath(savedFilePath)
            }
        }
//        otaViewModel.otaConnectionMLD.observe(viewLifecycleOwner) { otaConnection ->
//            addInfoLog("OTA Connection state: ${otaConnection.state}")
//            if (otaViewModel.isConnected()) {
//               if (isOtaInProgress) {
//                     addWarningLog("OTA already in progress, ignoring new connection")
//                } else {
//                    startAutoOTA()
//               }
//            } else {
//
//            }
//        }
        otaViewModel.mandatoryUpgradeMLD.observe(viewLifecycleOwner) { device ->
            JL_Log.d(
                TAG, "mandatoryUpgrade", "device : ${
                    AppUtil.printBtDeviceInfo(device)
                }"
            )
            updateAutoStatus("设备需要强制升级")
            addWarningLog("Device requires mandatory upgrade: ${device?.name ?: "Unknown"}")
        }



        otaViewModel.otaStateMLD.observe(viewLifecycleOwner) { otaState ->
            otaState?.let {
                when (otaState.state) {
                    OTAState.OTA_STATE_START -> {
                        updateAutoStatus("初始化OTA...")
                        isOtaInProgress = true
                    }

                    OTAState.OTA_STATE_RECONNECT -> {
                        val otaReconnect = otaState as OTAReconnect
                        addInfoLog("OTA reconnecting to device: ${otaReconnect.device?.name ?: "Unknown"}")
                        updateAutoStatus("OTA重新连接设备...")
                    }

                    OTAState.OTA_STATE_WORKING -> {
                        val otaWorking = otaState as OTAWorking
                        val progress = otaWorking.progress.roundToInt()
                        updateAutoStatus("进度： $progress%")
                    }

                    OTAState.OTA_STATE_IDLE -> { //OTA结束
                        val otaEnd = otaState as OTAEnd
                        val rtStr = "OTA completed with result(${otaEnd.code}): ${if (otaEnd.code == 0) "Success" else "Failure"}"
                        addInfoLog(rtStr)
                        updateAutoStatus(rtStr)
                        isOtaInProgress = false
                        // Handle auto mode loop after OTA completion
                        if (isAutoOtaInProgress) {
                            otaEnd.device?.let { device ->
                                addInfoLog("Disconnecting device: ${device.name}")
                                connectViewModel.disconnectBtDevice(device)
                            }
                            lifecycleScope.launch {
                                delay(3000) // Wait 3 seconds before restarting
                                addInfoLog("Restarting auto scan after OTA completion")
                                startAutoScan()
                            }
                        } else {
                            addInfoLog("OTA process ended")
                            updateAutoStatus("OTA结束")
                        }
                    }
                }
            }
        }
    }

    @SuppressLint("MissingPermission")
    private fun observeAutoModeCallbacks() {
        // Observe scan results for auto mode
        connectViewModel.scanResultMLD.observe(viewLifecycleOwner) { result ->
            if (!isAutoOtaInProgress || !isFragmentValid) return@observe

            when (result.state) {
                ScanResult.SCAN_STATUS_IDLE -> {  // Scan finished
                    updateAutoStatus("扫描结束")
                    if (isAutoScanning) {
                        isAutoScanning = false
                        // Filter devices by version and start processing
                        val allDevices = connectViewModel.scanDeviceList
                        currentScannedDevices =
                            allDevices.filter { it.device.name.equals(deviceNameFilter, true) }
                        addInfoLog("Scan finished. Found ${currentScannedDevices.size} devices needing OTA")
                        updateAutoStatus("扫描到 ${currentScannedDevices.size} 个设备")
                        if (currentScannedDevices.isNotEmpty()) {
                            addInfoLog("Processing ${currentScannedDevices.size} devices for OTA")
                            processNextDevice()
                        } else {
                            triggerReScan()
                        }
                    }
                }

                ScanResult.SCAN_STATUS_SCANNING -> { // Scan started
                    if (isAutoScanning) {
                        addInfoLog("Auto scan started")
                        connectViewModel.scanDeviceList.clear()
                    }
                }

                ScanResult.SCAN_STATUS_FOUND_DEV -> { // Device found
                    // Just collect devices, processing happens when scan is idle
                    result.device?.let {
                        if (!connectViewModel.scanDeviceList.contains(it)) {
                            connectViewModel.scanDeviceList.add(it)
                        }
                    }
                }
            }
        }

        // Observe device connection for auto mode
        connectViewModel.deviceConnectionMLD.observe(viewLifecycleOwner) { deviceConnection ->
            if (!isAutoOtaInProgress || !isFragmentValid) return@observe
            addInfoLog("Device connection state: ${deviceConnection.state} for ${deviceConnection.device?.name ?: "Unknown"}")
            when (deviceConnection.state) {
                StateCode.CONNECTION_OK -> { // Device connected
                    if (!isOtaInProgress) {
                        // Read device version via BLE command 0x39
                        addInfoLog("device connected start OTA")
                        lifecycleScope.launch {
                            delay(1000) // Wait for connection to stabilize
                            startAutoOTA()
                        }
                    } else {
                        addWarningLog("OTA already in progress, ignoring new connection")
                    }
                }

                StateCode.CONNECTION_FAILED, StateCode.CONNECTION_DISCONNECT -> { // Connection failed
                    if (isAutoOtaInProgress) {
                        if (isOtaInProgress) {
                            addWarningLog("Device disconnected during OTA, waiting for OTA to handle it")
                        } else {
                            addWarningLog("Device disconnected before OTA, trying scan again, attempt #$currentAttempt/100")
                            triggerReScan()
                        }
                    } else {
                        addWarningLog("Not in auto OTA mode, ignoring disconnect")
                    }
                }
            }
        }
    }

    private fun triggerReScan(){
        if (currentAttempt < 100) {
            currentAttempt++
            lifecycleScope.launch {
                delay(1000)
                startAutoScan()
            }
            addInfoLog("Restarting scan, attempt #$currentAttempt/100")
            updateAutoStatus("重新扫描中... (尝试 $currentAttempt/100)")
        } else {
            addWarningLog("Reached maximum scan attempts, stopping auto mode")
            disableAutoMode()
        }
    }

    @SuppressLint("MissingPermission")
    private fun connectToFirstValidDevice(scanDevice: ScanDevice) {
        connectViewModel.connectBtDevice(scanDevice.device)
    }

//    private fun stopAutoOTA() {
//
//        isAutoOtaInProgress = false
//        isAutoScanning = false
//        isOtaInProgress = false
//        connectViewModel.stopScan()
//        requireActivity().window.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
//        updateAutoStatus("Auto OTA stopped")
//        addInfoLog("Auto OTA stopped by user")
//    }

    private fun startAutoOTA() {
        if (isOtaInProgress) {
            addWarningLog("OTA already in progress, cannot start another")
            return
        }
        isOtaInProgress = true
        val pathList = adapter.getSelectedItems()
        if (pathList.isEmpty()) {
            addErrorLog("No OTA file selected for auto mode")
           disableAutoMode()
            return
        }

        addInfoLog("Starting auto OTA with file: ${pathList[0]}")
        updateAutoStatus("开始OTA")
        otaViewModel.startOTA(pathList[0])
    }

    private fun updateAutoStatus(msg: String) {
        binding.tvConnectStatus.text = msg
    }

    private fun startAutoScan() {
        if (!isAutoOtaInProgress || isAutoScanning) return

        if (!PermissionUtil.hasBluetoothPermission(requireContext()) ||
            !PermissionUtil.hasLocationPermission(requireContext())
        ) {
            addErrorLog("Missing permissions for auto scan")
            return
        }

        addInfoLog("Starting device scan...")
        isAutoScanning = true
        val scanRet = connectViewModel.startScan()
        addInfoLog("Auto scan started with filter: '$deviceNameFilter', startRet: $scanRet")

    }

    fun enableAutoMode(deviceNameFilter: String) {
        this.deviceNameFilter = deviceNameFilter
        isAutoOtaInProgress = true
        requireActivity().window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        addInfoLog("Auto mode enabled with filter: '$deviceNameFilter'")
        updateAutoStatus("Auto mode enabled - scanning for devices...")
        
        // Save device filter
        saveDeviceFilter(deviceNameFilter)
        
        startAutoScan()

        binding.btnUpgrade.text = "停止自动OTA"
        binding.btnUpgrade.background =
            ContextCompat.getDrawable(requireContext(), R.drawable.dbg_btn_unenable)
    }

    fun disableAutoMode() {
        addInfoLog("Disabling auto mode")
        requireActivity().window.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        binding.btnUpgrade.text = "开始自动OTA"
        currentAttempt = 0
        binding.btnUpgrade.background =
            ContextCompat.getDrawable(requireContext(), R.drawable.bg_btn_upgrade)
        isAutoScanning = false
        isOtaInProgress = false
        isAutoOtaInProgress = false
        connectViewModel.stopScan()
        updateAutoStatus("Auto mode disabled")
    }


    // Storage environment check methods (from BaseFileFragment)
    private var storageCallback: androidx.core.util.Consumer<Boolean>? = null

    fun tryToCheckStorageEnvironment(callback: androidx.core.util.Consumer<Boolean>) {
        if (this.storageCallback != null) return
        this.storageCallback = callback
        checkExternalStorageEnvironment()
    }

    @NeedsPermission(Manifest.permission.READ_EXTERNAL_STORAGE)
    fun grantExternalPermission() {
        dismissPermissionTipsDialog()
        onStorageSuccess()
    }

    @OnShowRationale(Manifest.permission.READ_EXTERNAL_STORAGE)
    fun showRationaleForStoragePermission(request: PermissionRequest) {
        request.proceed()
    }

    @OnNeverAskAgain(Manifest.permission.READ_EXTERNAL_STORAGE)
    fun onStoragePermissionsNeverAskAgain() {
        onStoragePermissionsDenied()
    }

    @OnPermissionDenied(Manifest.permission.READ_EXTERNAL_STORAGE)
    fun onStoragePermissionsDenied() {
        dismissPermissionTipsDialog()
        showOperationTipsDialog(getString(R.string.grant_external_storage_permission)) {
            goToAppDetailsSettings()
        }
    }

    private fun checkExternalStorageEnvironment() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU && !PermissionUtil.hasReadStoragePermission(
                requireContext()
            )
        ) {
            showPermissionTipsDialog(getString(R.string.grant_external_storage_permission))
            requestPermissions(arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE), 1001)
            return
        }
        onStorageSuccess()
    }

    private fun onStorageSuccess() {
        storageCallback?.accept(true)
        storageCallback = null
    }

    private fun onStorageFail() {
        storageCallback?.accept(false)
        storageCallback = null
    }

    /**
     * Process the next device in the filtered list
     */
    @SuppressLint("MissingPermission")
    private fun processNextDevice() {
        val nextDevice = currentScannedDevices.firstOrNull { isManufacturerDataStartsWith0585(it.data) }
        if (nextDevice == null) {
            if (isAutoOtaInProgress) {
                addWarningLog("No more devices to process")
                triggerReScan()
            } else {
                disableAutoMode()
            }
            return
        }
        connectToFirstValidDevice(nextDevice)
    }

    fun isManufacturerDataStartsWith0585(advertiseData: ByteArray?): Boolean {
        if (advertiseData == null) return false
        var i = 0
        while (i < advertiseData.size - 4) {
            val length = advertiseData[i].toInt() and 0xFF
            val type = advertiseData[i + 1].toInt() and 0xFF

            // Check if this is a manufacturer specific data block (type = 0xFF)
            if (type == 0xFF && i + length < advertiseData.size) {
                // Manufacturer data should have at least 2 bytes for company ID
                if (length >= 3) {
                    val companyIdByte1 = advertiseData[i + 2].toInt() and 0xFF
                    val companyIdByte2 = advertiseData[i + 3].toInt() and 0xFF
                    // Check if company ID matches 0x0585 (little-endian: 0x85, 0x05)
                    if (companyIdByte1 == 0x05 && companyIdByte2 == 0x85) {
                        return true
                    }
                }

                // Move to the next data block
                i += length + 1 // +1 because we need to skip the current block
                continue
            }

            i++
        }

        return false
    }

    /**
     * Add a log entry to the log display
     */
    private fun addLogEntry(level: LogLevel, message: String) {
        if (isFragmentValid && ::logAdapter.isInitialized) {
            val logEntry = LogEntry(level = level, message = message)
            
            // Ensure we're on the main thread
            if (Thread.currentThread() == requireActivity().mainLooper.thread) {
                logAdapter.addLogEntry(logEntry)
                // Auto-scroll to bottom when new log is added
                binding.rvLogs.post {
                    if (logAdapter.itemCount > 0) {
                        binding.rvLogs.smoothScrollToPosition(logAdapter.itemCount - 1)
                    }
                }
            } else {
                // If not on main thread, post to main thread
                requireActivity().runOnUiThread {
                    if (isFragmentValid && ::logAdapter.isInitialized) {
                        logAdapter.addLogEntry(logEntry)
                        binding.rvLogs.post {
                            if (logAdapter.itemCount > 0) {
                                binding.rvLogs.smoothScrollToPosition(logAdapter.itemCount - 1)
                            }
                        }
                    }
                }
            }
        }
    }

    /**
     * Add debug log entry
     */
    private fun addDebugLog(message: String) {
        addLogEntry(LogLevel.DEBUG, message)
        JL_Log.d(TAG, message)
    }

    /**
     * Add info log entry
     */
    private fun addInfoLog(message: String) {
        addLogEntry(LogLevel.INFO, message)
        JL_Log.i(TAG, message)
    }

    /**
     * Add warning log entry
     */
    private fun addWarningLog(message: String) {
        addLogEntry(LogLevel.WARNING, message)
        JL_Log.w(TAG, message)
    }

    /**
     * Add error log entry
     */
    private fun addErrorLog(message: String) {
        addLogEntry(LogLevel.ERROR, message)
        JL_Log.e(TAG, message)
    }
    
    /**
     * Clear all files from the file list
     */
    private fun clearAllFiles() {
        val fileList = adapter.data
        if (fileList.isEmpty()) {
            addWarningLog("No files to clear")
            showTips("没有文件需要清除")
            return
        }
        
        // Show confirmation dialog
        showOperationTipsDialog("确定要清除所有文件吗？") {
            // User confirmed, proceed with clearing
            var successCount = 0
            var failCount = 0
            
            fileList.forEach { file ->
                try {
                    if (file.exists()) {
                        if (file.delete()) {
                            successCount++
                        } else {
                            failCount++
                        }
                    }
                } catch (e: Exception) {
                    failCount++
                    addErrorLog("Failed to delete file: ${file.name} - ${e.message}")
                }
            }
            
            // Refresh file list
            otaViewModel.readFileList()
            
            // Clear saved selected file since files were cleared
            sharedPreferences.edit()
                .remove(KEY_SELECTED_FILE)
                .apply()
            addDebugLog("Cleared saved selected file due to file clearing")
            
            // Log results
            if (successCount > 0) {
                addInfoLog("Successfully cleared $successCount file(s)")
            }
            if (failCount > 0) {
                addErrorLog("Failed to clear $failCount file(s)")
            }
            
            val message = if (failCount == 0) {
                "已清除 $successCount 个文件"
            } else {
                "已清除 $successCount 个文件，$failCount 个文件清除失败"
            }
            showTips(message)
        }
    }
    
    /**
     * Load saved preferences and restore UI state
     */
    private fun loadSavedPreferences() {
        // Load device name filter
        val savedFilter = sharedPreferences.getString(KEY_DEVICE_FILTER, "")
        if (!savedFilter.isNullOrEmpty()) {
            deviceNameFilter = savedFilter
            binding.etDeviceFilter.setText(savedFilter)
            addInfoLog("Restored device filter: '$savedFilter'")
        }
        
        // Note: Selected file restoration is handled in the file list observer
        // to ensure it happens after the file list is loaded
    }
    
    /**
     * Save device name filter to preferences
     */
    private fun saveDeviceFilter(filter: String) {
        sharedPreferences.edit()
            .putString(KEY_DEVICE_FILTER, filter)
            .apply()
        addDebugLog("Saved device filter: '$filter'")
    }
    
    /**
     * Save selected file path to preferences
     */
    private fun saveSelectedFile(filePath: String) {
        sharedPreferences.edit()
            .putString(KEY_SELECTED_FILE, filePath)
            .apply()
        addDebugLog("Saved selected file: '$filePath'")
    }
    
    /**
     * Try to select a file by its path in the current file list
     */
    private fun selectFileByPath(filePath: String) {
        val fileList = adapter.data
        val targetFile = fileList.find { it.absolutePath == filePath }
        
        if (targetFile != null) {
            val index = fileList.indexOf(targetFile)
            if (index >= 0) {
                adapter.setSelectedIndex(index)
                addInfoLog("Restored selected file: ${targetFile.name}")
            }
        } else {
            addWarningLog("Previously selected file not found: $filePath")
            // Clear the saved file path if it no longer exists
            sharedPreferences.edit()
                .remove(KEY_SELECTED_FILE)
                .apply()
        }
    }
}
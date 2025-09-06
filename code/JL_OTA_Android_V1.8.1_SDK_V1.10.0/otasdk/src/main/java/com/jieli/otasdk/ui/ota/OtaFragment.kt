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
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.contract.ActivityResultContracts.StartActivityForResult
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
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
import com.jieli.otasdk.ui.dialog.DialogDownloadFile
import com.jieli.otasdk.ui.dialog.DialogOTA
import com.jieli.otasdk.ui.home.MainActivity
import com.jieli.otasdk.ui.qr_code.QrCodeFragment
import com.jieli.otasdk.util.AppUtil
import com.jieli.otasdk.util.DeviceUtil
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
class OtaFragment : BaseFileFragment() {

    private lateinit var binding: FragmentOtaBinding
    private lateinit var otaViewModel: OTAViewModel
    private lateinit var downloadFileViewModel: DownloadFileViewModel
    private lateinit var adapter: FileAdapter

    private lateinit var filePickerLauncher: ActivityResultLauncher<String>

    // Auto OTA variables
    private var isAutoOTAInProgress = false
    private var isWaitingForConnection = false
    private var isOTAInProgress = false
    private var currentDeviceIndex = 0
    private var discoveredDevices = mutableListOf<BluetoothDevice>()
    private var processedDevices = mutableSetOf<String>() // Track processed device addresses
    private var scanAttempts = 0
    private val maxScanAttempts = 3
    private val scanDuration = 10000L // 10 seconds
    private var autoOTACoroutine: Job? = null

//    private var logText: String = ""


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
        initUI()
        observeCallback()
        updateOTAConnectionUI(otaViewModel.isConnected(), otaViewModel.getConnectedDevice())
        updateStatusDisplay()
    }

    override fun onResume() {
        super.onResume()
        otaViewModel.readFileList()
    }

    @Deprecated("Deprecated in Java")
    @Suppress("DEPRECATION")
    override fun onRequestPermissionsResult(
        requestCode: Int, permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        onRequestPermissionsResult(requestCode, grantResults)
    }

    override fun onDestroy() {
        super.onDestroy()
        JL_Log.i(TAG, "onDestroy", "=== Fragment Destroyed ===")
        JL_Log.i(TAG, "onDestroy", "Stopping auto OTA process if running")

        // Stop auto OTA process if running
        isAutoOTAInProgress = false
        autoOTACoroutine?.cancel()
        otaViewModel.destroy()

        JL_Log.i(TAG, "onDestroy", "Cleanup completed")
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
            tryToCheckStorageEnvironment {
                if (it == true) {
                    // Directly launch file picker for local file selection
                    try {
                        // "application/octet-stream" 在小米手机有兼容性问题，需要用 "application/*" 或者 "*/*"
                        filePickerLauncher.launch("application/*")
                    } catch (e: ActivityNotFoundException) {
                        showTips(getString(R.string.read_file_failed))
                    }
                }
            }
        }
        binding.btnUpgrade.setOnClickListener {
            if (isAutoOTAInProgress) {
                // If process is running, stop it
                stopAutoOTAProcess()
            } else {
                // If process is not running, check permissions first
                checkLocationPermissionAndStart()
            }
        }
        // Initialize logging display
        addLogMessage("Auto OTA Fragment initialized")
        addLogMessage("Ready to start auto OTA process")

        // Setup EditText to ensure keyboard shows up when tapped
        setupEditText()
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
            JL_Log.i(TAG, "otaConnectionMLD", "=== Connection State Changed ===")
            JL_Log.i(TAG, "otaConnectionMLD", "Connection state: ${otaConnection.state}")
            JL_Log.i(
                TAG,
                "otaConnectionMLD",
                "Device: ${otaConnection.device?.name ?: otaConnection.device?.address ?: "Unknown"}"
            )
            JL_Log.i(
                TAG,
                "otaConnectionMLD",
                "Is connected: ${otaConnection.state == StateCode.CONNECTION_OK}"
            )
            addLogMessage("=== Connection State Changed ===")
            addLogMessage("Connection state: ${otaConnection.state}")
            addLogMessage("Device: ${otaConnection.device?.name ?: otaConnection.device?.address ?: "Unknown"}")
            addLogMessage("Is connected: ${otaConnection.state == StateCode.CONNECTION_OK}")

            updateOTAConnectionUI(
                otaConnection.state == StateCode.CONNECTION_OK,
                otaConnection.device
            )
            updateStatusDisplay()

            // Check if we're waiting for connection and device is now connected
            if (!isOTAInProgress && otaConnection.state == StateCode.CONNECTION_OK) {
                JL_Log.i(TAG, "otaConnectionMLD", "Device connected! Checking if OTA can start...")
                addLogMessage("Device connected! Checking if OTA can start...")

                // Only start OTA if not already in progress
                JL_Log.i(TAG, "otaConnectionMLD", "OTA not in progress. Starting OTA process...")
                addLogMessage("OTA not in progress. Starting OTA process...")
                isWaitingForConnection = false
                isOTAInProgress = true
                startOTAOnConnectedDevice(otaConnection.device)
            }

//            } else if (isWaitingForConnection && otaConnection.state != StateCode.CONNECTION_OK) {
//                // Connection failed or lost while waiting
//                JL_Log.w(
//                    TAG,
//                    "otaConnectionMLD",
//                    "Connection failed or lost while waiting. State: ${otaConnection.state}"
//                )
//                addLogMessage("Connection failed or lost while waiting. State: ${otaConnection.state}")
//                isWaitingForConnection = false
//
//                // Move to next device due to connection failure
//                currentDeviceIndex++
//                JL_Log.i(
//                    TAG,
//                    "otaConnectionMLD",
//                    "Moving to next device due to connection failure. New index: $currentDeviceIndex"
//                )
//                addLogMessage("Moving to next device due to connection failure. New index: $currentDeviceIndex")
//                updateStatusDisplay()
//
//                // Start OTA on next device after a short delay
//                Handler(Looper.getMainLooper()).postDelayed({
//                    JL_Log.i(
//                        TAG,
//                        "otaConnectionMLD",
//                        "Delay completed. Starting next device processing..."
//                    )
//                    addLogMessage("Delay completed. Starting next device processing...")
//                    startOTAOnNextDevice()
//                }, 2000) // 2 seconds delay
//            }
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
                JL_Log.i(TAG, "otaStateMLD", "=== OTA State Changed ===")
                JL_Log.i(TAG, "otaStateMLD", "OTA State: ${otaState.state}")
                JL_Log.i(
                    TAG,
                    "otaStateMLD",
                    "Device: ${otaState.device?.name ?: otaState.device?.address ?: "Unknown"}"
                )
                addLogMessage("=== OTA State Changed ===")
                addLogMessage("OTA State: ${otaState.state}")
                addLogMessage("Device: ${otaState.device?.name ?: otaState.device?.address ?: "Unknown"}")

                when (otaState.state) {
                    OTAState.OTA_STATE_START -> { //OTA开始
                        JL_Log.i(TAG, "otaStateMLD", "OTA started")
                        addLogMessage("OTA started")
                        isOTAInProgress = true
                        updateStatusDisplay()
                    }

                    OTAState.OTA_STATE_WORKING -> { //OTA进行中
                        val otaWorking = otaState as com.jieli.otasdk.data.model.ota.OTAWorking
                        JL_Log.i(
                            TAG,
                            "otaStateMLD",
                            "OTA working. Progress: ${otaWorking.progress}%"
                        )
                        addLogMessage("OTA working. Progress: ${otaWorking.progress}%")
                        updateStatusDisplay()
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
                        updateConnectedDeviceInfo(
                            otaViewModel.isDeviceConnected(otaEnd.device),
                            otaEnd.device
                        )
                        updateStatusDisplay()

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
                updateStatusDisplay()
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

        val bleFilter = binding.etBleFilter.text.toString().trim()
        val pathList = adapter.getSelectedItems()

        JL_Log.i(TAG, "startAutoOTAProcess", "BLE Filter: '$bleFilter'")
        JL_Log.i(TAG, "startAutoOTAProcess", "Selected files count: ${pathList.size}")
        addLogMessage("BLE Filter: '$bleFilter'")
        addLogMessage("Selected files count: ${pathList.size}")

        // Validation
        if (bleFilter.isEmpty()) {
            JL_Log.w(TAG, "startAutoOTAProcess", "Validation failed: BLE filter name is empty")
            showTips("Please enter BLE filter name")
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

        if (!fileName.contains(bleFilter, ignoreCase = true)) {
            JL_Log.w(
                TAG,
                "startAutoOTAProcess",
                "Validation failed: BLE filter '$bleFilter' does not match file '$fileName'"
            )
            showTips("BLE filter name '$bleFilter' does not match OTA file '$fileName'")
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
        processedDevices.clear()
        scanAttempts = 0

        updateStatusDisplay()
        updateOTABtn(false) // Update button state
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
            addLogMessage("ERROR: Max scan attempts reached ($maxScanAttempts). Stopping auto OTA process.")
            addLogMessage("No devices found after $maxScanAttempts scan attempts. Stopping auto OTA process.")
            isAutoOTAInProgress = false
            updateStatusDisplay()
            updateOTABtn(false) // Re-enable button
            return
        }

        scanAttempts++
        JL_Log.i(TAG, "startAutoScan", "Starting scan attempt $scanAttempts/$maxScanAttempts")
        JL_Log.i(TAG, "startAutoScan", "Scan duration: ${scanDuration}ms")
        addLogMessage("Scanning for BLE devices (Attempt $scanAttempts/$maxScanAttempts)...")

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
            addLogMessage("Scan timeout reached. Stopping scan and processing devices...")
            stopScanAndProcessDevices()
        }, scanDuration)
    }

    @SuppressLint("MissingPermission")
    private fun stopScanAndProcessDevices() {
        JL_Log.i(TAG, "stopScanAndProcessDevices", "=== Processing Scan Results ===")
        addLogMessage("=== Processing Scan Results ===")

        otaViewModel.stopScan()
        JL_Log.i(TAG, "stopScanAndProcessDevices", "BLE scan stopped")
        addLogMessage("BLE scan stopped")

        // Get discovered devices (this would need to be implemented in the ViewModel)
        // For now, we'll simulate getting devices
        val devices = getDiscoveredDevices()
        JL_Log.i(TAG, "stopScanAndProcessDevices", "Discovered devices count: ${devices.size}")
        addLogMessage("Discovered devices count: ${devices.size}")

        if (devices.isEmpty()) {
            JL_Log.w(TAG, "stopScanAndProcessDevices", "No devices found in this scan attempt")
            addLogMessage("WARNING: No devices found in this scan attempt")
            addLogMessage("No devices found. Retrying...")
            startAutoScan()
        } else {
            JL_Log.i(
                TAG,
                "stopScanAndProcessDevices",
                "Devices found. Adding to discovered devices list"
            )
            addLogMessage("Devices found. Adding to discovered devices list")
            discoveredDevices.clear()
            discoveredDevices.addAll(devices)

            // Log each discovered device
            devices.forEachIndexed { index, device ->
                JL_Log.i(
                    TAG,
                    "stopScanAndProcessDevices",
                    "Device $index: ${device.name ?: "Unknown"} (${device.address})"
                )
                addLogMessage("Device $index: ${device.name ?: "Unknown"} (${device.address})")
            }

            updateStatusDisplay()
            addLogMessage("Found ${devices.size} devices. Starting OTA process...")
            JL_Log.i(TAG, "stopScanAndProcessDevices", "Starting OTA process on discovered devices")
            addLogMessage("Starting OTA process on discovered devices")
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
        addLogMessage("Requesting location permissions...")

        // Use permission dispatcher to request location permission
        startAutoOTAWithLocationPermissionWithPermissionCheck()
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

        // Mark device as processed to prevent duplicate processing
        val deviceAddress = device?.address
        if (deviceAddress != null) {
            processedDevices.add(deviceAddress)
            JL_Log.i(TAG, "startOTAOnConnectedDevice", "Marked device as processed: $deviceAddress")
            addLogMessage("Marked device as processed: $deviceAddress")
        }

        // Set OTA in progress flag
        isOTAInProgress = true
        JL_Log.i(TAG, "startOTAOnConnectedDevice", "Set OTA in progress flag")
        addLogMessage("Set OTA in progress flag")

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
            processedDevices.clear()
            scanAttempts = 0
            updateStatusDisplay()
            startAutoScan()
            return
        }

        val device = discoveredDevices[currentDeviceIndex]
        val deviceAddress = device.address

        // Check if device has already been processed
        if (processedDevices.contains(deviceAddress)) {
            JL_Log.i(
                TAG,
                "startOTAOnNextDevice",
                "Device already processed. Skipping: ${device.name ?: "Unknown"} (${device.address})"
            )
            addLogMessage("Device already processed. Skipping: ${device.name ?: "Unknown"} (${device.address})")
            currentDeviceIndex++
            updateStatusDisplay()
            // Recursively call to process next device
            startOTAOnNextDevice()
            return
        }

        JL_Log.i(
            TAG,
            "startOTAOnNextDevice",
            "Processing device: ${device.name ?: "Unknown"} (${device.address})"
        )
        addLogMessage("Processing device: ${device.name ?: "Unknown"} (${device.address})")
        updateStatusDisplay()
        addLogMessage("Connecting to device ${device.name ?: device.address}...")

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
        addLogMessage("=== Connecting to Device ===")
        addLogMessage("Device: ${device.name ?: "Unknown"} (${device.address})")

        // Set waiting flag to wait for connection confirmation
        isWaitingForConnection = true
        JL_Log.i(
            TAG,
            "connectAndStartOTA",
            "Set waiting flag. Waiting for connection confirmation..."
        )
        addLogMessage("Waiting for connection confirmation...")

        // Connect to the device
        val connected = otaViewModel.connectDevice(device)
        JL_Log.i(TAG, "connectAndStartOTA", "Connection attempt result: $connected")
        addLogMessage("Connection attempt result: $connected")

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
            isWaitingForConnection = false

            // Move to next device without calling onOTACompleted to avoid duplicate processing
            currentDeviceIndex++
            JL_Log.i(
                TAG,
                "connectAndStartOTA",
                "Moving to next device due to connection failure. New index: $currentDeviceIndex"
            )
            addLogMessage("Moving to next device due to connection failure. New index: $currentDeviceIndex")
            updateStatusDisplay()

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
        addLogMessage("=== OTA Process Completed ===")
        addLogMessage("Device: ${device.name ?: "Unknown"} (${device.address})")

        // Disconnect current device
        JL_Log.i(TAG, "onOTACompleted", "Disconnecting from device")
        addLogMessage("Disconnecting from device")
        otaViewModel.disconnectDevice(device)

        // Move to next device
        currentDeviceIndex++
        JL_Log.i(TAG, "onOTACompleted", "Moving to next device. New index: $currentDeviceIndex")
        addLogMessage("Moving to next device. New index: $currentDeviceIndex")
        updateStatusDisplay()

        // Start OTA on next device after a short delay
        JL_Log.i(TAG, "onOTACompleted", "Scheduling next device processing in 2000ms")
        addLogMessage("Scheduling next device processing in 2000ms")
        Handler(Looper.getMainLooper()).postDelayed({
            JL_Log.i(TAG, "onOTACompleted", "Delay completed. Starting next device processing...")
            addLogMessage("Delay completed. Starting next device processing...")
            startOTAOnNextDevice()
        }, 2000) // 2 seconds delay
    }

    private fun updateOTABtn(isConnected: Boolean) {
        binding.btnUpgrade.let {
            // Disable button when auto OTA process is running
            it.isEnabled = !isAutoOTAInProgress
            it.visibility = if (otaViewModel.isOTA()) {
                View.INVISIBLE
            } else {
                View.VISIBLE
            }

            // Update button appearance and text based on state
            if (isAutoOTAInProgress) {
                it.setBackgroundResource(R.drawable.background_button)
                it.setTextColor(ContextCompat.getColor(requireContext(), R.color.gray_484848))
                it.text = "Stop Auto OTA"
            } else {
                it.setBackgroundResource(R.drawable.bg_btn_upgrade)
                it.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))
                it.text = "Start Auto OTA"
            }
        }
    }

    @SuppressLint("MissingPermission")
    private fun updateStatusDisplay() {
        if (!isFragmentValid) return

        // Update connection status
        val isConnected = otaViewModel.isConnected()
        val connectedDevice = otaViewModel.getConnectedDevice()
        binding.tvConnectionStatus.text = "连接状态: ${if (isConnected) "已连接" else "未连接"}"
        binding.tvConnectionStatus.setTextColor(
            if (isConnected) getColor(R.color.main_color) else getColor(R.color.gray_484848)
        )

        // Update OTA status
        val otaStatus = when {
            isOTAInProgress -> "运行中"
            otaViewModel.isOTA() -> "运行中 (SDK)"
            else -> "空闲"
        }
        binding.tvOtaStatus.text = "OTA状态: $otaStatus"
        binding.tvOtaStatus.setTextColor(
            if (isOTAInProgress || otaViewModel.isOTA()) getColor(R.color.main_color) else getColor(
                R.color.gray_484848
            )
        )

        // Update Auto OTA status
        val autoOtaStatus = when {
            isWaitingForConnection -> "等待连接"
            isAutoOTAInProgress -> "运行中"
            else -> "已停止"
        }
        binding.tvAutoOtaStatus.text = "自动OTA: $autoOtaStatus"
        binding.tvAutoOtaStatus.setTextColor(
            if (isAutoOTAInProgress || isWaitingForConnection) getColor(R.color.main_color) else getColor(
                R.color.gray_484848
            )
        )

        // Update device count
        binding.tvDeviceCount.text = "发现设备: ${discoveredDevices.size}"

        // Update current device with index
        val currentDeviceText = if (currentDeviceIndex < discoveredDevices.size) {
            val device = discoveredDevices[currentDeviceIndex]
            "当前设备: [${currentDeviceIndex + 1}/${discoveredDevices.size}] ${device.name ?: device.address}"
        } else {
            "当前设备: [${currentDeviceIndex + 1}/${discoveredDevices.size}] 无"
        }
        binding.tvCurrentDevice.text = currentDeviceText
    }

    @SuppressLint("NewApi")
    private fun getColor(colorResId: Int): Int {
        return requireContext().getColor(colorResId)
    }

    private fun addLogMessage(message: String) {
//        val timestamp = java.text.SimpleDateFormat("HH:mm:ss", java.util.Locale.getDefault()).format(java.util.Date())
//        val logMessage = "[$timestamp] $message"
        // Update UI on main thread
        if (isFragmentValid) {
            Handler(Looper.getMainLooper()).post {
                updateLogDisplay(message)
            }
        }
    }

    private fun updateLogDisplay(logText: String) {
        if (!isFragmentValid) return
        binding.tvLogsContent.text = logText
    }


    private fun stopAutoOTAProcess() {
        JL_Log.i(TAG, "stopAutoOTAProcess", "=== Stopping Auto OTA Process ===")
        addLogMessage("=== Stopping Auto OTA Process ===")

        isAutoOTAInProgress = false
        isWaitingForConnection = false
        isOTAInProgress = false
        autoOTACoroutine?.cancel()
        otaViewModel.stopScan()

        updateStatusDisplay()
        updateOTABtn(false) // Re-enable button
        addLogMessage("Auto OTA process stopped")
    }

    private fun updateOTAConnectionUI(isConnected: Boolean, device: BluetoothDevice?) {
        if (!isFragmentValid) return
        updateOTABtn(isConnected)
        updateConnectedDeviceInfo(isConnected, device)
    }

    private fun updateConnectedDeviceInfo(isConnected: Boolean, device: BluetoothDevice?) {
        if (!isFragmentValid) return
//        binding.tvConnectDevTypeVale.text = if (!isConnected) {
//            ""
//        } else {
//            DeviceUtil.getBtDeviceTypeString(requireContext(), device)
//        }
//        binding.tvConnectStatus.let {
//            it.text = if (isConnected) {
//                getString(R.string.device_status_connected)
//            } else {
//                getString(R.string.device_status_disconnected)
//            }
//        }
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
        binding.etBleFilter.setOnClickListener {
            // Ensure the EditText can request focus and show keyboard
            binding.etBleFilter.requestFocus()
            binding.etBleFilter.isFocusableInTouchMode = true
            binding.etBleFilter.isFocusable = true

            // Show keyboard
            val imm =
                requireContext().getSystemService(android.content.Context.INPUT_METHOD_SERVICE) as android.view.inputmethod.InputMethodManager
            imm.showSoftInput(
                binding.etBleFilter,
                android.view.inputmethod.InputMethodManager.SHOW_IMPLICIT
            )
        }

        binding.etBleFilter.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) {
                // Show keyboard when EditText gains focus
                val imm =
                    requireContext().getSystemService(android.content.Context.INPUT_METHOD_SERVICE) as android.view.inputmethod.InputMethodManager
                imm.showSoftInput(
                    binding.etBleFilter,
                    android.view.inputmethod.InputMethodManager.SHOW_IMPLICIT
                )
            }
        }
    }
}
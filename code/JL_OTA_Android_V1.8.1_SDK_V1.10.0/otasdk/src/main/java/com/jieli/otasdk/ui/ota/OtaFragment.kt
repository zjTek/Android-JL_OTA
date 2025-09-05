package com.jieli.otasdk.ui.ota


import android.Manifest
import android.annotation.SuppressLint
import android.bluetooth.BluetoothDevice
import android.content.ActivityNotFoundException
import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.PopupWindow
import android.widget.TextView
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.contract.ActivityResultContracts.StartActivityForResult
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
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



/**
 * 升级界面
 */
@RuntimePermissions
class OtaFragment : BaseBluetoothFragment() {

    private lateinit var binding: FragmentOtaBinding
    private lateinit var otaViewModel: OTAViewModel
    private lateinit var downloadFileViewModel: DownloadFileViewModel
    private lateinit var connectViewModel: ConnectViewModel
    private lateinit var adapter: FileAdapter

    private lateinit var filePickerLauncher: ActivityResultLauncher<String>
    
    // Auto OTA properties
    private var isAutoModeEnabled = false
    private var deviceNameFilter = ""
    private var isAutoScanning = false
    private var isAutoConnecting = false
    private var isAutoOtaInProgress = false
    
    // Version management
    private var selectedFileVersion: String? = null
    private val deviceVersionMap = mutableMapOf<String, String>() // MAC -> Version
    private var currentScannedDevices = mutableListOf<ScanDevice>()
    private var currentDeviceIndex = 0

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
        connectViewModel = ViewModelProvider(requireActivity())[ConnectViewModel::class.java]
        initUI()
        observeCallback()
        observeAutoModeCallbacks()
        updateOTAConnectionUI(otaViewModel.isConnected(), otaViewModel.getConnectedDevice())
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

        // Initialize auto mode UI
//        binding.switchAutoMode.setOnCheckedChangeListener { _, isChecked ->
//            if (isChecked) {
//                val filter = binding.etDeviceFilter.text.toString().trim()
//                enableAutoMode(filter)
//                binding.tvAutoStatus.text = "Auto mode enabled - scanning for devices..."
//                binding.etDeviceFilter.isEnabled = false
//            } else {
//                disableAutoMode()
//                binding.tvAutoStatus.text = "Auto mode disabled"
//                binding.etDeviceFilter.isEnabled = true
//            }
//        }

        binding.ibtnFileOperation.setOnClickListener { view ->
            tryToCheckStorageEnvironment {
                if (it == true) {
                    AddFileWayWindow(requireContext()) { op ->
                        when (op) {
                            AddFileWayWindow.OP_SELECT_LOCAL_FILE -> {
                                //  跳到本地文件浏览
                                try {
                                    // "application/octet-stream" 在小米手机有兼容性问题，需要用 "application/*" 或者 ”*/*“
                                    filePickerLauncher.launch("application/*")
                                }catch (e: ActivityNotFoundException){
                                    showTips(getString(R.string.read_file_failed))
                                }
                            }

                            AddFileWayWindow.OP_SELECT_WEB_FILE -> {
                                //  传输升级文件 从电脑
                                UIHelper.showWebFileTransferDialog(
                                    requireContext(),
                                    childFragmentManager
                                ) {
                                    otaViewModel.readFileList()
                                }
                            }

                            AddFileWayWindow.OP_SCAN_QR_CODE -> {
                                toQrScanFragmentWithPermissionCheck()
                            }
                        }
                    }.show(view)
                }
            }
        }
        binding.btnUpgrade.setOnClickListener {
            val pathList = adapter.getSelectedItems()
            JL_Log.w(TAG, "ota file size : ${pathList.size}")
            if (pathList.isEmpty()) {
                showTips(getString(R.string.ota_please_chose_file))
                return@setOnClickListener
            }
//            if (otaViewModel.getDeviceInfo() == null) {
//                showTips(getString(R.string.bt_not_connect_device))
//                return@setOnClickListener
//            }

            val filter = binding.etDeviceFilter.text.toString().trim()
            enableAutoMode(filter)



//            showOTADialog()
//            otaViewModel.startOTA(pathList[0])
        }
    }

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
            
            // Extract version from selected file if any
            val selectedFiles = adapter.getSelectedItems()
            if (selectedFiles.isNotEmpty()) {
                val fileName = selectedFiles[0]
                selectedFileVersion = extractVersionFromFileName(fileName)
                JL_Log.d(TAG, "Extracted version from file '$fileName': $selectedFileVersion")
            }
        }
        otaViewModel.otaConnectionMLD.observe(viewLifecycleOwner) { otaConnection ->
            JL_Log.d(TAG, "otaConnection", "$otaConnection")
            updateOTAConnectionUI(
                otaConnection.state == StateCode.CONNECTION_OK,
                otaConnection.device
            )
        }
        otaViewModel.mandatoryUpgradeMLD.observe(viewLifecycleOwner) { device ->
            JL_Log.d(
                TAG, "mandatoryUpgrade", "device : ${
                    AppUtil.printBtDeviceInfo(device)
                }"
            )
            (requireActivity() as MainActivity).switchSubFragment(1)
            if (!otaViewModel.isOTA()) {
                showTips(getString(R.string.device_must_mandatory_upgrade))
            }
        }
        otaViewModel.otaStateMLD.observe(viewLifecycleOwner) { otaState ->
            otaState?.let {
                JL_Log.d(TAG, "otaStateMLD", "$it")
                when (otaState.state) {
                    OTAState.OTA_STATE_IDLE -> { //OTA结束
                        val otaEnd = otaState as OTAEnd
                        updateConnectedDeviceInfo(
                            otaViewModel.isDeviceConnected(otaEnd.device),
                            otaEnd.device
                        )
                        
                        // Handle auto mode loop after OTA completion
                        if (isAutoModeEnabled && isAutoOtaInProgress) {
                            isAutoOtaInProgress = false
                            JL_Log.d(TAG, "Auto OTA completed, updating version map")
                            updateAutoStatus("OTA completed - updating version map...")
                            
                            // Update device version map with the uploaded version
                            updateDeviceVersionAfterOTA()
                            
                            // Disconnect current device and restart the auto process
                            otaEnd.device?.let { device ->
                                connectViewModel.disconnectBtDevice(device)
                            }
                            lifecycleScope.launch {
                                delay(3000) // Wait 3 seconds before restarting
                                startAutoScan()
                            }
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
            if (!isAutoModeEnabled || !isFragmentValid) return@observe
            
            when (result.state) {
                ScanResult.SCAN_STATUS_IDLE -> {  // Scan finished
                    if (isAutoScanning) {
                        isAutoScanning = false
                        // Filter devices by version and start processing
                        val allDevices = connectViewModel.scanDeviceList
                        currentScannedDevices = filterDevicesByVersion(allDevices).toMutableList()
                        currentDeviceIndex = 0
                        
                        JL_Log.d(TAG, "Scan finished. Found ${currentScannedDevices.size} devices needing OTA")
                        updateAutoStatus("Found ${currentScannedDevices.size} devices needing OTA")
                        
                        if (currentScannedDevices.isNotEmpty()) {
                            processNextDevice()
                        } else {
                            JL_Log.d(TAG, "No devices need OTA, restarting scan")
                            lifecycleScope.launch {
                                delay(3000)
                                startAutoScan()
                            }
                        }
                    }
                }
                ScanResult.SCAN_STATUS_SCANNING -> { // Scan started
                    if (isAutoScanning) {
                        JL_Log.d(TAG, "Auto scan started")
                        updateAutoStatus("Scanning for devices...")
                    }
                }
                ScanResult.SCAN_STATUS_FOUND_DEV -> { // Device found
                    // Just collect devices, processing happens when scan is idle
                }
            }
        }
        
        // Observe device connection for auto mode
        connectViewModel.deviceConnectionMLD.observe(viewLifecycleOwner) { deviceConnection ->
            if (!isAutoModeEnabled || !isFragmentValid) return@observe
            
            when (deviceConnection.state) {
                StateCode.CONNECTION_OK -> { // Device connected
                    if (isAutoConnecting) {
                        isAutoConnecting = false
                        if (otaViewModel.getDeviceInfo() != null) {
                            JL_Log.d(TAG, "Auto connected to device: ${otaViewModel.getDeviceInfo()}")
                            updateAutoStatus("Connected to device - reading version...")
                            
                            // Read device version via BLE command 0x39
                            lifecycleScope.launch {
                                delay(1000) // Wait for connection to stabilize
                                readDeviceVersion()
                            }
                        }
                    }
                }
                StateCode.CONNECTION_FAILED, StateCode.CONNECTION_DISCONNECT -> { // Connection failed
                    if (isAutoConnecting) {
                        isAutoConnecting = false
                        JL_Log.w(TAG, "Auto connection failed, restarting scan")
                        // Restart the auto process
                        lifecycleScope.launch {
                            delay(2000) // Wait 2 seconds before restarting
                            startAutoScan()
                        }
                    }
                }
            }
        }
    }

    @SuppressLint("MissingPermission")
    private fun isValidDeviceForAutoMode(scanDevice: ScanDevice): Boolean {
        if (deviceNameFilter.isEmpty()) return true
        
        val deviceName = scanDevice.device.name ?: scanDevice.device.address
        return deviceName.startsWith(deviceNameFilter, ignoreCase = true)
    }

    @SuppressLint("MissingPermission")
    private fun connectToFirstValidDevice(scanDevice: ScanDevice) {
//        val validDevices = connectViewModel.scanDeviceList.filter { isValidDeviceForAutoMode(it) }
//        if (validDevices.isNotEmpty()) {
//            val firstDevice = validDevices.first()
//            JL_Log.d(TAG, "Auto connecting to first valid device: ${firstDevice.device.name}")
            isAutoConnecting = true
            connectViewModel.connectBtDevice(scanDevice.device)
//        } else {
//            JL_Log.w(TAG, "No valid devices found for auto mode, restarting scan")
//            // Restart scan if no valid devices found
//            lifecycleScope.launch {
//                delay(3000) // Wait 3 seconds before restarting
//                startAutoScan()
//            }
//        }
    }

    private fun startAutoOTA() {
        if (isAutoOtaInProgress) return
        
        val pathList = adapter.getSelectedItems()
        if (pathList.isEmpty()) {
            JL_Log.w(TAG, "No OTA file selected for auto mode")
            // Restart the process
            lifecycleScope.launch {
                delay(2000)
                startAutoScan()
            }
            return
        }
        
        if (otaViewModel.getDeviceInfo() == null) {
            JL_Log.w(TAG, "Device info not available for auto OTA")
            return
        }
        
        JL_Log.d(TAG, "Starting auto OTA with file: ${pathList[0]}")
        isAutoOtaInProgress = true
        updateAutoStatus("OTA in progress...")
        showOTADialog()
        otaViewModel.startOTA(pathList[0])
    }

    private fun startAutoScan() {
        if (!isAutoModeEnabled || isAutoScanning) return
        
        if (!PermissionUtil.hasBluetoothPermission(requireContext()) || 
            !PermissionUtil.hasLocationPermission(requireContext())) {
            JL_Log.w(TAG, "Missing permissions for auto scan")
            return
        }
        
        tryToCheckBluetoothEnvironment(false) { isBluetoothOk ->
            if (isBluetoothOk) {
                isAutoScanning = true
                connectViewModel.startScan()
                JL_Log.d(TAG, "Started auto scan with filter: '$deviceNameFilter'")
            }
        }
    }

    fun enableAutoMode(deviceNameFilter: String) {
        this.deviceNameFilter = deviceNameFilter
        this.isAutoModeEnabled = true
        
        // Ensure we have a selected file version
        val selectedFiles = adapter.getSelectedItems()
        if (selectedFiles.isNotEmpty()) {
            val fileName = selectedFiles[0]
            selectedFileVersion = extractVersionFromFileName(fileName)
            JL_Log.d(TAG, "Auto mode enabled with file version: $selectedFileVersion")
        } else {
            JL_Log.w(TAG, "No file selected for auto mode")
            showTips(getString(R.string.ota_please_chose_file))
            return
        }
        
        JL_Log.d(TAG, "Auto mode enabled with filter: '$deviceNameFilter'")
        updateAutoStatus("Auto mode enabled - scanning for devices...")
        startAutoScan()
    }

    fun disableAutoMode() {
        isAutoModeEnabled = false
        isAutoScanning = false
        isAutoConnecting = false
        isAutoOtaInProgress = false
        connectViewModel.stopScan()
        updateAutoStatus("Auto mode disabled")
        JL_Log.d(TAG, "Auto mode disabled")
    }

    private fun updateAutoStatus(status: String) {
        if (isFragmentValid) {
            binding.tvAutoStatus.text = status
        }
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
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU && !PermissionUtil.hasReadStoragePermission(requireContext())) {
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

    private fun updateOTABtn(isConnected: Boolean) {
        binding.btnUpgrade.let {
            it.isEnabled = isConnected
            it.visibility = if (otaViewModel.isOTA()) {
                View.INVISIBLE
            } else {
                View.VISIBLE
            }
            it.setBackgroundResource(
                if (isConnected) {
                    R.drawable.bg_btn_upgrade
                } else {
                    R.drawable.dbg_btn_unenable
                }
            )
        }
    }

    private fun updateOTAConnectionUI(isConnected: Boolean, device: BluetoothDevice?) {
        if (!isFragmentValid) return
        updateOTABtn(isConnected)
        updateConnectedDeviceInfo(isConnected, device)
    }

    private fun updateConnectedDeviceInfo(isConnected: Boolean, device: BluetoothDevice?) {
        if (!isFragmentValid) return
        binding.tvConnectDevTypeVale.text = if (!isConnected) {
            ""
        } else {
            DeviceUtil.getBtDeviceTypeString(requireContext(), device)
        }
        binding.tvConnectStatus.let {
            it.text = if (isConnected) {
                getString(R.string.device_status_connected)
            } else {
                getString(R.string.device_status_disconnected)
            }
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
    
    /**
     * Extract version from file name in format S6_x.y.z_2M.ufw
     * @param fileName The file name to extract version from
     * @return Version string in format x.y.z or null if not found
     */
    private fun extractVersionFromFileName(fileName: String): String? {
        val regex = Regex("S6_(\\d+\\.\\d+\\.\\d+)_2M\\.ufw")
        val matchResult = regex.find(fileName)
        return matchResult?.groupValues?.get(1)
    }
    
    /**
     * Compare two version strings in format x.y.z
     * @param version1 First version
     * @param version2 Second version
     * @return -1 if version1 < version2, 0 if equal, 1 if version1 > version2
     */
    private fun compareVersions(version1: String, version2: String): Int {
        val v1Parts = version1.split(".").map { it.toIntOrNull() ?: 0 }
        val v2Parts = version2.split(".").map { it.toIntOrNull() ?: 0 }
        
        val maxLength = maxOf(v1Parts.size, v2Parts.size)
        
        for (i in 0 until maxLength) {
            val v1Part = v1Parts.getOrNull(i) ?: 0
            val v2Part = v2Parts.getOrNull(i) ?: 0
            
            when {
                v1Part < v2Part -> return -1
                v1Part > v2Part -> return 1
            }
        }
        return 0
    }
    
    /**
     * Filter devices based on version comparison
     * @param devices List of scanned devices
     * @return Filtered list of devices that need OTA
     */
    private fun filterDevicesByVersion(devices: List<ScanDevice>): List<ScanDevice> {
        if (selectedFileVersion == null) return devices
        
        return devices.filter { scanDevice ->
            val macAddress = scanDevice.device.address
            val storedVersion = deviceVersionMap[macAddress]
            
            if (storedVersion == null) {
                // No stored version, device needs OTA
                true
            } else {
                // Compare stored version with selected file version
                val comparison = compareVersions(storedVersion, selectedFileVersion!!)
                comparison < 0 // Device needs OTA if stored version is lower
            }
        }
    }
    
    /**
     * Send BLE command 0x39 to read device version
     * 
     * Note: This method currently simulates the BLE command. In a real implementation,
     * you would need to:
     * 1. Use BleManager or similar to send command 0x39
     * 2. Parse the response to extract the version string
     * 3. Call handleDeviceVersionResponse() with the actual version
     * 
     * Example implementation:
     * BleManager.getInstance().sendCommand(0x39) { response ->
     *     val version = parseVersionFromResponse(response)
     *     handleDeviceVersionResponse(version)
     * }
     */
    private fun readDeviceVersion() {
        JL_Log.d(TAG, "Reading device version via BLE command 0x39")
        
        // For now, simulate reading version - replace with actual BLE implementation
        lifecycleScope.launch {
            delay(1000) // Simulate BLE communication delay
            val simulatedVersion = "1.0.0" // Replace with actual version from BLE
            handleDeviceVersionResponse(simulatedVersion)
        }
    }
    
    /**
     * Handle response from BLE command 0x39
     * @param deviceVersion The version read from device
     */
    private fun handleDeviceVersionResponse(deviceVersion: String) {
        val connectedDevice = otaViewModel.getConnectedDevice()
        if (connectedDevice == null) {
            JL_Log.w(TAG, "No connected device to handle version response")
            return
        }
        
        val macAddress = connectedDevice.address
        val fileVersion = selectedFileVersion
        
        if (fileVersion == null) {
            JL_Log.w(TAG, "No selected file version to compare")
            return
        }
        
        JL_Log.d(TAG, "Device version: $deviceVersion, File version: $fileVersion")
        
        val comparison = compareVersions(deviceVersion, fileVersion)
        
        when {
            comparison >= 0 -> {
                // Device version is higher or equal to file version
                JL_Log.d(TAG, "Device version is up to date, disconnecting")
                deviceVersionMap[macAddress] = deviceVersion
                connectViewModel.disconnectBtDevice(connectedDevice)
                
                // Move to next device
                processNextDevice()
            }
            comparison < 0 -> {
                // Device version is lower, start OTA
                JL_Log.d(TAG, "Device needs OTA, starting auto OTA")
                startAutoOTA()
            }
        }
    }
    
    /**
     * Process the next device in the filtered list
     */
    @SuppressLint("MissingPermission")
    private fun processNextDevice() {
        if (currentDeviceIndex >= currentScannedDevices.size) {
            // All devices processed, restart scan
            JL_Log.d(TAG, "All devices processed, restarting scan")
            lifecycleScope.launch {
                delay(2000)
                startAutoScan()
            }
            return
        }
        
        val nextDevice = currentScannedDevices[currentDeviceIndex]
        currentDeviceIndex++
        
        JL_Log.d(TAG, "Processing device ${nextDevice.device.name} (${nextDevice.device.address})")
        connectToFirstValidDevice(nextDevice)
    }
    
    /**
     * Update device version map after OTA completion
     */
    private fun updateDeviceVersionAfterOTA() {
        val connectedDevice = otaViewModel.getConnectedDevice()
        if (connectedDevice != null && selectedFileVersion != null) {
            deviceVersionMap[connectedDevice.address] = selectedFileVersion!!
            JL_Log.d(TAG, "Updated device version map: ${connectedDevice.address} -> $selectedFileVersion")
        }
    }
}
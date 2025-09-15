package com.jieli.otasdk.ui.ota;

/**
 * 升级界面
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u00b6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 d2\u00020\u0001:\u0001dB\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J$\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010\'\u001a\u0004\u0018\u00010(H\u0016J\u001a\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\"2\b\u0010\'\u001a\u0004\u0018\u00010(H\u0016J\b\u0010,\u001a\u00020*H\u0016J\b\u0010-\u001a\u00020*H\u0002J-\u0010.\u001a\u00020*2\u0006\u0010/\u001a\u00020\u001e2\u000e\u00100\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u0014012\u0006\u00102\u001a\u000203H\u0017\u00a2\u0006\u0002\u00104J\b\u00105\u001a\u00020*H\u0016J\b\u00106\u001a\u00020*H\u0002J\u001c\u00107\u001a\u00020*2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020*09H\u0002J\b\u0010:\u001a\u00020*H\u0003J\b\u0010;\u001a\u00020*H\u0003J\b\u0010<\u001a\u00020*H\u0002J\u0010\u0010=\u001a\u00020*2\u0006\u0010>\u001a\u00020\u001cH\u0003J\b\u0010?\u001a\u00020*H\u0002J\u0010\u0010@\u001a\u00020*2\u0006\u0010A\u001a\u00020\u0014H\u0002J\b\u0010B\u001a\u00020*H\u0002J\u000e\u0010C\u001a\u00020*2\u0006\u0010\u0015\u001a\u00020\u0014J\u0006\u0010D\u001a\u00020*J\u0014\u0010G\u001a\u00020*2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00170FJ\b\u0010H\u001a\u00020*H\u0007J\u0010\u0010I\u001a\u00020*2\u0006\u0010J\u001a\u00020KH\u0007J\b\u0010L\u001a\u00020*H\u0007J\b\u0010M\u001a\u00020*H\u0007J\b\u0010N\u001a\u00020*H\u0002J\b\u0010O\u001a\u00020*H\u0002J\b\u0010P\u001a\u00020*H\u0002J\b\u0010Q\u001a\u00020*H\u0003J\u0010\u0010R\u001a\u00020\u00172\b\u0010S\u001a\u0004\u0018\u00010TJ\u0018\u0010U\u001a\u00020*2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020\u0014H\u0002J\u0010\u0010Y\u001a\u00020*2\u0006\u0010X\u001a\u00020\u0014H\u0002J\u0010\u0010Z\u001a\u00020*2\u0006\u0010X\u001a\u00020\u0014H\u0002J\u0010\u0010[\u001a\u00020*2\u0006\u0010X\u001a\u00020\u0014H\u0002J\u0010\u0010\\\u001a\u00020*2\u0006\u0010X\u001a\u00020\u0014H\u0002J\b\u0010]\u001a\u00020*H\u0002J\b\u0010^\u001a\u00020*H\u0002J\u0010\u0010_\u001a\u00020*2\u0006\u0010`\u001a\u00020\u0014H\u0002J\u0010\u0010a\u001a\u00020*2\u0006\u0010b\u001a\u00020\u0014H\u0002J\u0010\u0010c\u001a\u00020*2\u0006\u0010b\u001a\u00020\u0014H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010E\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010FX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006e"}, d2 = {"Lcom/jieli/otasdk/ui/ota/OtaFragment;", "Lcom/jieli/otasdk/ui/device/BaseBluetoothFragment;", "<init>", "()V", "binding", "Lcom/jieli/otasdk/databinding/FragmentOtaBinding;", "otaViewModel", "Lcom/jieli/otasdk/ui/ota/OTAViewModel;", "downloadFileViewModel", "Lcom/jieli/otasdk/ui/ota/DownloadFileViewModel;", "connectViewModel", "Lcom/jieli/otasdk/ui/device/ConnectViewModel;", "adapter", "Lcom/jieli/otasdk/ui/ota/FileAdapter;", "logAdapter", "Lcom/jieli/otasdk/ui/ota/adapter/LogAdapter;", "sharedPreferences", "Landroid/content/SharedPreferences;", "filePickerLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "deviceNameFilter", "isAutoScanning", "", "isAutoOtaInProgress", "isOtaInProgress", "currentScannedDevices", "", "Lcom/jieli/otasdk/data/model/device/ScanDevice;", "currentAttempt", "", "saveFilterRunnable", "Ljava/lang/Runnable;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onResume", "setupKeyboardListener", "onRequestPermissionsResult", "requestCode", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onDestroy", "initUI", "checkSelfBluetoothEnvironment", "callback", "Lkotlin/Function1;", "observeCallback", "observeAutoModeCallbacks", "triggerReScan", "connectToFirstValidDevice", "scanDevice", "startAutoOTA", "updateAutoStatus", "msg", "startAutoScan", "enableAutoMode", "disableAutoMode", "storageCallback", "Landroidx/core/util/Consumer;", "tryToCheckStorageEnvironment", "grantExternalPermission", "showRationaleForStoragePermission", "request", "Lpermissions/dispatcher/PermissionRequest;", "onStoragePermissionsNeverAskAgain", "onStoragePermissionsDenied", "checkExternalStorageEnvironment", "onStorageSuccess", "onStorageFail", "processNextDevice", "isManufacturerDataStartsWith0585", "advertiseData", "", "addLogEntry", "level", "Lcom/jieli/otasdk/data/model/LogLevel;", "message", "addDebugLog", "addInfoLog", "addWarningLog", "addErrorLog", "clearAllFiles", "loadSavedPreferences", "saveDeviceFilter", "filter", "saveSelectedFile", "filePath", "selectFileByPath", "Companion", "PBOTA_V1.2_1_release"})
@permissions.dispatcher.RuntimePermissions()
public final class OtaFragment extends com.jieli.otasdk.ui.device.BaseBluetoothFragment {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String PREFS_NAME = "ota_fragment_prefs";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_DEVICE_FILTER = "device_name_filter";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_SELECTED_FILE = "selected_file_path";
    private com.jieli.otasdk.databinding.FragmentOtaBinding binding;
    private com.jieli.otasdk.ui.ota.OTAViewModel otaViewModel;
    private com.jieli.otasdk.ui.ota.DownloadFileViewModel downloadFileViewModel;
    private com.jieli.otasdk.ui.device.ConnectViewModel connectViewModel;
    private com.jieli.otasdk.ui.ota.FileAdapter adapter;
    private com.jieli.otasdk.ui.ota.adapter.LogAdapter logAdapter;
    private android.content.SharedPreferences sharedPreferences;
    private androidx.activity.result.ActivityResultLauncher<java.lang.String> filePickerLauncher;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String deviceNameFilter = "";
    private boolean isAutoScanning = false;
    private boolean isAutoOtaInProgress = false;
    private boolean isOtaInProgress = false;
    @org.jetbrains.annotations.NotNull()
    private java.util.List<? extends com.jieli.otasdk.data.model.device.ScanDevice> currentScannedDevices;
    private int currentAttempt = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.Runnable saveFilterRunnable = null;
    @org.jetbrains.annotations.Nullable()
    private androidx.core.util.Consumer<java.lang.Boolean> storageCallback;
    @org.jetbrains.annotations.NotNull()
    public static final com.jieli.otasdk.ui.ota.OtaFragment.Companion Companion = null;
    
    public OtaFragment() {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public android.view.View onCreateView(@org.jetbrains.annotations.NotNull()
    android.view.LayoutInflater inflater, @org.jetbrains.annotations.Nullable()
    android.view.ViewGroup container, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
        return null;
    }
    
    @java.lang.Override()
    public void onViewCreated(@org.jetbrains.annotations.NotNull()
    android.view.View view, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    @java.lang.Override()
    public void onResume() {
    }
    
    private final void setupKeyboardListener() {
    }
    
    @java.lang.Override()
    @kotlin.Suppress(names = {"DEPRECATION"})
    @java.lang.Deprecated()
    public void onRequestPermissionsResult(int requestCode, @org.jetbrains.annotations.NotNull()
    java.lang.String[] permissions, @org.jetbrains.annotations.NotNull()
    int[] grantResults) {
    }
    
    @java.lang.Override()
    public void onDestroy() {
    }
    
    private final void initUI() {
    }
    
    private final void checkSelfBluetoothEnvironment(kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> callback) {
    }
    
    @android.annotation.SuppressLint(value = {"MissingPermission"})
    private final void observeCallback() {
    }
    
    @android.annotation.SuppressLint(value = {"MissingPermission"})
    private final void observeAutoModeCallbacks() {
    }
    
    private final void triggerReScan() {
    }
    
    @android.annotation.SuppressLint(value = {"MissingPermission"})
    private final void connectToFirstValidDevice(com.jieli.otasdk.data.model.device.ScanDevice scanDevice) {
    }
    
    private final void startAutoOTA() {
    }
    
    private final void updateAutoStatus(java.lang.String msg) {
    }
    
    private final void startAutoScan() {
    }
    
    public final void enableAutoMode(@org.jetbrains.annotations.NotNull()
    java.lang.String deviceNameFilter) {
    }
    
    public final void disableAutoMode() {
    }
    
    public final void tryToCheckStorageEnvironment(@org.jetbrains.annotations.NotNull()
    androidx.core.util.Consumer<java.lang.Boolean> callback) {
    }
    
    @permissions.dispatcher.NeedsPermission(value = {"android.permission.READ_EXTERNAL_STORAGE"})
    public final void grantExternalPermission() {
    }
    
    @permissions.dispatcher.OnShowRationale(value = {"android.permission.READ_EXTERNAL_STORAGE"})
    public final void showRationaleForStoragePermission(@org.jetbrains.annotations.NotNull()
    permissions.dispatcher.PermissionRequest request) {
    }
    
    @permissions.dispatcher.OnNeverAskAgain(value = {"android.permission.READ_EXTERNAL_STORAGE"})
    public final void onStoragePermissionsNeverAskAgain() {
    }
    
    @permissions.dispatcher.OnPermissionDenied(value = {"android.permission.READ_EXTERNAL_STORAGE"})
    public final void onStoragePermissionsDenied() {
    }
    
    private final void checkExternalStorageEnvironment() {
    }
    
    private final void onStorageSuccess() {
    }
    
    private final void onStorageFail() {
    }
    
    /**
     * Process the next device in the filtered list
     */
    @android.annotation.SuppressLint(value = {"MissingPermission"})
    private final void processNextDevice() {
    }
    
    public final boolean isManufacturerDataStartsWith0585(@org.jetbrains.annotations.Nullable()
    byte[] advertiseData) {
        return false;
    }
    
    /**
     * Add a log entry to the log display
     */
    private final void addLogEntry(com.jieli.otasdk.data.model.LogLevel level, java.lang.String message) {
    }
    
    /**
     * Add debug log entry
     */
    private final void addDebugLog(java.lang.String message) {
    }
    
    /**
     * Add info log entry
     */
    private final void addInfoLog(java.lang.String message) {
    }
    
    /**
     * Add warning log entry
     */
    private final void addWarningLog(java.lang.String message) {
    }
    
    /**
     * Add error log entry
     */
    private final void addErrorLog(java.lang.String message) {
    }
    
    /**
     * Clear all files from the file list
     */
    private final void clearAllFiles() {
    }
    
    /**
     * Load saved preferences and restore UI state
     */
    private final void loadSavedPreferences() {
    }
    
    /**
     * Save device name filter to preferences
     */
    private final void saveDeviceFilter(java.lang.String filter) {
    }
    
    /**
     * Save selected file path to preferences
     */
    private final void saveSelectedFile(java.lang.String filePath) {
    }
    
    /**
     * Try to select a file by its path in the current file list
     */
    private final void selectFileByPath(java.lang.String filePath) {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2 = {"Lcom/jieli/otasdk/ui/ota/OtaFragment$Companion;", "", "<init>", "()V", "PREFS_NAME", "", "KEY_DEVICE_FILTER", "KEY_SELECTED_FILE", "PBOTA_V1.2_1_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}
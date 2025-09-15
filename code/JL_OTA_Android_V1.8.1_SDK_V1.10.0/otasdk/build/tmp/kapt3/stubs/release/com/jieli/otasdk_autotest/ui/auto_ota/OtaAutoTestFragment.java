package com.jieli.otasdk_autotest.ui.auto_ota;

/**
 * 升级界面
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001d\u001a\u00020\u001bH\u0016J\u0010\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020 H\u0016J-\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020#2\u000e\u0010$\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0%2\u0006\u0010&\u001a\u00020\'H\u0017\u00a2\u0006\u0002\u0010(J\b\u0010)\u001a\u00020\u001bH\u0016J\b\u0010*\u001a\u00020\u001bH\u0007J\u0012\u0010+\u001a\u00020\u001b2\b\u0010,\u001a\u0004\u0018\u00010-H\u0007J\b\u0010.\u001a\u00020\u001bH\u0007J\b\u0010/\u001a\u00020\u001bH\u0002J\b\u00100\u001a\u00020\u001bH\u0002J\u0010\u00101\u001a\u00020\u001b2\u0006\u00102\u001a\u00020 H\u0002J\u001a\u00103\u001a\u00020\u001b2\u0006\u00102\u001a\u00020 2\b\u00104\u001a\u0004\u0018\u000105H\u0002J\u0012\u00106\u001a\u00020\u001b2\b\u00104\u001a\u0004\u0018\u000105H\u0002J\b\u00107\u001a\u00020\u001bH\u0002J\b\u00108\u001a\u00020\u001bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082.\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u00100\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00069"}, d2 = {"Lcom/jieli/otasdk_autotest/ui/auto_ota/OtaAutoTestFragment;", "Lcom/jieli/otasdk/ui/ota/BaseFileFragment;", "<init>", "()V", "binding", "Lcom/jieli/otasdk/databinding/FragmentOtaBinding;", "otaViewModel", "Lcom/jieli/otasdk_autotest/ui/auto_ota/OTAAutoTestViewModel;", "downloadFileViewModel", "Lcom/jieli/otasdk/ui/ota/DownloadFileViewModel;", "adapter", "Lcom/jieli/otasdk/ui/ota/FileAdapter;", "filePickerLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "qrCodeLauncher", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onResume", "onHiddenChanged", "hidden", "", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onDestroy", "toQrScanFragment", "showRelationForCamera", "request", "Lpermissions/dispatcher/PermissionRequest;", "onCameraDenied", "initUI", "observeCallback", "updateOTABtn", "isConnected", "updateOTAConnectionUI", "device", "Landroid/bluetooth/BluetoothDevice;", "updateConnectedDeviceInfo", "showOTADialog", "showDownloadDialog", "PBOTA_V1.2_1_release"})
@permissions.dispatcher.RuntimePermissions()
public final class OtaAutoTestFragment extends com.jieli.otasdk.ui.ota.BaseFileFragment {
    private com.jieli.otasdk.databinding.FragmentOtaBinding binding;
    private com.jieli.otasdk_autotest.ui.auto_ota.OTAAutoTestViewModel otaViewModel;
    private com.jieli.otasdk.ui.ota.DownloadFileViewModel downloadFileViewModel;
    private com.jieli.otasdk.ui.ota.FileAdapter adapter;
    private androidx.activity.result.ActivityResultLauncher<java.lang.String> filePickerLauncher;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<android.content.Intent> qrCodeLauncher = null;
    
    public OtaAutoTestFragment() {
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
    
    @java.lang.Override()
    public void onHiddenChanged(boolean hidden) {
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
    
    @permissions.dispatcher.NeedsPermission(value = {"android.permission.CAMERA"})
    public final void toQrScanFragment() {
    }
    
    @permissions.dispatcher.OnShowRationale(value = {"android.permission.CAMERA"})
    public final void showRelationForCamera(@org.jetbrains.annotations.Nullable()
    permissions.dispatcher.PermissionRequest request) {
    }
    
    @permissions.dispatcher.OnPermissionDenied(value = {"android.permission.CAMERA"})
    public final void onCameraDenied() {
    }
    
    private final void initUI() {
    }
    
    private final void observeCallback() {
    }
    
    private final void updateOTABtn(boolean isConnected) {
    }
    
    private final void updateOTAConnectionUI(boolean isConnected, android.bluetooth.BluetoothDevice device) {
    }
    
    private final void updateConnectedDeviceInfo(android.bluetooth.BluetoothDevice device) {
    }
    
    private final void showOTADialog() {
    }
    
    private final void showDownloadDialog() {
    }
}
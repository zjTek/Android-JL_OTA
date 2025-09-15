package com.jieli.otasdk.ui.qr_code;

/**
 * @ClassName:      QrCodeFragment
 * @Description:     java类作用描述
 * @Author:         ZhangHuanMing
 * @CreateDate:     2023/4/25 9:23
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 72\u00020\u0001:\u00017B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J$\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u0019\u001a\u00020\fH\u0016J\u001a\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00142\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u001c\u001a\u00020\fH\u0016J\b\u0010\u001d\u001a\u00020\fH\u0016J-\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020 2\u000e\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020#0\"2\u0006\u0010$\u001a\u00020%H\u0016\u00a2\u0006\u0002\u0010&J\b\u0010\'\u001a\u00020\fH\u0002J\b\u0010(\u001a\u00020\fH\u0002J\u0010\u0010)\u001a\u00020\f2\u0006\u0010*\u001a\u00020\tH\u0002J\u0012\u0010+\u001a\u00020\f2\b\u0010,\u001a\u0004\u0018\u00010\u0011H\u0002J\u0010\u0010-\u001a\u00020\f2\u0006\u0010.\u001a\u00020#H\u0003J\b\u0010/\u001a\u00020\fH\u0007J\u0010\u00100\u001a\u00020\f2\u0006\u00101\u001a\u000202H\u0007J\b\u00103\u001a\u00020\fH\u0007J\b\u00104\u001a\u00020\fH\u0007J\u0010\u00105\u001a\u00020\f2\u0006\u00101\u001a\u000202H\u0007J\b\u00106\u001a\u00020\fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00110\u00110\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00068"}, d2 = {"Lcom/jieli/otasdk/ui/qr_code/QrCodeFragment;", "Lcom/jieli/otasdk/ui/base/BaseFragment;", "<init>", "()V", "mScanBinding", "Lcom/jieli/otasdk/databinding/FragmentQrCodeBinding;", "mSoundPoolUtil", "Lme/devilsen/czxing/util/SoundPoolUtil;", "mIsHasStoragePermission", "", "isLightOpen", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "mSelectImageLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onResume", "onViewCreated", "view", "onPause", "onDestroy", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "initTopBar", "initScanView", "updateLightUI", "isOpen", "decodeImage", "intent", "handleQrResult", "text", "selectPhotoFromAlbumBy33", "showRelationForReadStorageBy33", "request", "Lpermissions/dispatcher/PermissionRequest;", "onReadStorageDeniedBy33", "selectPhotoFromAlbum", "showRelationForReadStorage", "onReadStorageDenied", "Companion", "PBOTA_V1.2_1_release"})
@permissions.dispatcher.RuntimePermissions()
public final class QrCodeFragment extends com.jieli.otasdk.ui.base.BaseFragment {
    private com.jieli.otasdk.databinding.FragmentQrCodeBinding mScanBinding;
    private me.devilsen.czxing.util.SoundPoolUtil mSoundPoolUtil;
    private boolean mIsHasStoragePermission = false;
    private boolean isLightOpen = false;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<android.content.Intent> mSelectImageLauncher = null;
    public static final int QRCODE_HTTP = 9;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String QRCODE_HTTP_URL = "QRCODE_HTTP_URL";
    @org.jetbrains.annotations.NotNull()
    public static final com.jieli.otasdk.ui.qr_code.QrCodeFragment.Companion Companion = null;
    
    public QrCodeFragment() {
        super();
    }
    
    @java.lang.Override()
    public void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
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
    public void onResume() {
    }
    
    @java.lang.Override()
    public void onViewCreated(@org.jetbrains.annotations.NotNull()
    android.view.View view, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    @java.lang.Override()
    public void onPause() {
    }
    
    @java.lang.Override()
    public void onDestroy() {
    }
    
    @java.lang.Override()
    public void onRequestPermissionsResult(int requestCode, @org.jetbrains.annotations.NotNull()
    java.lang.String[] permissions, @org.jetbrains.annotations.NotNull()
    int[] grantResults) {
    }
    
    private final void initTopBar() {
    }
    
    private final void initScanView() {
    }
    
    private final void updateLightUI(boolean isOpen) {
    }
    
    private final void decodeImage(android.content.Intent intent) {
    }
    
    @android.annotation.SuppressLint(value = {"MissingPermission"})
    private final void handleQrResult(java.lang.String text) {
    }
    
    @androidx.annotation.RequiresApi(api = android.os.Build.VERSION_CODES.TIRAMISU)
    @permissions.dispatcher.NeedsPermission(value = {"android.permission.READ_MEDIA_IMAGES"})
    public final void selectPhotoFromAlbumBy33() {
    }
    
    @androidx.annotation.RequiresApi(api = android.os.Build.VERSION_CODES.TIRAMISU)
    @permissions.dispatcher.OnShowRationale(value = {"android.permission.READ_MEDIA_IMAGES"})
    public final void showRelationForReadStorageBy33(@org.jetbrains.annotations.NotNull()
    permissions.dispatcher.PermissionRequest request) {
    }
    
    @androidx.annotation.RequiresApi(api = android.os.Build.VERSION_CODES.TIRAMISU)
    @permissions.dispatcher.OnPermissionDenied(value = {"android.permission.READ_MEDIA_IMAGES"})
    public final void onReadStorageDeniedBy33() {
    }
    
    @permissions.dispatcher.NeedsPermission(value = {"android.permission.READ_EXTERNAL_STORAGE"})
    public final void selectPhotoFromAlbum() {
    }
    
    @permissions.dispatcher.OnShowRationale(value = {"android.permission.READ_EXTERNAL_STORAGE"})
    public final void showRelationForReadStorage(@org.jetbrains.annotations.NotNull()
    permissions.dispatcher.PermissionRequest request) {
    }
    
    @permissions.dispatcher.OnPermissionDenied(value = {"android.permission.READ_EXTERNAL_STORAGE"})
    public final void onReadStorageDenied() {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2 = {"Lcom/jieli/otasdk/ui/qr_code/QrCodeFragment$Companion;", "", "<init>", "()V", "QRCODE_HTTP", "", "QRCODE_HTTP_URL", "", "PBOTA_V1.2_1_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}
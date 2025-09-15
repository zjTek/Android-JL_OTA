package com.jieli.otasdk.ui.ota;

/**
 * @ClassName:      BaseFileFragment
 * @Description:    不读取外部文件夹是不需要这个权限的
 * @Author:         ZhangHuanMing
 * @CreateDate:     2022/11/7 11:30
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J-\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0017\u00a2\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\b\u0010\u0015\u001a\u00020\bH\u0007J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\b\u0010\u0019\u001a\u00020\bH\u0007J\b\u0010\u001a\u001a\u00020\bH\u0007J\b\u0010\u001b\u001a\u00020\bH\u0002J\b\u0010\u001c\u001a\u00020\bH\u0002J\b\u0010\u001d\u001a\u00020\bH\u0002J\u001e\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u00102\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0!H\u0002R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2 = {"Lcom/jieli/otasdk/ui/ota/BaseFileFragment;", "Lcom/jieli/otasdk/ui/base/BaseFragment;", "<init>", "()V", "callback", "Landroidx/core/util/Consumer;", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "tryToCheckStorageEnvironment", "grantExternalPermission", "showRationaleForPermission", "request", "Lpermissions/dispatcher/PermissionRequest;", "onPermissionsNeverAskAgain", "onPermissionsDenied", "checkExternalStorageEnvironment", "onSuccess", "onFail", "showOperationTipsDialog", "content", "method", "Lkotlin/Function0;", "PBOTA_V1.2_1_release"})
@permissions.dispatcher.RuntimePermissions()
public class BaseFileFragment extends com.jieli.otasdk.ui.base.BaseFragment {
    @org.jetbrains.annotations.Nullable()
    private androidx.core.util.Consumer<java.lang.Boolean> callback;
    
    public BaseFileFragment() {
        super();
    }
    
    @java.lang.Override()
    public void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    @java.lang.Override()
    @kotlin.Suppress(names = {"DEPRECATION"})
    @java.lang.Deprecated()
    public void onRequestPermissionsResult(int requestCode, @org.jetbrains.annotations.NotNull()
    java.lang.String[] permissions, @org.jetbrains.annotations.NotNull()
    int[] grantResults) {
    }
    
    public final void tryToCheckStorageEnvironment(@org.jetbrains.annotations.NotNull()
    androidx.core.util.Consumer<java.lang.Boolean> callback) {
    }
    
    @permissions.dispatcher.NeedsPermission(value = {"android.permission.READ_EXTERNAL_STORAGE"})
    public final void grantExternalPermission() {
    }
    
    @permissions.dispatcher.OnShowRationale(value = {"android.permission.READ_EXTERNAL_STORAGE"})
    public final void showRationaleForPermission(@org.jetbrains.annotations.NotNull()
    permissions.dispatcher.PermissionRequest request) {
    }
    
    @permissions.dispatcher.OnNeverAskAgain(value = {"android.permission.READ_EXTERNAL_STORAGE"})
    public final void onPermissionsNeverAskAgain() {
    }
    
    @permissions.dispatcher.OnPermissionDenied(value = {"android.permission.READ_EXTERNAL_STORAGE"})
    public final void onPermissionsDenied() {
    }
    
    private final void checkExternalStorageEnvironment() {
    }
    
    private final void onSuccess() {
    }
    
    private final void onFail() {
    }
    
    private final void showOperationTipsDialog(java.lang.String content, kotlin.jvm.functions.Function0<kotlin.Unit> method) {
    }
}
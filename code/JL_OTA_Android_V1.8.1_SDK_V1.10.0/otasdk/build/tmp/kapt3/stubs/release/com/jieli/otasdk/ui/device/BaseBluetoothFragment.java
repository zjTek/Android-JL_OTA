package com.jieli.otasdk.ui.device;

/**
 * @ClassName:      BaseBluetoothSanFragment
 * @Description:    蓝牙扫描权限
 * @Author:         ZhangHuanMing
 * @CreateDate:     2022/11/7 10:58
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J-\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u000e\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0017\u00a2\u0006\u0002\u0010\u0018J\b\u0010\u0019\u001a\u00020\rH\u0007J\u0010\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\b\u0010\u001d\u001a\u00020\rH\u0007J\b\u0010\u001e\u001a\u00020\rH\u0007J\b\u0010\u001f\u001a\u00020\rH\u0007J\u0010\u0010 \u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\b\u0010!\u001a\u00020\rH\u0007J\b\u0010\"\u001a\u00020\rH\u0007J\u001c\u0010#\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0010\u0010$\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010%\u001a\u00020\rH\u0002J\b\u0010&\u001a\u00020\rH\u0002J\u001c\u0010\'\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u00152\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0*R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006+"}, d2 = {"Lcom/jieli/otasdk/ui/device/BaseBluetoothFragment;", "Lcom/jieli/otasdk/ui/base/BaseFragment;", "<init>", "()V", "openBtLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "requestGPSLauncher", "callback", "Landroidx/core/util/Consumer;", "", "isUser", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "grantLocationPermission", "showRationaleForLocationPermission", "request", "Lpermissions/dispatcher/PermissionRequest;", "onLocationPermissionsNeverAskAgain", "onLocationPermissionsDenied", "grantBluetoothPermission", "showRationaleForBluetoothPermission", "onBluetoothPermissionsNeverAskAgain", "onBluetoothPermissionsDenied", "tryToCheckBluetoothEnvironment", "checkBluetoothEnvironment", "onSuccess", "onFail", "showOperationTipsDialog", "content", "method", "Lkotlin/Function0;", "PBOTA_V1.2_1_release"})
@permissions.dispatcher.RuntimePermissions()
public class BaseBluetoothFragment extends com.jieli.otasdk.ui.base.BaseFragment {
    
    /**
     * 打开蓝牙意图
     */
    private androidx.activity.result.ActivityResultLauncher<android.content.Intent> openBtLauncher;
    
    /**
     * 请求位置服务意图
     */
    private androidx.activity.result.ActivityResultLauncher<android.content.Intent> requestGPSLauncher;
    
    /**
     * 操作回调
     */
    @org.jetbrains.annotations.Nullable()
    private androidx.core.util.Consumer<java.lang.Boolean> callback;
    
    /**
     * 是否用户操作
     */
    private boolean isUser = false;
    
    public BaseBluetoothFragment() {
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
    
    @permissions.dispatcher.NeedsPermission(value = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public final void grantLocationPermission() {
    }
    
    @permissions.dispatcher.OnShowRationale(value = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public final void showRationaleForLocationPermission(@org.jetbrains.annotations.NotNull()
    permissions.dispatcher.PermissionRequest request) {
    }
    
    @permissions.dispatcher.OnNeverAskAgain(value = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public final void onLocationPermissionsNeverAskAgain() {
    }
    
    @permissions.dispatcher.OnPermissionDenied(value = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public final void onLocationPermissionsDenied() {
    }
    
    @permissions.dispatcher.NeedsPermission(value = {"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"})
    public final void grantBluetoothPermission() {
    }
    
    @permissions.dispatcher.OnShowRationale(value = {"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"})
    public final void showRationaleForBluetoothPermission(@org.jetbrains.annotations.NotNull()
    permissions.dispatcher.PermissionRequest request) {
    }
    
    @permissions.dispatcher.OnNeverAskAgain(value = {"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"})
    public final void onBluetoothPermissionsNeverAskAgain() {
    }
    
    @permissions.dispatcher.OnPermissionDenied(value = {"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"})
    public final void onBluetoothPermissionsDenied() {
    }
    
    public final void tryToCheckBluetoothEnvironment(boolean isUser, @org.jetbrains.annotations.NotNull()
    androidx.core.util.Consumer<java.lang.Boolean> callback) {
    }
    
    /**
     * 检查蓝牙环境
     * 1. 检查新蓝牙权限
     * 2. 检查定位权限
     * 3. 蓝牙是否打开
     * 4. 定位服务是否打开
     */
    private final void checkBluetoothEnvironment(boolean isUser) {
    }
    
    private final void onSuccess() {
    }
    
    private final void onFail() {
    }
    
    public final void showOperationTipsDialog(@org.jetbrains.annotations.NotNull()
    java.lang.String content, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> method) {
    }
}
package com.jieli.otasdk.ui.device;

/**
 * @author zqjasonZhong
 * @since 2022/9/8
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 连接设备逻辑实现
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0014\u001a\u00020\u0015H\u0014J\u0006\u0010\u0016\u001a\u00020\u0006J\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u0010\u0010\u0019\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u0018J\u0006\u0010\u001b\u001a\u00020\u0006J\u0006\u0010\u001c\u001a\u00020\u0006J\u0006\u0010\u001d\u001a\u00020\u0015J\u0010\u0010\u001e\u001a\u00020\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u0010\u0010!\u001a\u00020\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010 J\b\u0010\"\u001a\u00020\u0015H\u0016R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0013\u00a8\u0006#"}, d2 = {"Lcom/jieli/otasdk/ui/device/ConnectViewModel;", "Lcom/jieli/otasdk/ui/base/BluetoothViewModel;", "<init>", "()V", "bluetoothStateMLD", "Landroidx/lifecycle/MutableLiveData;", "", "getBluetoothStateMLD", "()Landroidx/lifecycle/MutableLiveData;", "scanResultMLD", "Lcom/jieli/otasdk/data/model/ScanResult;", "getScanResultMLD", "scanDeviceList", "", "Lcom/jieli/otasdk/data/model/device/ScanDevice;", "getScanDeviceList", "()Ljava/util/List;", "btEventCallback", "Lcom/jieli/otasdk/tool/bluetooth/OnBTEventCallback;", "Lcom/jieli/otasdk/tool/bluetooth/OnBTEventCallback;", "onCleared", "", "isSwitchOtaMode", "getScanFilter", "", "setScanFilter", "filter", "isScanning", "startScan", "stopScan", "connectBtDevice", "device", "Landroid/bluetooth/BluetoothDevice;", "disconnectBtDevice", "destroy", "PBOTA_V1.2_1_release"})
public final class ConnectViewModel extends com.jieli.otasdk.ui.base.BluetoothViewModel {
    
    /**
     * 回调蓝牙状态
     */
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> bluetoothStateMLD = null;
    
    /**
     * 回调搜索结果
     */
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.jieli.otasdk.data.model.ScanResult> scanResultMLD = null;
    
    /**
     * 缓存的搜索设备列表
     */
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.jieli.otasdk.data.model.device.ScanDevice> scanDeviceList = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.otasdk.tool.bluetooth.OnBTEventCallback btEventCallback = null;
    
    public ConnectViewModel() {
        super();
    }
    
    /**
     * 回调蓝牙状态
     */
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> getBluetoothStateMLD() {
        return null;
    }
    
    /**
     * 回调搜索结果
     */
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.MutableLiveData<com.jieli.otasdk.data.model.ScanResult> getScanResultMLD() {
        return null;
    }
    
    /**
     * 缓存的搜索设备列表
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.jieli.otasdk.data.model.device.ScanDevice> getScanDeviceList() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCleared() {
    }
    
    public final boolean isSwitchOtaMode() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getScanFilter() {
        return null;
    }
    
    public final void setScanFilter(@org.jetbrains.annotations.Nullable()
    java.lang.String filter) {
    }
    
    public final boolean isScanning() {
        return false;
    }
    
    public final boolean startScan() {
        return false;
    }
    
    public final void stopScan() {
    }
    
    public final void connectBtDevice(@org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice device) {
    }
    
    public final void disconnectBtDevice(@org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice device) {
    }
    
    @java.lang.Override()
    public void destroy() {
    }
}
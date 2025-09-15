package com.jieli.otasdk.tool.ota;

/**
 * 用于RCSP的第三方SDK接入OTA流程
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010\u0014\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0016J\u001c\u0010\u0015\u001a\u00020\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0012H\u0016J\u0010\u0010\u001a\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000eH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\f\u00a8\u0006\u001f"}, d2 = {"Lcom/jieli/otasdk/tool/ota/OTAManager;", "Lcom/jieli/jl_bt_ota/impl/BluetoothOTAManager;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "configHelper", "Lcom/jieli/otasdk/tool/config/ConfigHelper;", "bluetoothHelper", "Lcom/jieli/otasdk/tool/bluetooth/BluetoothHelper;", "btEventCallback", "Lcom/jieli/otasdk/tool/bluetooth/OnBTEventCallback;", "Lcom/jieli/otasdk/tool/bluetooth/OnBTEventCallback;", "getConnectedDevice", "Landroid/bluetooth/BluetoothDevice;", "getConnectedBluetoothGatt", "Landroid/bluetooth/BluetoothGatt;", "connectBluetoothDevice", "", "bluetoothDevice", "disconnectBluetoothDevice", "sendDataToDevice", "", "bytes", "", "release", "setReconnectAddr", "addr", "", "printDeviceInfo", "device", "PBOTA_V1.2_1_release"})
public final class OTAManager extends com.jieli.jl_bt_ota.impl.BluetoothOTAManager {
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.otasdk.tool.config.ConfigHelper configHelper = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.otasdk.tool.bluetooth.BluetoothHelper bluetoothHelper = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.otasdk.tool.bluetooth.OnBTEventCallback btEventCallback = null;
    
    public OTAManager(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super(null);
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public android.bluetooth.BluetoothDevice getConnectedDevice() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public android.bluetooth.BluetoothGatt getConnectedBluetoothGatt() {
        return null;
    }
    
    @java.lang.Override()
    public void connectBluetoothDevice(@org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice bluetoothDevice) {
    }
    
    @java.lang.Override()
    public void disconnectBluetoothDevice(@org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice bluetoothDevice) {
    }
    
    @java.lang.Override()
    public boolean sendDataToDevice(@org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice bluetoothDevice, @org.jetbrains.annotations.Nullable()
    byte[] bytes) {
        return false;
    }
    
    @java.lang.Override()
    public void release() {
    }
    
    public final void setReconnectAddr(@org.jetbrains.annotations.Nullable()
    java.lang.String addr) {
    }
    
    private final java.lang.String printDeviceInfo(android.bluetooth.BluetoothDevice device) {
        return null;
    }
}
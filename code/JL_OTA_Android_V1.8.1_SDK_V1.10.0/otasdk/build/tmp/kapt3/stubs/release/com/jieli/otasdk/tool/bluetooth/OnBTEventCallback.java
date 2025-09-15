package com.jieli.otasdk.tool.bluetooth;

/**
 * @author zqjasonZhong
 * @since 2022/9/14
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 蓝牙事件回调
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u001c\u0010\f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\"\u0010\u0011\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0016J.\u0010\u0014\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\"\u0010\u0019\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0016\u00a8\u0006\u001b"}, d2 = {"Lcom/jieli/otasdk/tool/bluetooth/OnBTEventCallback;", "", "<init>", "()V", "onAdapterChange", "", "bEnabled", "", "onDiscoveryChange", "bStart", "scanType", "", "onDiscovery", "device", "Landroid/bluetooth/BluetoothDevice;", "bleScanMessage", "Lcom/jieli/otasdk/tool/ota/ble/model/BleScanInfo;", "onDeviceConnection", "way", "status", "onReceiveData", "uuid", "Ljava/util/UUID;", "data", "", "onBleMtuChange", "mtu", "PBOTA_V1.2_1_release"})
public class OnBTEventCallback {
    
    public OnBTEventCallback() {
        super();
    }
    
    public void onAdapterChange(boolean bEnabled) {
    }
    
    public void onDiscoveryChange(boolean bStart, int scanType) {
    }
    
    public void onDiscovery(@org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice device, @org.jetbrains.annotations.Nullable()
    com.jieli.otasdk.tool.ota.ble.model.BleScanInfo bleScanMessage) {
    }
    
    public void onDeviceConnection(@org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice device, int way, int status) {
    }
    
    public void onReceiveData(@org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice device, int way, @org.jetbrains.annotations.Nullable()
    java.util.UUID uuid, @org.jetbrains.annotations.Nullable()
    byte[] data) {
    }
    
    public void onBleMtuChange(@org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice device, int mtu, int status) {
    }
}
package com.jieli.otasdk.data.model.device;

/**
 * @author zqjasonZhong
 * @since 2022/9/8
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 扫描设备
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0016\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0005H\u0016J\u0013\u0010\u001a\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u000f\u00a8\u0006\u001e"}, d2 = {"Lcom/jieli/otasdk/data/model/device/ScanDevice;", "", "device", "Landroid/bluetooth/BluetoothDevice;", "rssi", "", "data", "", "<init>", "(Landroid/bluetooth/BluetoothDevice;I[B)V", "getDevice", "()Landroid/bluetooth/BluetoothDevice;", "getRssi", "()I", "setRssi", "(I)V", "getData", "()[B", "setData", "([B)V", "state", "getState", "setState", "isDevConnected", "", "hashCode", "equals", "other", "toString", "", "PBOTA_V1.2_1_release"})
public class ScanDevice {
    @org.jetbrains.annotations.NotNull()
    private final android.bluetooth.BluetoothDevice device = null;
    private int rssi;
    @org.jetbrains.annotations.Nullable()
    private byte[] data;
    private int state = com.jieli.jl_bt_ota.constant.StateCode.CONNECTION_DISCONNECT;
    
    @kotlin.jvm.JvmOverloads()
    public ScanDevice(@org.jetbrains.annotations.NotNull()
    android.bluetooth.BluetoothDevice device, int rssi) {
        super();
    }
    
    @kotlin.jvm.JvmOverloads()
    public ScanDevice(@org.jetbrains.annotations.NotNull()
    android.bluetooth.BluetoothDevice device, int rssi, @org.jetbrains.annotations.Nullable()
    byte[] data) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final android.bluetooth.BluetoothDevice getDevice() {
        return null;
    }
    
    public final int getRssi() {
        return 0;
    }
    
    public final void setRssi(int p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final byte[] getData() {
        return null;
    }
    
    public final void setData(@org.jetbrains.annotations.Nullable()
    byte[] p0) {
    }
    
    public final int getState() {
        return 0;
    }
    
    public final void setState(int p0) {
    }
    
    public boolean isDevConnected() {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}
package com.jieli.otasdk.data.model.ota;

/**
 * @author zqjasonZhong
 * @since 2022/9/9
 * @email zhongzhuocheng@zh-jieli.com
 * @desc OTA回连状态
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\b\u0010\u0011\u001a\u00020\u0005H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u000e\"\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0012"}, d2 = {"Lcom/jieli/otasdk/data/model/ota/OTAReconnect;", "Lcom/jieli/otasdk/data/model/ota/OTAState;", "device", "Landroid/bluetooth/BluetoothDevice;", "reconnectAddress", "", "isNewWay", "", "<init>", "(Landroid/bluetooth/BluetoothDevice;Ljava/lang/String;Z)V", "getReconnectAddress", "()Ljava/lang/String;", "setReconnectAddress", "(Ljava/lang/String;)V", "()Z", "setNewWay", "(Z)V", "toString", "PBOTA_V1.2_1_release"})
public final class OTAReconnect extends com.jieli.otasdk.data.model.ota.OTAState {
    @org.jetbrains.annotations.Nullable()
    private java.lang.String reconnectAddress;
    private boolean isNewWay;
    
    public OTAReconnect(@org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice device, @org.jetbrains.annotations.Nullable()
    java.lang.String reconnectAddress, boolean isNewWay) {
        super(0, null);
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getReconnectAddress() {
        return null;
    }
    
    public final void setReconnectAddress(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
    }
    
    public final boolean isNewWay() {
        return false;
    }
    
    public final void setNewWay(boolean p0) {
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}
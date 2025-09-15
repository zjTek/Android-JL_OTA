package com.jieli.otasdk.data.model.ota;

/**
 * @author zqjasonZhong
 * @since 2022/9/9
 * @email zhongzhuocheng@zh-jieli.com
 * @desc OTA状态
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0016\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r\u00a8\u0006\u0011"}, d2 = {"Lcom/jieli/otasdk/data/model/ota/OTAState;", "", "state", "", "device", "Landroid/bluetooth/BluetoothDevice;", "<init>", "(ILandroid/bluetooth/BluetoothDevice;)V", "getState", "()I", "getDevice", "()Landroid/bluetooth/BluetoothDevice;", "setDevice", "(Landroid/bluetooth/BluetoothDevice;)V", "toString", "", "Companion", "PBOTA_V1.2_1_release"})
public class OTAState {
    private final int state = 0;
    @org.jetbrains.annotations.Nullable()
    private android.bluetooth.BluetoothDevice device;
    public static final int OTA_STATE_IDLE = 0;
    public static final int OTA_STATE_START = 1;
    public static final int OTA_STATE_WORKING = 2;
    public static final int OTA_STATE_RECONNECT = 3;
    @org.jetbrains.annotations.NotNull()
    public static final com.jieli.otasdk.data.model.ota.OTAState.Companion Companion = null;
    
    public OTAState(int state, @org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice device) {
        super();
    }
    
    public final int getState() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final android.bluetooth.BluetoothDevice getDevice() {
        return null;
    }
    
    public final void setDevice(@org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice p0) {
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2 = {"Lcom/jieli/otasdk/data/model/ota/OTAState$Companion;", "", "<init>", "()V", "OTA_STATE_IDLE", "", "OTA_STATE_START", "OTA_STATE_WORKING", "OTA_STATE_RECONNECT", "printOTAState", "", "state", "PBOTA_V1.2_1_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String printOTAState(int state) {
            return null;
        }
    }
}
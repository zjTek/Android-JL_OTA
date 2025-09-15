package com.jieli.broadcastbox.multidevice;

/**
 * @author zqjasonZhong
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 回连辅助类
 * @since 2022/12/9
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 *2\u00020\u0001:\u0002)*B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\rJ\u0010\u0010\u0019\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\nJ\b\u0010\u001b\u001a\u00020\u0012H\u0002J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001d\u001a\u00020\rH\u0002J\u0010\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\rH\u0002J\b\u0010\u001f\u001a\u00020\u0012H\u0002J\u001c\u0010$\u001a\u00020\u00142\b\u0010%\u001a\u0004\u0018\u00010!2\b\u0010&\u001a\u0004\u0018\u00010\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\u00148F\u00a2\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015R\u0016\u0010 \u001a\u0004\u0018\u00010!8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\"\u0010#R\u000e\u0010\'\u001a\u00020(X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006+"}, d2 = {"Lcom/jieli/broadcastbox/multidevice/ReConnectHelper;", "", "mContext", "Landroid/content/Context;", "mBtManager", "Lcom/jieli/otasdk/tool/ota/ble/BleManager;", "<init>", "(Landroid/content/Context;Lcom/jieli/otasdk/tool/ota/ble/BleManager;)V", "mParams", "", "Lcom/jieli/broadcastbox/multidevice/ReConnectHelper$ReconnectParam;", "mBleAdvCache", "", "", "Lcom/jieli/jl_bt_ota/model/BleScanMessage;", "mUIHandler", "Landroid/os/Handler;", "release", "", "isReconnecting", "", "()Z", "isMatchAddress", "srcAddress", "checkAddress", "putParam", "param", "stopBtScan", "getCacheParam", "address", "removeParam", "processReconnectTask", "systemConnectedDevice", "Landroid/bluetooth/BluetoothDevice;", "getSystemConnectedDevice", "()Landroid/bluetooth/BluetoothDevice;", "isReconnectDevice", "device", "message", "bleEventCallback", "Lcom/jieli/otasdk/tool/ota/ble/interfaces/BleEventCallback;", "ReconnectParam", "Companion", "PBOTA_V1.2_1_release"})
public final class ReConnectHelper {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context mContext = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.otasdk.tool.ota.ble.BleManager mBtManager = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.jieli.broadcastbox.multidevice.ReConnectHelper.ReconnectParam> mParams = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Map<java.lang.String, com.jieli.jl_bt_ota.model.BleScanMessage> mBleAdvCache = null;
    @org.jetbrains.annotations.NotNull()
    private final android.os.Handler mUIHandler = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.otasdk.tool.ota.ble.interfaces.BleEventCallback bleEventCallback = null;
    private static final java.lang.String TAG = null;
    private static final long RECONNECT_TIMEOUT = com.jieli.jl_bt_ota.tool.DeviceReConnectManager.RECONNECT_TIMEOUT;
    private static final long SCAN_TIMEOUT = 20000L;
    private static final long FAILED_DELAY = 3000L;
    private static final int MSG_RECONNECT_TIMEOUT = 1;
    private static final int MSG_PROCESS_TASK = 2;
    @org.jetbrains.annotations.NotNull()
    public static final com.jieli.broadcastbox.multidevice.ReConnectHelper.Companion Companion = null;
    
    public ReConnectHelper(@org.jetbrains.annotations.NotNull()
    android.content.Context mContext, @org.jetbrains.annotations.NotNull()
    com.jieli.otasdk.tool.ota.ble.BleManager mBtManager) {
        super();
    }
    
    public final void release() {
    }
    
    public final boolean isReconnecting() {
        return false;
    }
    
    public final boolean isMatchAddress(@org.jetbrains.annotations.NotNull()
    java.lang.String srcAddress, @org.jetbrains.annotations.NotNull()
    java.lang.String checkAddress) {
        return false;
    }
    
    public final boolean putParam(@org.jetbrains.annotations.Nullable()
    com.jieli.broadcastbox.multidevice.ReConnectHelper.ReconnectParam param) {
        return false;
    }
    
    private final void stopBtScan() {
    }
    
    private final com.jieli.broadcastbox.multidevice.ReConnectHelper.ReconnectParam getCacheParam(java.lang.String address) {
        return null;
    }
    
    private final void removeParam(java.lang.String address) {
    }
    
    private final void processReconnectTask() {
    }
    
    private final android.bluetooth.BluetoothDevice getSystemConnectedDevice() {
        return null;
    }
    
    private final boolean isReconnectDevice(android.bluetooth.BluetoothDevice device, com.jieli.jl_bt_ota.model.BleScanMessage message) {
        return false;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2 = {"Lcom/jieli/broadcastbox/multidevice/ReConnectHelper$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "RECONNECT_TIMEOUT", "", "SCAN_TIMEOUT", "FAILED_DELAY", "MSG_RECONNECT_TIMEOUT", "", "MSG_PROCESS_TASK", "PBOTA_V1.2_1_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000e\u00a8\u0006\u0014"}, d2 = {"Lcom/jieli/broadcastbox/multidevice/ReConnectHelper$ReconnectParam;", "", "deviceAddress", "", "isUseNewADV", "", "<init>", "(Ljava/lang/String;Z)V", "getDeviceAddress", "()Ljava/lang/String;", "()Z", "connectAddress", "getConnectAddress", "setConnectAddress", "(Ljava/lang/String;)V", "equals", "o", "hashCode", "", "toString", "PBOTA_V1.2_1_release"})
    public static final class ReconnectParam {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String deviceAddress = null;
        private final boolean isUseNewADV = false;
        @org.jetbrains.annotations.Nullable()
        private java.lang.String connectAddress;
        
        public ReconnectParam(@org.jetbrains.annotations.NotNull()
        java.lang.String deviceAddress, boolean isUseNewADV) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getDeviceAddress() {
            return null;
        }
        
        public final boolean isUseNewADV() {
            return false;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getConnectAddress() {
            return null;
        }
        
        public final void setConnectAddress(@org.jetbrains.annotations.Nullable()
        java.lang.String p0) {
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object o) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
}
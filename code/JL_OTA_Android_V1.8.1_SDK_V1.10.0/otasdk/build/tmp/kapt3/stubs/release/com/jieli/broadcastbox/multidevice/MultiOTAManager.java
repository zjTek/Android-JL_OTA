package com.jieli.broadcastbox.multidevice;

/**
 * 多设备OTA管理类
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001+B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0016\u001a\u00020\u0017J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\n\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0012\u0010 \u001a\u00020\u00192\b\u0010!\u001a\u0004\u0018\u00010\u001dH\u0016J\u0012\u0010\"\u001a\u00020\u00192\b\u0010!\u001a\u0004\u0018\u00010\u001dH\u0016J\u001c\u0010#\u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\u001d2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010&\u001a\u00020\u0019H\u0016J\u0010\u0010\'\u001a\u00020\u00192\b\u0010(\u001a\u0004\u0018\u00010\u0005J\u0014\u0010)\u001a\u0004\u0018\u00010\u00052\b\u0010*\u001a\u0004\u0018\u00010\u001dH\u0002R\"\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0015\u00a8\u0006,"}, d2 = {"Lcom/jieli/broadcastbox/multidevice/MultiOTAManager;", "Lcom/jieli/jl_bt_ota/impl/BluetoothOTAManager;", "context", "Landroid/content/Context;", "address", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "value", "otaAddress", "getOtaAddress", "()Ljava/lang/String;", "srcAddress", "getSrcAddress", "configHelper", "Lcom/jieli/otasdk/tool/config/ConfigHelper;", "bleManager", "Lcom/jieli/otasdk/tool/ota/ble/BleManager;", "kotlin.jvm.PlatformType", "bleEventCallback", "Lcom/jieli/otasdk/tool/ota/ble/interfaces/BleEventCallback;", "Lcom/jieli/otasdk/tool/ota/ble/interfaces/BleEventCallback;", "isInitOk", "", "startOTA", "", "callback", "Lcom/jieli/jl_bt_ota/interfaces/IUpgradeCallback;", "getConnectedDevice", "Landroid/bluetooth/BluetoothDevice;", "getConnectedBluetoothGatt", "Landroid/bluetooth/BluetoothGatt;", "connectBluetoothDevice", "bluetoothDevice", "disconnectBluetoothDevice", "sendDataToDevice", "bytes", "", "release", "setReconnectAddr", "addr", "printDeviceInfo", "device", "CustomOTACallback", "PBOTA_V1.2_1_release"})
public final class MultiOTAManager extends com.jieli.jl_bt_ota.impl.BluetoothOTAManager {
    
    /**
     * 目标设备升级地址
     * <p>
     *    Note: 如果升级设备在升级过程中会改变地址，该属性会改变。反之，则不会变化。
     * </p>
     */
    @org.jetbrains.annotations.Nullable()
    private java.lang.String otaAddress;
    
    /**
     * 原始设备变化地址
     * <p>
     *    Note: 该属性为输入设备地址，不会改变
     * </p>
     */
    @org.jetbrains.annotations.Nullable()
    private java.lang.String srcAddress;
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.otasdk.tool.config.ConfigHelper configHelper = null;
    private final com.jieli.otasdk.tool.ota.ble.BleManager bleManager = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.otasdk.tool.ota.ble.interfaces.BleEventCallback bleEventCallback = null;
    
    public MultiOTAManager(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.Nullable()
    java.lang.String address) {
        super(null);
    }
    
    /**
     * 目标设备升级地址
     * <p>
     *    Note: 如果升级设备在升级过程中会改变地址，该属性会改变。反之，则不会变化。
     * </p>
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getOtaAddress() {
        return null;
    }
    
    /**
     * 原始设备变化地址
     * <p>
     *    Note: 该属性为输入设备地址，不会改变
     * </p>
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getSrcAddress() {
        return null;
    }
    
    public final boolean isInitOk() {
        return false;
    }
    
    @java.lang.Override()
    public void startOTA(@org.jetbrains.annotations.Nullable()
    com.jieli.jl_bt_ota.interfaces.IUpgradeCallback callback) {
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
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0007H\u0016J\b\u0010\u0013\u001a\u00020\u0007H\u0016J\u0012\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2 = {"Lcom/jieli/broadcastbox/multidevice/MultiOTAManager$CustomOTACallback;", "Lcom/jieli/jl_bt_ota/interfaces/IUpgradeCallback;", "callback", "<init>", "(Lcom/jieli/broadcastbox/multidevice/MultiOTAManager;Lcom/jieli/jl_bt_ota/interfaces/IUpgradeCallback;)V", "mCallback", "onStartOTA", "", "onNeedReconnect", "addr", "", "isNewReconnectWay", "", "onProgress", "type", "", "progress", "", "onStopOTA", "onCancelOTA", "onError", "error", "Lcom/jieli/jl_bt_ota/model/base/BaseError;", "PBOTA_V1.2_1_release"})
    public final class CustomOTACallback implements com.jieli.jl_bt_ota.interfaces.IUpgradeCallback {
        @org.jetbrains.annotations.Nullable()
        private final com.jieli.jl_bt_ota.interfaces.IUpgradeCallback mCallback = null;
        
        public CustomOTACallback(@org.jetbrains.annotations.Nullable()
        com.jieli.jl_bt_ota.interfaces.IUpgradeCallback callback) {
            super();
        }
        
        @java.lang.Override()
        public void onStartOTA() {
        }
        
        @java.lang.Override()
        public void onNeedReconnect(@org.jetbrains.annotations.Nullable()
        java.lang.String addr, boolean isNewReconnectWay) {
        }
        
        @java.lang.Override()
        public void onProgress(int type, float progress) {
        }
        
        @java.lang.Override()
        public void onStopOTA() {
        }
        
        @java.lang.Override()
        public void onCancelOTA() {
        }
        
        @java.lang.Override()
        public void onError(@org.jetbrains.annotations.Nullable()
        com.jieli.jl_bt_ota.model.base.BaseError error) {
        }
    }
}
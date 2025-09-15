package com.jieli.otasdk.tool.bluetooth;

/**
 * @author zqjasonZhong
 * @since 2022/9/14
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 蓝牙操作辅助类
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\u0018\u0000 52\u00020\u0001:\u00015B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u0006\u0010\u001d\u001a\u00020\u0019J\u0006\u0010\u001e\u001a\u00020\u0019J\b\u0010\u001f\u001a\u0004\u0018\u00010\u001cJ\b\u0010 \u001a\u0004\u0018\u00010\u001cJ\b\u0010!\u001a\u0004\u0018\u00010\"J\u0006\u0010#\u001a\u00020$J\u000e\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\'J\u0006\u0010(\u001a\u00020\u0013J\u0010\u0010)\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u0010\u0010*\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u0010\u0010+\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u0018\u0010,\u001a\u00020\u00132\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010/\u001a\u00020\u0019J\u001a\u00100\u001a\u00020\u00192\b\u00101\u001a\u0004\u0018\u00010\u001c2\b\u00102\u001a\u0004\u0018\u000103J\u0014\u00104\u001a\u0004\u0018\u00010.2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u000eR\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0011\u00a8\u00066"}, d2 = {"Lcom/jieli/otasdk/tool/bluetooth/BluetoothHelper;", "", "<init>", "()V", "configHelper", "Lcom/jieli/otasdk/tool/config/ConfigHelper;", "bleManager", "Lcom/jieli/otasdk/tool/ota/ble/BleManager;", "sppManager", "Lcom/jieli/otasdk/tool/ota/spp/SppManager;", "btEventCbHelper", "Lcom/jieli/otasdk/tool/bluetooth/BTEventCbHelper;", "bleEventCallback", "Lcom/jieli/otasdk/tool/ota/ble/interfaces/BleEventCallback;", "Lcom/jieli/otasdk/tool/ota/ble/interfaces/BleEventCallback;", "sppEventCallback", "Lcom/jieli/otasdk/tool/ota/spp/interfaces/SppEventCallback;", "Lcom/jieli/otasdk/tool/ota/spp/interfaces/SppEventCallback;", "destroy", "", "registerCallback", "callback", "Lcom/jieli/otasdk/tool/bluetooth/OnBTEventCallback;", "unregisterCallback", "isConnected", "", "isDeviceConnected", "device", "Landroid/bluetooth/BluetoothDevice;", "isScanning", "isConnecting", "getConnectedDevice", "getConnectingDevice", "getConnectedGatt", "Landroid/bluetooth/BluetoothGatt;", "getBleMtu", "", "startScan", "timeout", "", "stopScan", "connectDevice", "disconnectDevice", "connectBleDevice", "reconnectDevice", "address", "", "isUseNewAdv", "writeDataToDevice", "bluetoothDevice", "byteArray", "", "printDeviceInfo", "Companion", "PBOTA_V1.2_1_release"})
public final class BluetoothHelper {
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.otasdk.tool.config.ConfigHelper configHelper = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.otasdk.tool.ota.ble.BleManager bleManager = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.otasdk.tool.ota.spp.SppManager sppManager = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.otasdk.tool.bluetooth.BTEventCbHelper btEventCbHelper = null;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String TAG = "BluetoothHelper";
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile com.jieli.otasdk.tool.bluetooth.BluetoothHelper instance;
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.otasdk.tool.ota.ble.interfaces.BleEventCallback bleEventCallback = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.otasdk.tool.ota.spp.interfaces.SppEventCallback sppEventCallback = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jieli.otasdk.tool.bluetooth.BluetoothHelper.Companion Companion = null;
    
    public BluetoothHelper() {
        super();
    }
    
    public final void destroy() {
    }
    
    public final void registerCallback(@org.jetbrains.annotations.NotNull()
    com.jieli.otasdk.tool.bluetooth.OnBTEventCallback callback) {
    }
    
    public final void unregisterCallback(@org.jetbrains.annotations.NotNull()
    com.jieli.otasdk.tool.bluetooth.OnBTEventCallback callback) {
    }
    
    public final boolean isConnected() {
        return false;
    }
    
    public final boolean isDeviceConnected(@org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice device) {
        return false;
    }
    
    public final boolean isScanning() {
        return false;
    }
    
    public final boolean isConnecting() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final android.bluetooth.BluetoothDevice getConnectedDevice() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final android.bluetooth.BluetoothDevice getConnectingDevice() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final android.bluetooth.BluetoothGatt getConnectedGatt() {
        return null;
    }
    
    public final int getBleMtu() {
        return 0;
    }
    
    public final boolean startScan(long timeout) {
        return false;
    }
    
    public final void stopScan() {
    }
    
    public final boolean connectDevice(@org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice device) {
        return false;
    }
    
    public final void disconnectDevice(@org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice device) {
    }
    
    public final boolean connectBleDevice(@org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice device) {
        return false;
    }
    
    public final void reconnectDevice(@org.jetbrains.annotations.Nullable()
    java.lang.String address, boolean isUseNewAdv) {
    }
    
    public final boolean writeDataToDevice(@org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice bluetoothDevice, @org.jetbrains.annotations.Nullable()
    byte[] byteArray) {
        return false;
    }
    
    private final java.lang.String printDeviceInfo(android.bluetooth.BluetoothDevice device) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2 = {"Lcom/jieli/otasdk/tool/bluetooth/BluetoothHelper$Companion;", "", "<init>", "()V", "TAG", "", "instance", "Lcom/jieli/otasdk/tool/bluetooth/BluetoothHelper;", "getInstance", "PBOTA_V1.2_1_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jieli.otasdk.tool.bluetooth.BluetoothHelper getInstance() {
            return null;
        }
    }
}
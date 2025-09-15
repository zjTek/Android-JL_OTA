package com.jieli.otasdk_autotest.tool.auto.task;

/**
 * @author zqjasonZhong
 * @since 2022/9/14
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 回连设备任务
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 ,2\u00020\u0001:\u0001,B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\b\u0010\u0010\u001a\u00020\u0007H\u0016J\b\u0010\u0011\u001a\u00020\rH\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000bH\u0016J\b\u0010\u0015\u001a\u00020\rH\u0016J\b\u0010\u0016\u001a\u00020\u0013H\u0002J\b\u0010\u0017\u001a\u00020\u0013H\u0002J\u0012\u0010\u0018\u001a\u00020\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\u0007H\u0002J\u001a\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0007H\u0002J\u001c\u0010\u001e\u001a\u00020\r2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\u0014\u0010#\u001a\u0004\u0018\u00010\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010$\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\"0%X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u00020\'X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010(R\u0010\u0010)\u001a\u00020*X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010+\u00a8\u0006-"}, d2 = {"Lcom/jieli/otasdk_autotest/tool/auto/task/ReConnectTask;", "Lcom/jieli/otasdk_autotest/tool/auto/TestTask;", "bluetoothHelper", "Lcom/jieli/otasdk/tool/bluetooth/BluetoothHelper;", "otaManager", "Lcom/jieli/otasdk/tool/ota/OTAManager;", "reconnectAddress", "", "<init>", "(Lcom/jieli/otasdk/tool/bluetooth/BluetoothHelper;Lcom/jieli/otasdk/tool/ota/OTAManager;Ljava/lang/String;)V", "taskListener", "Lcom/jieli/otasdk_autotest/tool/auto/OnTaskListener;", "isConnecting", "", "uiHandler", "Landroid/os/Handler;", "getName", "isRun", "startTest", "", "listener", "stopTest", "reconnectDevice", "cbTaskStart", "cbTaskLog", "logcat", "cbTaskFinish", "code", "", "message", "isReConnectDevice", "device", "Landroid/bluetooth/BluetoothDevice;", "bleScanInfo", "Lcom/jieli/otasdk/tool/ota/ble/model/BleScanInfo;", "printBtDeviceMsg", "scanInfoMap", "", "btEventCallback", "Lcom/jieli/otasdk/tool/bluetooth/OnBTEventCallback;", "Lcom/jieli/otasdk/tool/bluetooth/OnBTEventCallback;", "otaBtEventCallback", "Lcom/jieli/jl_bt_ota/interfaces/BtEventCallback;", "Lcom/jieli/jl_bt_ota/interfaces/BtEventCallback;", "Companion", "PBOTA_V1.2_1_release"})
public final class ReConnectTask extends com.jieli.otasdk_autotest.tool.auto.TestTask {
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.otasdk.tool.bluetooth.BluetoothHelper bluetoothHelper = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.otasdk.tool.ota.OTAManager otaManager = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String reconnectAddress = null;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private volatile com.jieli.otasdk_autotest.tool.auto.OnTaskListener taskListener;
    private boolean isConnecting = false;
    private static final long RECONNECT_TIMEOUT = 120000L;
    private static final long DELAY_TIME = 3000L;
    private static final int MSG_RECONNECT_DEVICE = 4660;
    private static final int MSG_RECONNECT_DEVICE_TIMEOUT = 4661;
    @org.jetbrains.annotations.NotNull()
    private final android.os.Handler uiHandler = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Map<android.bluetooth.BluetoothDevice, com.jieli.otasdk.tool.ota.ble.model.BleScanInfo> scanInfoMap = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.otasdk.tool.bluetooth.OnBTEventCallback btEventCallback = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.jl_bt_ota.interfaces.BtEventCallback otaBtEventCallback = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jieli.otasdk_autotest.tool.auto.task.ReConnectTask.Companion Companion = null;
    
    public ReConnectTask(@org.jetbrains.annotations.NotNull()
    com.jieli.otasdk.tool.bluetooth.BluetoothHelper bluetoothHelper, @org.jetbrains.annotations.NotNull()
    com.jieli.otasdk.tool.ota.OTAManager otaManager, @org.jetbrains.annotations.NotNull()
    java.lang.String reconnectAddress) {
        super(0);
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String getName() {
        return null;
    }
    
    @java.lang.Override()
    public boolean isRun() {
        return false;
    }
    
    @java.lang.Override()
    public void startTest(@org.jetbrains.annotations.NotNull()
    com.jieli.otasdk_autotest.tool.auto.OnTaskListener listener) {
    }
    
    @java.lang.Override()
    public boolean stopTest() {
        return false;
    }
    
    private final void reconnectDevice() {
    }
    
    private final void cbTaskStart() {
    }
    
    private final void cbTaskLog(java.lang.String logcat) {
    }
    
    private final void cbTaskFinish(int code, java.lang.String message) {
    }
    
    private final boolean isReConnectDevice(android.bluetooth.BluetoothDevice device, com.jieli.otasdk.tool.ota.ble.model.BleScanInfo bleScanInfo) {
        return false;
    }
    
    private final java.lang.String printBtDeviceMsg(android.bluetooth.BluetoothDevice device) {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"Lcom/jieli/otasdk_autotest/tool/auto/task/ReConnectTask$Companion;", "", "<init>", "()V", "RECONNECT_TIMEOUT", "", "DELAY_TIME", "MSG_RECONNECT_DEVICE", "", "MSG_RECONNECT_DEVICE_TIMEOUT", "PBOTA_V1.2_1_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}
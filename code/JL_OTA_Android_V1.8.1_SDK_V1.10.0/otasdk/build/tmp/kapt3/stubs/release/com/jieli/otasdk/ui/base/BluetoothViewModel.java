package com.jieli.otasdk.ui.base;

/**
 * @author zqjasonZhong
 * @since 2022/9/8
 * @email zhongzhuocheng@zh-jieli.com
 * @desc  蓝牙逻辑处理
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cJ\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010 \u001a\u00020!2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\b\u0010\"\u001a\u00020#H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0017\u00a8\u0006$"}, d2 = {"Lcom/jieli/otasdk/ui/base/BluetoothViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "tag", "", "getTag", "()Ljava/lang/String;", "configHelper", "Lcom/jieli/otasdk/tool/config/ConfigHelper;", "getConfigHelper", "()Lcom/jieli/otasdk/tool/config/ConfigHelper;", "bluetoothHelper", "Lcom/jieli/otasdk/tool/bluetooth/BluetoothHelper;", "getBluetoothHelper", "()Lcom/jieli/otasdk/tool/bluetooth/BluetoothHelper;", "deviceConnectionMLD", "Landroidx/lifecycle/MutableLiveData;", "Lcom/jieli/otasdk/data/model/device/DeviceConnection;", "getDeviceConnectionMLD", "()Landroidx/lifecycle/MutableLiveData;", "btEventCallback", "Lcom/jieli/otasdk/tool/bluetooth/OnBTEventCallback;", "Lcom/jieli/otasdk/tool/bluetooth/OnBTEventCallback;", "isConnected", "", "isDeviceConnected", "device", "Landroid/bluetooth/BluetoothDevice;", "getConnectedDevice", "getContext", "Landroid/content/Context;", "getDeviceConnection", "", "destroy", "", "PBOTA_V1.2_1_release"})
public class BluetoothViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String tag = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.otasdk.tool.config.ConfigHelper configHelper = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.otasdk.tool.bluetooth.BluetoothHelper bluetoothHelper = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.jieli.otasdk.data.model.device.DeviceConnection> deviceConnectionMLD = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.otasdk.tool.bluetooth.OnBTEventCallback btEventCallback = null;
    
    public BluetoothViewModel() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    protected final java.lang.String getTag() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    protected final com.jieli.otasdk.tool.config.ConfigHelper getConfigHelper() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    protected final com.jieli.otasdk.tool.bluetooth.BluetoothHelper getBluetoothHelper() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.MutableLiveData<com.jieli.otasdk.data.model.device.DeviceConnection> getDeviceConnectionMLD() {
        return null;
    }
    
    public final boolean isConnected() {
        return false;
    }
    
    public final boolean isDeviceConnected(@org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice device) {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final android.bluetooth.BluetoothDevice getConnectedDevice() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final android.content.Context getContext() {
        return null;
    }
    
    public final int getDeviceConnection(@org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice device) {
        return 0;
    }
    
    public void destroy() {
    }
}
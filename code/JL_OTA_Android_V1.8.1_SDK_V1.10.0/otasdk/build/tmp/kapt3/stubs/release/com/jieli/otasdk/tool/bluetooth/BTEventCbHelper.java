package com.jieli.otasdk.tool.bluetooth;

/**
 * @author zqjasonZhong
 * @since 2022/9/14
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 蓝牙事件回调辅助类
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002&\'B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001J\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001J\u0006\u0010\f\u001a\u00020\tJ\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001c\u0010\u0014\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\"\u0010\u0019\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0013H\u0016J.\u0010\u001c\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001a\u001a\u00020\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\"\u0010!\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0013H\u0016J\u0018\u0010#\u001a\u00020\t2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010%H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006("}, d2 = {"Lcom/jieli/otasdk/tool/bluetooth/BTEventCbHelper;", "Lcom/jieli/otasdk/tool/bluetooth/OnBTEventCallback;", "<init>", "()V", "callbacks", "", "uiHandler", "Landroid/os/Handler;", "registerCallback", "", "callback", "unregisterCallback", "release", "onAdapterChange", "bEnabled", "", "onDiscoveryChange", "bStart", "scanType", "", "onDiscovery", "device", "Landroid/bluetooth/BluetoothDevice;", "bleScanMessage", "Lcom/jieli/otasdk/tool/ota/ble/model/BleScanInfo;", "onDeviceConnection", "way", "status", "onReceiveData", "uuid", "Ljava/util/UUID;", "data", "", "onBleMtuChange", "mtu", "callbackEvent", "impl", "Lcom/jieli/otasdk/tool/bluetooth/BTEventCbHelper$CallbackImpl;", "CallbackImpl", "CallbackRunnable", "PBOTA_V1.2_1_release"})
public final class BTEventCbHelper extends com.jieli.otasdk.tool.bluetooth.OnBTEventCallback {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.jieli.otasdk.tool.bluetooth.OnBTEventCallback> callbacks = null;
    @org.jetbrains.annotations.NotNull()
    private final android.os.Handler uiHandler = null;
    
    public BTEventCbHelper() {
        super();
    }
    
    public final void registerCallback(@org.jetbrains.annotations.NotNull()
    com.jieli.otasdk.tool.bluetooth.OnBTEventCallback callback) {
    }
    
    public final void unregisterCallback(@org.jetbrains.annotations.NotNull()
    com.jieli.otasdk.tool.bluetooth.OnBTEventCallback callback) {
    }
    
    public final void release() {
    }
    
    @java.lang.Override()
    public void onAdapterChange(boolean bEnabled) {
    }
    
    @java.lang.Override()
    public void onDiscoveryChange(boolean bStart, int scanType) {
    }
    
    @java.lang.Override()
    public void onDiscovery(@org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice device, @org.jetbrains.annotations.Nullable()
    com.jieli.otasdk.tool.ota.ble.model.BleScanInfo bleScanMessage) {
    }
    
    @java.lang.Override()
    public void onDeviceConnection(@org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice device, int way, int status) {
    }
    
    @java.lang.Override()
    public void onReceiveData(@org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice device, int way, @org.jetbrains.annotations.Nullable()
    java.util.UUID uuid, @org.jetbrains.annotations.Nullable()
    byte[] data) {
    }
    
    @java.lang.Override()
    public void onBleMtuChange(@org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice device, int mtu, int status) {
    }
    
    private final void callbackEvent(com.jieli.otasdk.tool.bluetooth.BTEventCbHelper.CallbackImpl<com.jieli.otasdk.tool.bluetooth.OnBTEventCallback> impl) {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H&\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007\u00c0\u0006\u0003"}, d2 = {"Lcom/jieli/otasdk/tool/bluetooth/BTEventCbHelper$CallbackImpl;", "T", "", "onCallback", "", "callback", "(Ljava/lang/Object;)V", "PBOTA_V1.2_1_release"})
    public static abstract interface CallbackImpl<T extends java.lang.Object> {
        
        public abstract void onCallback(T callback);
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B%\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\u00a2\u0006\u0004\b\u0007\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lcom/jieli/otasdk/tool/bluetooth/BTEventCbHelper$CallbackRunnable;", "T", "Ljava/lang/Runnable;", "callbacks", "", "impl", "Lcom/jieli/otasdk/tool/bluetooth/BTEventCbHelper$CallbackImpl;", "<init>", "(Ljava/util/List;Lcom/jieli/otasdk/tool/bluetooth/BTEventCbHelper$CallbackImpl;)V", "run", "", "PBOTA_V1.2_1_release"})
    public static final class CallbackRunnable<T extends java.lang.Object> implements java.lang.Runnable {
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<T> callbacks = null;
        @org.jetbrains.annotations.Nullable()
        private final com.jieli.otasdk.tool.bluetooth.BTEventCbHelper.CallbackImpl<T> impl = null;
        
        public CallbackRunnable(@org.jetbrains.annotations.NotNull()
        java.util.List<T> callbacks, @org.jetbrains.annotations.Nullable()
        com.jieli.otasdk.tool.bluetooth.BTEventCbHelper.CallbackImpl<T> impl) {
            super();
        }
        
        @java.lang.Override()
        public void run() {
        }
    }
}
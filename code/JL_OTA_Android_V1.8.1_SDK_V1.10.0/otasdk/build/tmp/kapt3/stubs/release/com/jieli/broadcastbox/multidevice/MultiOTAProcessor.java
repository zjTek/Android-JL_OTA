package com.jieli.broadcastbox.multidevice;

/**
 * @author zqjasonZhong
 * @since 2022/12/8
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 多设备OTA处理器
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\u0018\u0000 72\u00020\u0001:\u00044567B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u00020\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\b\u0010\u001c\u001a\u00020\u001dH\u0002J\n\u0010\u001e\u001a\u0004\u0018\u00010\tH\u0002J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\f2\u0006\u0010 \u001a\u00020\u0005H\u0002J\u0012\u0010!\u001a\u0004\u0018\u00010\t2\u0006\u0010 \u001a\u00020\u0005H\u0002J\b\u0010\"\u001a\u00020\u0017H\u0002J\b\u0010#\u001a\u00020\u0017H\u0002J\u0018\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u0017H\u0002J \u0010\'\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020*H\u0002J \u0010+\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00172\u0006\u0010-\u001a\u00020\u0005H\u0002J\"\u0010.\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00052\b\u0010/\u001a\u0004\u0018\u00010\u00052\u0006\u00100\u001a\u00020\u001dH\u0002J\u001e\u00101\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u00172\f\u00102\u001a\b\u0012\u0004\u0012\u00020\f03H\u0002R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0018\u00010\u000eR\u00020\u0000X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00068"}, d2 = {"Lcom/jieli/broadcastbox/multidevice/MultiOTAProcessor;", "", "<init>", "()V", "tag", "", "kotlin.jvm.PlatformType", "otaManagerMap", "Ljava/util/HashMap;", "Lcom/jieli/broadcastbox/multidevice/bean/MultiOtaValue;", "taskList", "", "Lcom/jieli/broadcastbox/multidevice/bean/MultiOtaParam;", "multiOTAResult", "Lcom/jieli/broadcastbox/multidevice/MultiOTAProcessor$MultiOTAResult;", "callback", "Lcom/jieli/broadcastbox/multidevice/callback/OnMultiOTACallback;", "uiHandler", "Landroid/os/Handler;", "destroy", "", "setCallback", "startMultiOTA", "", "context", "Landroid/content/Context;", "config", "Lcom/jieli/broadcastbox/multidevice/bean/MultiOtaConfig;", "isUpgrading", "", "getQueueMultiOtaValue", "getOTAParam", "address", "getOTAManager", "executeQueueOTA", "executeMultiOTA", "callbackStartOTA", "total", "otaWay", "callbackOTAProgress", "type", "progress", "", "callbackOTAStop", "code", "message", "callbackNeedReconnect", "reconnectAddr", "isNewReconnectWay", "callbackMultiOTAFinish", "success", "", "MultiOTAResult", "CustomBtEventCallback", "CustomOTACallback", "Companion", "PBOTA_V1.2_1_release"})
public final class MultiOTAProcessor {
    private final java.lang.String tag = null;
    
    /**
     * OTAManager集合
     */
    @org.jetbrains.annotations.NotNull()
    private final java.util.HashMap<java.lang.String, com.jieli.broadcastbox.multidevice.bean.MultiOtaValue> otaManagerMap = null;
    
    /**
     * 任务列表
     */
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.jieli.broadcastbox.multidevice.bean.MultiOtaParam> taskList = null;
    @org.jetbrains.annotations.Nullable()
    private com.jieli.broadcastbox.multidevice.MultiOTAProcessor.MultiOTAResult multiOTAResult;
    @org.jetbrains.annotations.Nullable()
    private com.jieli.broadcastbox.multidevice.callback.OnMultiOTACallback callback;
    @org.jetbrains.annotations.NotNull()
    private final android.os.Handler uiHandler = null;
    public static final int ERR_CANCEL_OTA = -18;
    
    /**
     * 并发式OTA
     */
    public static final int MULTI_OTA_WAY_CONCURRENCY = 0;
    
    /**
     * 队列式OTA
     */
    public static final int MULTI_OTA_WAY_QUEUE = 1;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile com.jieli.broadcastbox.multidevice.MultiOTAProcessor instance;
    @org.jetbrains.annotations.NotNull()
    public static final com.jieli.broadcastbox.multidevice.MultiOTAProcessor.Companion Companion = null;
    
    public MultiOTAProcessor() {
        super();
    }
    
    public final void destroy() {
    }
    
    public final void setCallback(@org.jetbrains.annotations.Nullable()
    com.jieli.broadcastbox.multidevice.callback.OnMultiOTACallback callback) {
    }
    
    public final int startMultiOTA(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.jieli.broadcastbox.multidevice.bean.MultiOtaConfig config) {
        return 0;
    }
    
    private final boolean isUpgrading() {
        return false;
    }
    
    private final com.jieli.broadcastbox.multidevice.bean.MultiOtaValue getQueueMultiOtaValue() {
        return null;
    }
    
    private final com.jieli.broadcastbox.multidevice.bean.MultiOtaParam getOTAParam(java.lang.String address) {
        return null;
    }
    
    private final com.jieli.broadcastbox.multidevice.bean.MultiOtaValue getOTAManager(java.lang.String address) {
        return null;
    }
    
    private final int executeQueueOTA() {
        return 0;
    }
    
    private final int executeMultiOTA() {
        return 0;
    }
    
    private final void callbackStartOTA(int total, int otaWay) {
    }
    
    private final void callbackOTAProgress(java.lang.String address, int type, float progress) {
    }
    
    private final void callbackOTAStop(java.lang.String address, int code, java.lang.String message) {
    }
    
    private final void callbackNeedReconnect(java.lang.String address, java.lang.String reconnectAddr, boolean isNewReconnectWay) {
    }
    
    private final void callbackMultiOTAFinish(int total, java.util.List<com.jieli.broadcastbox.multidevice.bean.MultiOtaParam> success) {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lcom/jieli/broadcastbox/multidevice/MultiOTAProcessor$Companion;", "", "<init>", "()V", "ERR_CANCEL_OTA", "", "MULTI_OTA_WAY_CONCURRENCY", "MULTI_OTA_WAY_QUEUE", "instance", "Lcom/jieli/broadcastbox/multidevice/MultiOTAProcessor;", "getInstance", "PBOTA_V1.2_1_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jieli.broadcastbox.multidevice.MultiOTAProcessor getInstance() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2 = {"Lcom/jieli/broadcastbox/multidevice/MultiOTAProcessor$CustomBtEventCallback;", "Lcom/jieli/jl_bt_ota/interfaces/BtEventCallback;", "address", "", "<init>", "(Lcom/jieli/broadcastbox/multidevice/MultiOTAProcessor;Ljava/lang/String;)V", "onConnection", "", "device", "Landroid/bluetooth/BluetoothDevice;", "status", "", "PBOTA_V1.2_1_release"})
    final class CustomBtEventCallback extends com.jieli.jl_bt_ota.interfaces.BtEventCallback {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String address = null;
        
        public CustomBtEventCallback(@org.jetbrains.annotations.NotNull()
        java.lang.String address) {
            super();
        }
        
        @java.lang.Override()
        public void onConnection(@org.jetbrains.annotations.Nullable()
        android.bluetooth.BluetoothDevice device, int status) {
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0007H\u0016J\b\u0010\u0012\u001a\u00020\u0007H\u0016J\u0012\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lcom/jieli/broadcastbox/multidevice/MultiOTAProcessor$CustomOTACallback;", "Lcom/jieli/jl_bt_ota/interfaces/IUpgradeCallback;", "address", "", "<init>", "(Lcom/jieli/broadcastbox/multidevice/MultiOTAProcessor;Ljava/lang/String;)V", "onStartOTA", "", "onNeedReconnect", "addr", "isNewReconnectWay", "", "onProgress", "type", "", "progress", "", "onStopOTA", "onCancelOTA", "onError", "error", "Lcom/jieli/jl_bt_ota/model/base/BaseError;", "PBOTA_V1.2_1_release"})
    final class CustomOTACallback implements com.jieli.jl_bt_ota.interfaces.IUpgradeCallback {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String address = null;
        
        public CustomOTACallback(@org.jetbrains.annotations.NotNull()
        java.lang.String address) {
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
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\f\u001a\u00020\u0003R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\r"}, d2 = {"Lcom/jieli/broadcastbox/multidevice/MultiOTAProcessor$MultiOTAResult;", "", "config", "Lcom/jieli/broadcastbox/multidevice/bean/MultiOtaConfig;", "<init>", "(Lcom/jieli/broadcastbox/multidevice/MultiOTAProcessor;Lcom/jieli/broadcastbox/multidevice/bean/MultiOtaConfig;)V", "otaConfig", "success", "", "Lcom/jieli/broadcastbox/multidevice/bean/MultiOtaParam;", "getSuccess", "()Ljava/util/List;", "getOtaConfig", "PBOTA_V1.2_1_release"})
    final class MultiOTAResult {
        @org.jetbrains.annotations.NotNull()
        private final com.jieli.broadcastbox.multidevice.bean.MultiOtaConfig otaConfig = null;
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<com.jieli.broadcastbox.multidevice.bean.MultiOtaParam> success = null;
        
        public MultiOTAResult(@org.jetbrains.annotations.NotNull()
        com.jieli.broadcastbox.multidevice.bean.MultiOtaConfig config) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.jieli.broadcastbox.multidevice.bean.MultiOtaParam> getSuccess() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jieli.broadcastbox.multidevice.bean.MultiOtaConfig getOtaConfig() {
            return null;
        }
    }
}
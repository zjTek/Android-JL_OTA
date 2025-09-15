package com.jieli.otasdk.ui.ota;

/**
 * @author zqjasonZhong
 * @since 2022/9/9
 * @email zhongzhuocheng@zh-jieli.com
 * @desc OTA逻辑实现
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 +2\u00020\u0001:\u0002+,B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001a\u001a\u00020\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u001bH\u0016J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\u001eJ\u0006\u0010 \u001a\u00020\u001eJ\b\u0010!\u001a\u0004\u0018\u00010\"J\u0006\u0010#\u001a\u00020\u001bJ\u000e\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020&J\b\u0010\'\u001a\u00020\u001bH\u0002J\u0018\u0010(\u001a\u00020\u001b2\b\u0010)\u001a\u0004\u0018\u00010&2\u0006\u0010*\u001a\u00020\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000bR\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0019\u00a8\u0006-"}, d2 = {"Lcom/jieli/otasdk/ui/ota/OTAViewModel;", "Lcom/jieli/otasdk/ui/base/BluetoothViewModel;", "<init>", "()V", "otaManager", "Lcom/jieli/otasdk/tool/ota/OTAManager;", "fileListMLD", "Landroidx/lifecycle/MutableLiveData;", "", "Ljava/io/File;", "getFileListMLD", "()Landroidx/lifecycle/MutableLiveData;", "otaConnectionMLD", "Lcom/jieli/otasdk/data/model/device/DeviceConnection;", "getOtaConnectionMLD", "mandatoryUpgradeMLD", "Landroid/bluetooth/BluetoothDevice;", "getMandatoryUpgradeMLD", "otaStateMLD", "Lcom/jieli/otasdk/data/model/ota/OTAState;", "getOtaStateMLD", "mUIHandler", "Landroid/os/Handler;", "bluetoothCallback", "Lcom/jieli/jl_bt_ota/interfaces/BtEventCallback;", "Lcom/jieli/jl_bt_ota/interfaces/BtEventCallback;", "onCleared", "", "destroy", "isUseReconnectWay", "", "isAutoTestOTA", "isOTA", "getDeviceInfo", "Lcom/jieli/jl_bt_ota/model/response/TargetInfoResponse;", "readFileList", "startOTA", "filePath", "", "cancelOTA", "reconnectDev", "devAddr", "isUseNewAdv", "Companion", "CustomUpdateCallback", "PBOTA_V1.2_1_release"})
public final class OTAViewModel extends com.jieli.otasdk.ui.base.BluetoothViewModel {
    private static final int MSG_UPDATE_OTA_FILE_LIST = 291;
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.otasdk.tool.ota.OTAManager otaManager = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.util.List<java.io.File>> fileListMLD = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.jieli.otasdk.data.model.device.DeviceConnection> otaConnectionMLD = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<android.bluetooth.BluetoothDevice> mandatoryUpgradeMLD = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.jieli.otasdk.data.model.ota.OTAState> otaStateMLD = null;
    @org.jetbrains.annotations.NotNull()
    private final android.os.Handler mUIHandler = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.jl_bt_ota.interfaces.BtEventCallback bluetoothCallback = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jieli.otasdk.ui.ota.OTAViewModel.Companion Companion = null;
    
    public OTAViewModel() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.MutableLiveData<java.util.List<java.io.File>> getFileListMLD() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.MutableLiveData<com.jieli.otasdk.data.model.device.DeviceConnection> getOtaConnectionMLD() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.MutableLiveData<android.bluetooth.BluetoothDevice> getMandatoryUpgradeMLD() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.MutableLiveData<com.jieli.otasdk.data.model.ota.OTAState> getOtaStateMLD() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCleared() {
    }
    
    @java.lang.Override()
    public void destroy() {
    }
    
    public final boolean isUseReconnectWay() {
        return false;
    }
    
    public final boolean isAutoTestOTA() {
        return false;
    }
    
    public final boolean isOTA() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.jieli.jl_bt_ota.model.response.TargetInfoResponse getDeviceInfo() {
        return null;
    }
    
    public final void readFileList() {
    }
    
    public final void startOTA(@org.jetbrains.annotations.NotNull()
    java.lang.String filePath) {
    }
    
    private final void cancelOTA() {
    }
    
    public final void reconnectDev(@org.jetbrains.annotations.Nullable()
    java.lang.String devAddr, boolean isUseNewAdv) {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/jieli/otasdk/ui/ota/OTAViewModel$Companion;", "", "<init>", "()V", "MSG_UPDATE_OTA_FILE_LIST", "", "PBOTA_V1.2_1_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0011H\u0016J\b\u0010\u001d\u001a\u00020\u0011H\u0016J\u0012\u0010\u001e\u001a\u00020\u00112\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006!"}, d2 = {"Lcom/jieli/otasdk/ui/ota/OTAViewModel$CustomUpdateCallback;", "Lcom/jieli/jl_bt_ota/interfaces/IUpgradeCallback;", "context", "Landroid/content/Context;", "device", "Landroid/bluetooth/BluetoothDevice;", "viewModel", "Lcom/jieli/otasdk/ui/ota/OTAViewModel;", "<init>", "(Landroid/content/Context;Landroid/bluetooth/BluetoothDevice;Lcom/jieli/otasdk/ui/ota/OTAViewModel;)V", "getContext", "()Landroid/content/Context;", "getDevice", "()Landroid/bluetooth/BluetoothDevice;", "getViewModel", "()Lcom/jieli/otasdk/ui/ota/OTAViewModel;", "onStartOTA", "", "onNeedReconnect", "addr", "", "isNewReconnectWay", "", "onProgress", "type", "", "progress", "", "onStopOTA", "onCancelOTA", "onError", "error", "Lcom/jieli/jl_bt_ota/model/base/BaseError;", "PBOTA_V1.2_1_release"})
    static final class CustomUpdateCallback implements com.jieli.jl_bt_ota.interfaces.IUpgradeCallback {
        @org.jetbrains.annotations.NotNull()
        private final android.content.Context context = null;
        @org.jetbrains.annotations.Nullable()
        private final android.bluetooth.BluetoothDevice device = null;
        @org.jetbrains.annotations.NotNull()
        private final com.jieli.otasdk.ui.ota.OTAViewModel viewModel = null;
        
        public CustomUpdateCallback(@org.jetbrains.annotations.NotNull()
        android.content.Context context, @org.jetbrains.annotations.Nullable()
        android.bluetooth.BluetoothDevice device, @org.jetbrains.annotations.NotNull()
        com.jieli.otasdk.ui.ota.OTAViewModel viewModel) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final android.content.Context getContext() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final android.bluetooth.BluetoothDevice getDevice() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jieli.otasdk.ui.ota.OTAViewModel getViewModel() {
            return null;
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
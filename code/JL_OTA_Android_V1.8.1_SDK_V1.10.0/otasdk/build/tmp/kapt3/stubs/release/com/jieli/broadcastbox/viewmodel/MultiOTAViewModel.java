package com.jieli.broadcastbox.viewmodel;

/**
 * @author zqjasonZhong
 * @since 2022/12/12
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 多设备升级逻辑实现
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0010\u001a\u00020\u0011J\u001c\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2 = {"Lcom/jieli/broadcastbox/viewmodel/MultiOTAViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "tag", "", "kotlin.jvm.PlatformType", "processor", "Lcom/jieli/broadcastbox/multidevice/MultiOTAProcessor;", "multiOtaStateMLD", "Landroidx/lifecycle/MutableLiveData;", "Lcom/jieli/broadcastbox/model/ota/MultiOTAState;", "getMultiOtaStateMLD", "()Landroidx/lifecycle/MutableLiveData;", "setMultiOtaStateMLD", "(Landroidx/lifecycle/MutableLiveData;)V", "release", "", "startMultiOTA", "context", "Landroid/content/Context;", "infos", "", "Lcom/jieli/broadcastbox/model/BroadcastBoxInfo;", "otaCallback", "Lcom/jieli/broadcastbox/multidevice/callback/OnMultiOTACallback;", "PBOTA_V1.2_1_release"})
public final class MultiOTAViewModel extends androidx.lifecycle.ViewModel {
    private final java.lang.String tag = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.broadcastbox.multidevice.MultiOTAProcessor processor = null;
    public androidx.lifecycle.MutableLiveData<com.jieli.broadcastbox.model.ota.MultiOTAState> multiOtaStateMLD;
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.broadcastbox.multidevice.callback.OnMultiOTACallback otaCallback = null;
    
    public MultiOTAViewModel() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.MutableLiveData<com.jieli.broadcastbox.model.ota.MultiOTAState> getMultiOtaStateMLD() {
        return null;
    }
    
    public final void setMultiOtaStateMLD(@org.jetbrains.annotations.NotNull()
    androidx.lifecycle.MutableLiveData<com.jieli.broadcastbox.model.ota.MultiOTAState> p0) {
    }
    
    public final void release() {
    }
    
    public final void startMultiOTA(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.util.List<com.jieli.broadcastbox.model.BroadcastBoxInfo> infos) {
    }
}
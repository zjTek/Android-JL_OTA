package com.jieli.otasdk.ui.settings;

/**
 * @author zqjasonZhong
 * @since 2022/9/13
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 配置逻辑实现
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0010\u001a\u00020\u0005J\u0006\u0010\u0011\u001a\u00020\u000bJ\u0006\u0010\u0012\u001a\u00020\u000bJ\u0006\u0010\u0013\u001a\u00020\u0014J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u000bJ\u000e\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000bJ\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r\u00a8\u0006\u001d"}, d2 = {"Lcom/jieli/otasdk/ui/settings/ConfigViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "tag", "", "kotlin.jvm.PlatformType", "configHelper", "Lcom/jieli/otasdk/tool/config/ConfigHelper;", "configChangeMLD", "Landroidx/lifecycle/MutableLiveData;", "", "getConfigChangeMLD", "()Landroidx/lifecycle/MutableLiveData;", "saveSettingMLD", "getSaveSettingMLD", "getLogFileDirPath", "isChangeConfig", "isAutoTest", "getOtaConfiguration", "Lcom/jieli/otasdk/data/model/setting/OtaConfiguration;", "updateSettingConfigure", "", "newCfg", "isSave", "saveConfiguration", "formatBleMtu", "", "mtu", "PBOTA_V1.2_1_release"})
public final class ConfigViewModel extends androidx.lifecycle.ViewModel {
    private final java.lang.String tag = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.otasdk.tool.config.ConfigHelper configHelper = null;
    
    /**
     * 配置更改回调
     */
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> configChangeMLD = null;
    
    /**
     * 保存配置回调
     */
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> saveSettingMLD = null;
    
    public ConfigViewModel() {
        super();
    }
    
    /**
     * 配置更改回调
     */
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> getConfigChangeMLD() {
        return null;
    }
    
    /**
     * 保存配置回调
     */
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> getSaveSettingMLD() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getLogFileDirPath() {
        return null;
    }
    
    public final boolean isChangeConfig() {
        return false;
    }
    
    public final boolean isAutoTest() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jieli.otasdk.data.model.setting.OtaConfiguration getOtaConfiguration() {
        return null;
    }
    
    public final void updateSettingConfigure(@org.jetbrains.annotations.NotNull()
    com.jieli.otasdk.data.model.setting.OtaConfiguration newCfg, boolean isSave) {
    }
    
    public final void saveConfiguration(boolean isSave) {
    }
    
    private final int formatBleMtu(int mtu) {
        return 0;
    }
}
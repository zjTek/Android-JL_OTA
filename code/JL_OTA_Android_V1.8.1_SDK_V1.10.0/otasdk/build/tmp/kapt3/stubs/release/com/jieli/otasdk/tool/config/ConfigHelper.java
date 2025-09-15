package com.jieli.otasdk.tool.config;

/**
 * @author zqjasonZhong
 * @since 2022/9/8
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 配置辅助类
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0016\u0018\u0000 62\u00020\u0001:\u00016B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u0003J\u0006\u0010\r\u001a\u00020\nJ\u000e\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nJ\u0006\u0010\u0010\u001a\u00020\nJ\u000e\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\nJ\u0006\u0010\u0013\u001a\u00020\nJ\u000e\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\nJ\u0006\u0010\u0016\u001a\u00020\nJ\u000e\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\nJ\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u001b\u001a\u00020\f2\b\b\u0001\u0010\u001c\u001a\u00020\u001aJ\u0006\u0010\u001d\u001a\u00020\nJ\u000e\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\nJ\b\u0010 \u001a\u0004\u0018\u00010!J\u0010\u0010\"\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010!J\u0006\u0010$\u001a\u00020\nJ\u000e\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020\nJ\u0006\u0010&\u001a\u00020\u001aJ\u000e\u0010\'\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u001aJ\u0006\u0010)\u001a\u00020\nJ\u000e\u0010*\u001a\u00020\f2\u0006\u0010)\u001a\u00020\nJ\u0006\u0010+\u001a\u00020\u001aJ\u000e\u0010,\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u001aJ\b\u0010-\u001a\u0004\u0018\u00010!J\u0010\u0010.\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010!J\u0006\u00100\u001a\u00020\nJ\u000e\u00101\u001a\u00020\f2\u0006\u00102\u001a\u00020\nJ\u0006\u00103\u001a\u00020\nJ\u000e\u00104\u001a\u00020\f2\u0006\u00105\u001a\u00020\nR\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00067"}, d2 = {"Lcom/jieli/otasdk/tool/config/ConfigHelper;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "preferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "isAgreePolicy", "", "setAgreePolicyVersion", "", "isBleWay", "setBleWay", "isBle", "isUseDeviceAuth", "setUseDeviceAuth", "isAuth", "isHidDevice", "setHidDevice", "isHid", "isUseCustomReConnectWay", "setUseCustomReConnectWay", "isCustom", "getBleRequestMtu", "", "setBleRequestMtu", "mtu", "isUseMultiSppChannel", "setUseMultiSppChannel", "isUseMulti", "getCustomSppChannel", "", "setCustomSppChannel", "uuid", "isAutoTest", "setAutoTest", "getAutoTestCount", "setAutoTestCount", "count", "isFaultTolerant", "setFaultTolerant", "getFaultTolerantCount", "setFaultTolerantCount", "getScanFilter", "setScanFilter", "scanFilter", "isDevelopMode", "setDevelopMode", "developMode", "isEnableBroadcastBox", "enableBroadcastBox", "enable", "Companion", "PBOTA_V1.2_1_release"})
public class ConfigHelper {
    
    /**
     * 最新的协议对应的APP版本号
     */
    private static final int LATEST_POLICY_APP_VERSION = 10800;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_DOWNLOAD_URI = "download_uri";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_AGREE_POLICY_VERSION = "agree_policy_version";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_COMMUNICATION_WAY = "communication_way";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_IS_USE_DEVICE_AUTH = "is_use_device_auth";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_IS_HID_DEVICE = "is_hid_device";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_USE_CUSTOM_RECONNECT_WAY = "use_custom_reconnect_way";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_BLE_MTU_VALUE = "ble_mtu_value";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_SPP_MULTIPLE_CHANNEL = "spp_multiple_channel";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_SPP_CUSTOM_UUID = "spp_custom_uuid";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_AUTO_TEST_OTA = "auto_test_ota";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_AUTO_TEST_COUNT = "auto_test_count";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_FAULT_TOLERANT = "fault_tolerant";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_FAULT_TOLERANT_COUNT = "fault_tolerant_count";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_SCAN_FILTER_STRING = "scan_filter_string";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_DEVELOP_MODE = "develop_mode";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_BROADCAST_BOX = "broadcast_box_switch";
    @android.annotation.SuppressLint(value = {"StaticFieldLeak"})
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile com.jieli.otasdk.tool.config.ConfigHelper instance;
    private final android.content.SharedPreferences preferences = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jieli.otasdk.tool.config.ConfigHelper.Companion Companion = null;
    
    private ConfigHelper(android.content.Context context) {
        super();
    }
    
    public final boolean isAgreePolicy() {
        return false;
    }
    
    public final void setAgreePolicyVersion(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    public final boolean isBleWay() {
        return false;
    }
    
    public final void setBleWay(boolean isBle) {
    }
    
    public final boolean isUseDeviceAuth() {
        return false;
    }
    
    public final void setUseDeviceAuth(boolean isAuth) {
    }
    
    public final boolean isHidDevice() {
        return false;
    }
    
    public final void setHidDevice(boolean isHid) {
    }
    
    public final boolean isUseCustomReConnectWay() {
        return false;
    }
    
    public final void setUseCustomReConnectWay(boolean isCustom) {
    }
    
    public final int getBleRequestMtu() {
        return 0;
    }
    
    public final void setBleRequestMtu(@androidx.annotation.IntRange(from = 20L, to = 509L)
    int mtu) {
    }
    
    public final boolean isUseMultiSppChannel() {
        return false;
    }
    
    public final void setUseMultiSppChannel(boolean isUseMulti) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getCustomSppChannel() {
        return null;
    }
    
    public final void setCustomSppChannel(@org.jetbrains.annotations.Nullable()
    java.lang.String uuid) {
    }
    
    public final boolean isAutoTest() {
        return false;
    }
    
    public final void setAutoTest(boolean isAutoTest) {
    }
    
    public final int getAutoTestCount() {
        return 0;
    }
    
    public final void setAutoTestCount(int count) {
    }
    
    public final boolean isFaultTolerant() {
        return false;
    }
    
    public final void setFaultTolerant(boolean isFaultTolerant) {
    }
    
    public final int getFaultTolerantCount() {
        return 0;
    }
    
    public final void setFaultTolerantCount(int count) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getScanFilter() {
        return null;
    }
    
    public final void setScanFilter(@org.jetbrains.annotations.Nullable()
    java.lang.String scanFilter) {
    }
    
    public final boolean isDevelopMode() {
        return false;
    }
    
    public final void setDevelopMode(boolean developMode) {
    }
    
    public final boolean isEnableBroadcastBox() {
        return false;
    }
    
    public final void enableBroadcastBox(boolean enable) {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0019\u001a\u00020\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2 = {"Lcom/jieli/otasdk/tool/config/ConfigHelper$Companion;", "", "<init>", "()V", "LATEST_POLICY_APP_VERSION", "", "KEY_DOWNLOAD_URI", "", "KEY_AGREE_POLICY_VERSION", "KEY_COMMUNICATION_WAY", "KEY_IS_USE_DEVICE_AUTH", "KEY_IS_HID_DEVICE", "KEY_USE_CUSTOM_RECONNECT_WAY", "KEY_BLE_MTU_VALUE", "KEY_SPP_MULTIPLE_CHANNEL", "KEY_SPP_CUSTOM_UUID", "KEY_AUTO_TEST_OTA", "KEY_AUTO_TEST_COUNT", "KEY_FAULT_TOLERANT", "KEY_FAULT_TOLERANT_COUNT", "KEY_SCAN_FILTER_STRING", "KEY_DEVELOP_MODE", "KEY_BROADCAST_BOX", "instance", "Lcom/jieli/otasdk/tool/config/ConfigHelper;", "getInstance", "PBOTA_V1.2_1_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jieli.otasdk.tool.config.ConfigHelper getInstance() {
            return null;
        }
    }
}
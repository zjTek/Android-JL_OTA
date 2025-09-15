package com.jieli.otasdk.data.model.setting;

/**
 * OtaConfiguration
 * @author zqjasonZhong
 * @since 2025/2/11
 * @email zhongzhuocheng@zh-jieli.com
 * @desc OTA配置
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0002\u0010\u0006J\u0018\u0010%\u001a\u00020&2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\'\u001a\u00020\u0015H\u0016J\b\u0010(\u001a\u00020\u0015H\u0016J\u0006\u0010)\u001a\u00020\bJ\b\u0010*\u001a\u00020+H\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\t\"\u0004\b\u0013\u0010\u000bR\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\t\"\u0004\b\u001b\u0010\u000bR\u001a\u0010\u001c\u001a\u00020\u0015X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0017\"\u0004\b\u001e\u0010\u0019R\u001a\u0010\u001f\u001a\u00020\u0015X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0017\"\u0004\b!\u0010\u0019R\u001a\u0010\"\u001a\u00020\u0015X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0017\"\u0004\b$\u0010\u0019\u00a8\u0006-"}, d2 = {"Lcom/jieli/otasdk/data/model/setting/OtaConfiguration;", "Landroid/os/Parcelable;", "<init>", "()V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "isUseDeviceAuth", "", "()Z", "setUseDeviceAuth", "(Z)V", "isHidDevice", "setHidDevice", "isCustomReconnect", "setCustomReconnect", "isDevelopMode", "setDevelopMode", "isAutoTest", "setAutoTest", "autoTestCount", "", "getAutoTestCount", "()I", "setAutoTestCount", "(I)V", "isAllowFaultTolerant", "setAllowFaultTolerant", "faultTolerantCount", "getFaultTolerantCount", "setFaultTolerantCount", "connectionWay", "getConnectionWay", "setConnectionWay", "bleMtu", "getBleMtu", "setBleMtu", "writeToParcel", "", "flags", "describeContents", "isBleWay", "toString", "", "CREATOR", "PBOTA_V1.2_1_release"})
public final class OtaConfiguration implements android.os.Parcelable {
    
    /**
     * 设备认证
     */
    private boolean isUseDeviceAuth = false;
    
    /**
     * 是否回连HID设备
     */
    private boolean isHidDevice = false;
    
    /**
     * 是否自定义回连方式
     */
    private boolean isCustomReconnect = false;
    
    /**
     * 是否开发者模式
     */
    private boolean isDevelopMode = false;
    
    /**
     * 是否自动化测试OTA
     */
    private boolean isAutoTest = false;
    
    /**
     * 测试次数
     */
    private int autoTestCount = 30;
    
    /**
     * 是否允许容错
     */
    private boolean isAllowFaultTolerant = false;
    
    /**
     * 容错次数
     */
    private int faultTolerantCount = 1;
    
    /**
     * 连接方式
     */
    private int connectionWay = com.jieli.jl_bt_ota.constant.BluetoothConstant.PROTOCOL_TYPE_BLE;
    
    /**
     * BLE的调整MTU
     */
    private int bleMtu = com.jieli.jl_bt_ota.constant.BluetoothConstant.BLE_MTU_MAX;
    @org.jetbrains.annotations.NotNull()
    public static final com.jieli.otasdk.data.model.setting.OtaConfiguration.CREATOR CREATOR = null;
    
    public OtaConfiguration() {
        super();
    }
    
    /**
     * 设备认证
     */
    public final boolean isUseDeviceAuth() {
        return false;
    }
    
    /**
     * 设备认证
     */
    public final void setUseDeviceAuth(boolean p0) {
    }
    
    /**
     * 是否回连HID设备
     */
    public final boolean isHidDevice() {
        return false;
    }
    
    /**
     * 是否回连HID设备
     */
    public final void setHidDevice(boolean p0) {
    }
    
    /**
     * 是否自定义回连方式
     */
    public final boolean isCustomReconnect() {
        return false;
    }
    
    /**
     * 是否自定义回连方式
     */
    public final void setCustomReconnect(boolean p0) {
    }
    
    /**
     * 是否开发者模式
     */
    public final boolean isDevelopMode() {
        return false;
    }
    
    /**
     * 是否开发者模式
     */
    public final void setDevelopMode(boolean p0) {
    }
    
    /**
     * 是否自动化测试OTA
     */
    public final boolean isAutoTest() {
        return false;
    }
    
    /**
     * 是否自动化测试OTA
     */
    public final void setAutoTest(boolean p0) {
    }
    
    /**
     * 测试次数
     */
    public final int getAutoTestCount() {
        return 0;
    }
    
    /**
     * 测试次数
     */
    public final void setAutoTestCount(int p0) {
    }
    
    /**
     * 是否允许容错
     */
    public final boolean isAllowFaultTolerant() {
        return false;
    }
    
    /**
     * 是否允许容错
     */
    public final void setAllowFaultTolerant(boolean p0) {
    }
    
    /**
     * 容错次数
     */
    public final int getFaultTolerantCount() {
        return 0;
    }
    
    /**
     * 容错次数
     */
    public final void setFaultTolerantCount(int p0) {
    }
    
    /**
     * 连接方式
     */
    public final int getConnectionWay() {
        return 0;
    }
    
    /**
     * 连接方式
     */
    public final void setConnectionWay(int p0) {
    }
    
    /**
     * BLE的调整MTU
     */
    public final int getBleMtu() {
        return 0;
    }
    
    /**
     * BLE的调整MTU
     */
    public final void setBleMtu(int p0) {
    }
    
    public OtaConfiguration(@org.jetbrains.annotations.NotNull()
    android.os.Parcel parcel) {
        super();
    }
    
    @java.lang.Override()
    public void writeToParcel(@org.jetbrains.annotations.NotNull()
    android.os.Parcel parcel, int flags) {
    }
    
    @java.lang.Override()
    public int describeContents() {
        return 0;
    }
    
    public final boolean isBleWay() {
        return false;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016\u00a2\u0006\u0002\u0010\f\u00a8\u0006\r"}, d2 = {"Lcom/jieli/otasdk/data/model/setting/OtaConfiguration$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/jieli/otasdk/data/model/setting/OtaConfiguration;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/jieli/otasdk/data/model/setting/OtaConfiguration;", "PBOTA_V1.2_1_release"})
    public static final class CREATOR implements android.os.Parcelable.Creator<com.jieli.otasdk.data.model.setting.OtaConfiguration> {
        
        private CREATOR() {
            super();
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public com.jieli.otasdk.data.model.setting.OtaConfiguration createFromParcel(@org.jetbrains.annotations.NotNull()
        android.os.Parcel parcel) {
            return null;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public com.jieli.otasdk.data.model.setting.OtaConfiguration[] newArray(int size) {
            return null;
        }
    }
}
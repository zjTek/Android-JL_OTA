package com.jieli.otasdk.data.constant;

/**
 * 常量声明
 *
 * @author zqjasonZhong
 * @date 2019/12/30
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/jieli/otasdk/data/constant/OtaConstant;", "", "<init>", "()V", "Companion", "PBOTA_V1.2_1_release"})
public final class OtaConstant {
    @org.jetbrains.annotations.NotNull()
    private static final java.util.UUID UUID_A2DP = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.UUID UUID_SPP = null;
    public static final int PROTOCOL_BLE = 0;
    public static final int PROTOCOL_SPP = 1;
    public static final int CURRENT_PROTOCOL = 0;
    public static final boolean IS_NEED_DEVICE_AUTH = true;
    public static final boolean HID_DEVICE_WAY = false;
    public static final boolean NEED_CUSTOM_RECONNECT_WAY = false;
    public static final boolean USE_SPP_MULTIPLE_CHANNEL = false;
    public static final boolean AUTO_TEST_OTA = false;
    public static final int AUTO_TEST_COUNT = 30;
    public static final boolean AUTO_FAULT_TOLERANT = false;
    public static final int AUTO_FAULT_TOLERANT_COUNT = 1;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DIR_ROOT = "JieLiOTA";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DIR_UPGRADE = "upgrade";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DIR_LOGCAT = "logcat";
    public static final long SCAN_TIMEOUT = 10000L;
    @org.jetbrains.annotations.NotNull()
    public static final com.jieli.otasdk.data.constant.OtaConstant.Companion Companion = null;
    
    public OtaConstant() {
        super();
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u00182\u0016\u0010\u001f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010 \"\u0004\u0018\u00010\u0001\u00a2\u0006\u0002\u0010!R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0018X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2 = {"Lcom/jieli/otasdk/data/constant/OtaConstant$Companion;", "", "<init>", "()V", "UUID_A2DP", "Ljava/util/UUID;", "getUUID_A2DP", "()Ljava/util/UUID;", "UUID_SPP", "getUUID_SPP", "PROTOCOL_BLE", "", "PROTOCOL_SPP", "CURRENT_PROTOCOL", "IS_NEED_DEVICE_AUTH", "", "HID_DEVICE_WAY", "NEED_CUSTOM_RECONNECT_WAY", "USE_SPP_MULTIPLE_CHANNEL", "AUTO_TEST_OTA", "AUTO_TEST_COUNT", "AUTO_FAULT_TOLERANT", "AUTO_FAULT_TOLERANT_COUNT", "DIR_ROOT", "", "DIR_UPGRADE", "DIR_LOGCAT", "SCAN_TIMEOUT", "", "formatString", "format", "args", "", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "PBOTA_V1.2_1_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.UUID getUUID_A2DP() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.UUID getUUID_SPP() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String formatString(@org.jetbrains.annotations.NotNull()
        java.lang.String format, @org.jetbrains.annotations.NotNull()
        java.lang.Object... args) {
            return null;
        }
    }
}
package com.jieli.otasdk;

/**
 * MainApplication
 * @author zqjasonZhong
 * @since 2025/2/11
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 应用主入口
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\r\u001a\u00020\u000eH\u0004J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\u0006\u0010\u0010\u001a\u00020\u000eJ\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\b\u0010\u0012\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D\u00a2\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@BX\u0086.\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@BX\u0086.\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n\u00a8\u0006\u0014"}, d2 = {"Lcom/jieli/otasdk/MainApplication;", "Landroid/app/Application;", "<init>", "()V", "isDebug", "", "value", "", "oTAFileDir", "getOTAFileDir", "()Ljava/lang/String;", "logFileDir", "getLogFileDir", "finalize", "", "onCreate", "init", "handleLog", "checkOldOTAFileDir", "Companion", "PBOTA_V1.2_1_release"})
public final class MainApplication extends android.app.Application {
    
    /**
     * 是否调试模式
     */
    private final boolean isDebug = true;
    
    /**
     * OTA文件夹路径
     */
    private java.lang.String oTAFileDir;
    
    /**
     * 日志文件夹路径
     */
    private java.lang.String logFileDir;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "MainApplication";
    private static com.jieli.otasdk.MainApplication instance;
    @org.jetbrains.annotations.NotNull()
    public static final com.jieli.otasdk.MainApplication.Companion Companion = null;
    
    public MainApplication() {
        super();
    }
    
    /**
     * OTA文件夹路径
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getOTAFileDir() {
        return null;
    }
    
    /**
     * 日志文件夹路径
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getLogFileDir() {
        return null;
    }
    
    @kotlin.jvm.Throws(exceptionClasses = {java.lang.Throwable.class})
    protected final void finalize() throws java.lang.Throwable {
    }
    
    @java.lang.Override()
    public void onCreate() {
    }
    
    public final void init() {
    }
    
    private final void handleLog(boolean isDebug) {
    }
    
    private final void checkOldOTAFileDir() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public static final com.jieli.otasdk.MainApplication getInstance() {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R&\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078\u0006@BX\u0087.\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lcom/jieli/otasdk/MainApplication$Companion;", "", "<init>", "()V", "TAG", "", "value", "Lcom/jieli/otasdk/MainApplication;", "instance", "getInstance$annotations", "getInstance", "()Lcom/jieli/otasdk/MainApplication;", "PBOTA_V1.2_1_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jieli.otasdk.MainApplication getInstance() {
            return null;
        }
        
        @kotlin.jvm.JvmStatic()
        @java.lang.Deprecated()
        public static void getInstance$annotations() {
        }
    }
}
package com.jieli.otasdk_autotest.tool.auto.task;

/**
 * @author zqjasonZhong
 * @since 2022/9/14
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 更新设备任务
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\u0007H\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lcom/jieli/otasdk_autotest/tool/auto/task/UpdateTask;", "Lcom/jieli/otasdk_autotest/tool/auto/TestTask;", "context", "Landroid/content/Context;", "otaManager", "Lcom/jieli/otasdk/tool/ota/OTAManager;", "otaFilePath", "", "callback", "Lcom/jieli/jl_bt_ota/interfaces/IUpgradeCallback;", "<init>", "(Landroid/content/Context;Lcom/jieli/otasdk/tool/ota/OTAManager;Ljava/lang/String;Lcom/jieli/jl_bt_ota/interfaces/IUpgradeCallback;)V", "getName", "isRun", "", "startTest", "", "listener", "Lcom/jieli/otasdk_autotest/tool/auto/OnTaskListener;", "stopTest", "PBOTA_V1.2_1_release"})
public final class UpdateTask extends com.jieli.otasdk_autotest.tool.auto.TestTask {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.otasdk.tool.ota.OTAManager otaManager = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String otaFilePath = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.jl_bt_ota.interfaces.IUpgradeCallback callback = null;
    
    public UpdateTask(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.jieli.otasdk.tool.ota.OTAManager otaManager, @org.jetbrains.annotations.Nullable()
    java.lang.String otaFilePath, @org.jetbrains.annotations.NotNull()
    com.jieli.jl_bt_ota.interfaces.IUpgradeCallback callback) {
        super(0);
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String getName() {
        return null;
    }
    
    @java.lang.Override()
    public boolean isRun() {
        return false;
    }
    
    @java.lang.Override()
    public void startTest(@org.jetbrains.annotations.NotNull()
    com.jieli.otasdk_autotest.tool.auto.OnTaskListener listener) {
    }
    
    @java.lang.Override()
    public boolean stopTest() {
        return false;
    }
}
package com.jieli.otasdk_autotest.tool.auto;

/**
 * @author zqjasonZhong
 * @since 2022/9/14
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 任务管理器
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00172\u00020\u0001:\u0002\u0017\u0018B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u001e\u0010\u0010\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\u0014\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\u0015\u001a\u00020\rJ\u0012\u0010\u0016\u001a\u00020\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2 = {"Lcom/jieli/otasdk_autotest/tool/auto/TaskManager;", "", "<init>", "()V", "handleThread", "Lcom/jieli/otasdk_autotest/tool/auto/TaskManager$HandleThread;", "callback", "Lcom/jieli/otasdk_autotest/tool/auto/TaskQueueCallback;", "faultTolerant", "", "isTestRun", "", "destroy", "", "getTestParam", "Lcom/jieli/otasdk_autotest/data/auto/TestParam;", "startTest", "taskList", "", "Lcom/jieli/otasdk_autotest/tool/auto/TestTask;", "setFaultTolerantCount", "stopTest", "setTaskQueueCallback", "Companion", "HandleThread", "PBOTA_V1.2_1_release"})
public final class TaskManager {
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private volatile com.jieli.otasdk_autotest.tool.auto.TaskManager.HandleThread handleThread;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private volatile com.jieli.otasdk_autotest.tool.auto.TaskQueueCallback callback;
    
    /**
     * 总的容错次数
     */
    @kotlin.jvm.Volatile()
    private volatile int faultTolerant = 0;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String TAG = "TaskManager";
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile com.jieli.otasdk_autotest.tool.auto.TaskManager instance;
    @org.jetbrains.annotations.NotNull()
    public static final com.jieli.otasdk_autotest.tool.auto.TaskManager.Companion Companion = null;
    
    private TaskManager() {
        super();
    }
    
    public final boolean isTestRun() {
        return false;
    }
    
    public final void destroy() {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.jieli.otasdk_autotest.data.auto.TestParam getTestParam() {
        return null;
    }
    
    public final boolean startTest(@org.jetbrains.annotations.NotNull()
    java.util.List<com.jieli.otasdk_autotest.tool.auto.TestTask> taskList, @org.jetbrains.annotations.Nullable()
    com.jieli.otasdk_autotest.tool.auto.TaskQueueCallback callback) {
        return false;
    }
    
    /**
     * 设置容错次数
     */
    public final void setFaultTolerantCount(int faultTolerant) {
    }
    
    public final void stopTest() {
    }
    
    private final void setTaskQueueCallback(com.jieli.otasdk_autotest.tool.auto.TaskQueueCallback callback) {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2 = {"Lcom/jieli/otasdk_autotest/tool/auto/TaskManager$Companion;", "", "<init>", "()V", "TAG", "", "instance", "Lcom/jieli/otasdk_autotest/tool/auto/TaskManager;", "getInstance", "PBOTA_V1.2_1_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jieli.otasdk_autotest.tool.auto.TaskManager getInstance() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u000e\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u0010J\u0006\u0010\u001c\u001a\u00020\u001aJ\u0018\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0010H\u0002J\b\u0010 \u001a\u00020\u001aH\u0002J\"\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010$H\u0002J\"\u0010%\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010$H\u0002J*\u0010\'\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010$H\u0002J\u0010\u0010)\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u0010H\u0002J\b\u0010\u000b\u001a\u00020\u001aH\u0002J\b\u0010*\u001a\u00020\u001aH\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006+"}, d2 = {"Lcom/jieli/otasdk_autotest/tool/auto/TaskManager$HandleThread;", "Ljava/lang/Thread;", "taskList", "", "Lcom/jieli/otasdk_autotest/tool/auto/TestTask;", "callback", "Lcom/jieli/otasdk_autotest/tool/auto/TaskQueueCallback;", "<init>", "(Ljava/util/List;Lcom/jieli/otasdk_autotest/tool/auto/TaskQueueCallback;)V", "uiHandler", "Landroid/os/Handler;", "lock", "Ljava/lang/Object;", "isTaskLock", "", "taskResult", "", "testParam", "Lcom/jieli/otasdk_autotest/data/auto/TestParam;", "getTestParam", "()Lcom/jieli/otasdk_autotest/data/auto/TestParam;", "setTestParam", "(Lcom/jieli/otasdk_autotest/data/auto/TestParam;)V", "currentErrorCount", "faultTolerant", "run", "", "setFaultTolerant", "stopHandleThread", "handleTaskResult", "task", "result", "cbStart", "cbTaskStart", "id", "message", "", "cbTaskLogcat", "log", "cbTaskStop", "code", "cbFinish", "unLock", "PBOTA_V1.2_1_release"})
    public static final class HandleThread extends java.lang.Thread {
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<com.jieli.otasdk_autotest.tool.auto.TestTask> taskList = null;
        @org.jetbrains.annotations.Nullable()
        private com.jieli.otasdk_autotest.tool.auto.TaskQueueCallback callback;
        @org.jetbrains.annotations.NotNull()
        private final android.os.Handler uiHandler = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.Object lock = null;
        @kotlin.jvm.Volatile()
        private volatile boolean isTaskLock = false;
        @kotlin.jvm.Volatile()
        private volatile int taskResult = -1;
        public com.jieli.otasdk_autotest.data.auto.TestParam testParam;
        
        /**
         * 当前失败次数
         */
        @kotlin.jvm.Volatile()
        private volatile int currentErrorCount = 0;
        
        /**
         * 总的容错次数
         */
        @kotlin.jvm.Volatile()
        private volatile int faultTolerant = 0;
        
        public HandleThread(@org.jetbrains.annotations.NotNull()
        java.util.List<com.jieli.otasdk_autotest.tool.auto.TestTask> taskList, @org.jetbrains.annotations.Nullable()
        com.jieli.otasdk_autotest.tool.auto.TaskQueueCallback callback) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jieli.otasdk_autotest.data.auto.TestParam getTestParam() {
            return null;
        }
        
        public final void setTestParam(@org.jetbrains.annotations.NotNull()
        com.jieli.otasdk_autotest.data.auto.TestParam p0) {
        }
        
        @java.lang.Override()
        public void run() {
        }
        
        public final void setFaultTolerant(int faultTolerant) {
        }
        
        @kotlin.jvm.Synchronized()
        public final synchronized void stopHandleThread() {
        }
        
        private final void handleTaskResult(com.jieli.otasdk_autotest.tool.auto.TestTask task, int result) {
        }
        
        private final void cbStart() {
        }
        
        private final void cbTaskStart(int id, com.jieli.otasdk_autotest.tool.auto.TestTask task, java.lang.String message) {
        }
        
        private final void cbTaskLogcat(int id, com.jieli.otasdk_autotest.tool.auto.TestTask task, java.lang.String log) {
        }
        
        private final void cbTaskStop(int id, com.jieli.otasdk_autotest.tool.auto.TestTask task, int code, java.lang.String message) {
        }
        
        private final void cbFinish(int code) {
        }
        
        private final void lock() {
        }
        
        private final void unLock() {
        }
    }
}
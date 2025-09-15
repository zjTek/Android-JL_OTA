package com.jieli.otasdk_autotest.tool.auto;

/**
 * @author zqjasonZhong
 * @since 2022/9/19
 * @email zhongzhuocheng@zh-jieli.com
 * @desc  任务队列回调
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\"\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\"\u0010\r\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\fH&J*\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\"\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&\u00a8\u0006\u0013\u00c0\u0006\u0003"}, d2 = {"Lcom/jieli/otasdk_autotest/tool/auto/TaskQueueCallback;", "", "onStart", "", "param", "Lcom/jieli/otasdk_autotest/data/auto/TestParam;", "onTaskStart", "id", "", "task", "Lcom/jieli/otasdk_autotest/tool/auto/TestTask;", "message", "", "onTaskLogcat", "log", "onTaskStop", "code", "onFinish", "success", "PBOTA_V1.2_1_release"})
public abstract interface TaskQueueCallback {
    
    /**
     * 回调任务队列开始
     *
     * @param param 测试开始参数
     */
    public abstract void onStart(@org.jetbrains.annotations.NotNull()
    com.jieli.otasdk_autotest.data.auto.TestParam param);
    
    /**
     * 回调任务开始
     *
     * @param id 任务ID
     * @param task 任务对象
     * @param message 信息
     */
    public abstract void onTaskStart(int id, @org.jetbrains.annotations.NotNull()
    com.jieli.otasdk_autotest.tool.auto.TestTask task, @org.jetbrains.annotations.Nullable()
    java.lang.String message);
    
    /**
     * 回调任务日志
     *
     * @param id 任务ID
     * @param task 任务对象
     * @param log 打印日志
     */
    public abstract void onTaskLogcat(int id, @org.jetbrains.annotations.NotNull()
    com.jieli.otasdk_autotest.tool.auto.TestTask task, @org.jetbrains.annotations.Nullable()
    java.lang.String log);
    
    /**
     * 回调任务结束
     *
     * @param id 任务ID
     * @param task 任务对象
     * @param code 结果码
     * @param message 描述信息
     */
    public abstract void onTaskStop(int id, @org.jetbrains.annotations.NotNull()
    com.jieli.otasdk_autotest.tool.auto.TestTask task, int code, @org.jetbrains.annotations.Nullable()
    java.lang.String message);
    
    /**
     * 回调任务队列结束
     *
     * @param success 成功次数
     * @param code 结果码
     * @param message 描述信息
     */
    public abstract void onFinish(int success, int code, @org.jetbrains.annotations.Nullable()
    java.lang.String message);
}
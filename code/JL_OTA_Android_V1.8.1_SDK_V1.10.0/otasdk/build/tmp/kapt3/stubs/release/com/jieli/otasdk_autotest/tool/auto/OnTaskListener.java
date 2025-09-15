package com.jieli.otasdk_autotest.tool.auto;

/**
 * @author zqjasonZhong
 * @since 2022/9/14
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 任务事件监听器
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H&J\u001a\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&\u00a8\u0006\u000b\u00c0\u0006\u0003"}, d2 = {"Lcom/jieli/otasdk_autotest/tool/auto/OnTaskListener;", "", "onStart", "", "message", "", "onLogcat", "log", "onFinish", "code", "", "PBOTA_V1.2_1_release"})
public abstract interface OnTaskListener {
    
    public abstract void onStart(@org.jetbrains.annotations.Nullable()
    java.lang.String message);
    
    public abstract void onLogcat(@org.jetbrains.annotations.Nullable()
    java.lang.String log);
    
    public abstract void onFinish(int code, @org.jetbrains.annotations.Nullable()
    java.lang.String message);
}
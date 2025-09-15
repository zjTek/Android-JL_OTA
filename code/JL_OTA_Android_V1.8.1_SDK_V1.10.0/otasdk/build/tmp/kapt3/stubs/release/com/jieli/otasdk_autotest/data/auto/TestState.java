package com.jieli.otasdk_autotest.data.auto;

/**
 * @author zqjasonZhong
 * @since 2022/9/19
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 自动测试状态
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0016\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\t"}, d2 = {"Lcom/jieli/otasdk_autotest/data/auto/TestState;", "", "state", "", "<init>", "(I)V", "getState", "()I", "Companion", "PBOTA_V1.2_1_release"})
public class TestState {
    private final int state = 0;
    public static final int TEST_STATE_IDLE = 0;
    public static final int TEST_STATE_WORKING = 1;
    public static final int TEST_STATE_TASK_START = 2;
    public static final int TEST_STATE_TASK_LOG = 3;
    public static final int TEST_STATE_TASK_END = 4;
    @org.jetbrains.annotations.NotNull()
    public static final com.jieli.otasdk_autotest.data.auto.TestState.Companion Companion = null;
    
    public TestState(int state) {
        super();
    }
    
    public final int getState() {
        return 0;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"Lcom/jieli/otasdk_autotest/data/auto/TestState$Companion;", "", "<init>", "()V", "TEST_STATE_IDLE", "", "TEST_STATE_WORKING", "TEST_STATE_TASK_START", "TEST_STATE_TASK_LOG", "TEST_STATE_TASK_END", "PBOTA_V1.2_1_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}
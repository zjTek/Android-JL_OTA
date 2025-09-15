package com.jieli.otasdk.util;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/jieli/otasdk/util/ViewUtil;", "", "<init>", "()V", "Companion", "PBOTA_V1.2_1_release"})
public final class ViewUtil {
    @org.jetbrains.annotations.Nullable()
    private static kotlinx.coroutines.Job clickJob;
    @org.jetbrains.annotations.NotNull()
    public static final com.jieli.otasdk.util.ViewUtil.Companion Companion = null;
    
    public ViewUtil() {
        super();
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rJ\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000fJ&\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u001aR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lcom/jieli/otasdk/util/ViewUtil$Companion;", "", "<init>", "()V", "clickJob", "Lkotlinx/coroutines/Job;", "setImmersiveStateBar", "", "window", "Landroid/view/Window;", "isLight", "", "dp2px", "", "context", "Landroid/content/Context;", "dp", "getAppVersion", "getAppVersionName", "", "banQuickClick", "scope", "Lkotlinx/coroutines/CoroutineScope;", "time", "", "handler", "Lkotlin/Function0;", "PBOTA_V1.2_1_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        /**
         * 设置沉浸式状态栏
         *
         * @param window 窗口控件
         * @param isLight 是否高亮
         */
        public final void setImmersiveStateBar(@org.jetbrains.annotations.NotNull()
        android.view.Window window, boolean isLight) {
        }
        
        /**
         * DP转换PX
         *
         * @param context 上下文
         * @param dp 值
         */
        public final int dp2px(@org.jetbrains.annotations.NotNull()
        android.content.Context context, int dp) {
            return 0;
        }
        
        /**
         * 获取APP版本号
         * @param context 上下文
         * @return Int 版本号
         */
        public final int getAppVersion(@org.jetbrains.annotations.NotNull()
        android.content.Context context) {
            return 0;
        }
        
        /**
         * 获取APP版本名
         * @param context 上下文
         * @return String 版本号
         */
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getAppVersionName(@org.jetbrains.annotations.NotNull()
        android.content.Context context) {
            return null;
        }
        
        /**
         * 防止快速点击事件
         */
        public final void banQuickClick(@org.jetbrains.annotations.NotNull()
        kotlinx.coroutines.CoroutineScope scope, long time, @org.jetbrains.annotations.NotNull()
        kotlin.jvm.functions.Function0<kotlin.Unit> handler) {
        }
    }
}
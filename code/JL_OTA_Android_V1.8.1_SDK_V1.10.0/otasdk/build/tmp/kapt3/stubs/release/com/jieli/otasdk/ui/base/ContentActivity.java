package com.jieli.otasdk.ui.base;

/**
 * @author zqjasonZhong
 * @since 2025/1/13
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 通用界面
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u0010H\u0014J\b\u0010\u0014\u001a\u00020\u0010H\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e\u00a8\u0006\u0016"}, d2 = {"Lcom/jieli/otasdk/ui/base/ContentActivity;", "Lcom/jieli/otasdk/ui/base/BaseActivity;", "<init>", "()V", "binding", "Lcom/jieli/otasdk/databinding/ActivityContentBinding;", "fragmentClazzPath", "", "customExit", "Lkotlin/Function0;", "", "getCustomExit", "()Lkotlin/jvm/functions/Function0;", "setCustomExit", "(Lkotlin/jvm/functions/Function0;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onBackPressed", "Companion", "PBOTA_V1.2_1_release"})
public final class ContentActivity extends com.jieli.otasdk.ui.base.BaseActivity {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String KEY_CLASS_PATH = "class_path";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String KEY_BUNDLE = "bundle";
    private static final long MIN_START_ACTIVITY_INTERVAL = 500L;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.HashMap<java.lang.String, java.lang.Long> fastClickLimit = null;
    private com.jieli.otasdk.databinding.ActivityContentBinding binding;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String fragmentClazzPath;
    @org.jetbrains.annotations.Nullable()
    private kotlin.jvm.functions.Function0<java.lang.Boolean> customExit;
    @org.jetbrains.annotations.NotNull()
    public static final com.jieli.otasdk.ui.base.ContentActivity.Companion Companion = null;
    
    public ContentActivity() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final kotlin.jvm.functions.Function0<java.lang.Boolean> getCustomExit() {
        return null;
    }
    
    public final void setCustomExit(@org.jetbrains.annotations.Nullable()
    kotlin.jvm.functions.Function0<java.lang.Boolean> p0) {
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    @java.lang.Override()
    protected void onDestroy() {
    }
    
    @java.lang.Override()
    @kotlin.Suppress(names = {"DEPRECATION"})
    @java.lang.Deprecated()
    public void onBackPressed() {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J6\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000R*\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\nj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b`\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2 = {"Lcom/jieli/otasdk/ui/base/ContentActivity$Companion;", "", "<init>", "()V", "KEY_CLASS_PATH", "", "KEY_BUNDLE", "MIN_START_ACTIVITY_INTERVAL", "", "fastClickLimit", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "startContentActivity", "", "context", "Landroid/content/Context;", "fragmentClazzPath", "bundle", "Landroid/os/Bundle;", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "fastStart", "", "PBOTA_V1.2_1_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        public final void startContentActivity(@org.jetbrains.annotations.NotNull()
        android.content.Context context, @org.jetbrains.annotations.Nullable()
        java.lang.String fragmentClazzPath, @org.jetbrains.annotations.Nullable()
        android.os.Bundle bundle, @org.jetbrains.annotations.Nullable()
        androidx.activity.result.ActivityResultLauncher<android.content.Intent> launcher) {
        }
        
        private final boolean fastStart(java.lang.String fragmentClazzPath) {
            return false;
        }
    }
}
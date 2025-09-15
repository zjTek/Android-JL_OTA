package com.jieli.otasdk.ui.home;

/**
 * @author zqjasonZhong
 * @since 2025/1/13
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 主界面
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u0010H\u0014J\b\u0010\u0014\u001a\u00020\u0010H\u0014J\u0012\u0010\u0015\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\b\u0010\u0018\u001a\u00020\u0010H\u0014J\b\u0010\u0019\u001a\u00020\u0010H\u0002J\u0012\u0010\u001a\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000e\u00a8\u0006\u001b"}, d2 = {"Lcom/jieli/otasdk/ui/home/MainActivity;", "Lcom/jieli/otasdk/ui/base/BaseActivity;", "<init>", "()V", "binding", "Lcom/jieli/otasdk/databinding/ActivityMainBinding;", "viewModel", "Lcom/jieli/otasdk/ui/home/MainViewModel;", "configViewModel", "Lcom/jieli/otasdk/ui/settings/ConfigViewModel;", "isSkipDestroyViewModel", "", "()Z", "setSkipDestroyViewModel", "(Z)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onPause", "onNewIntent", "intent", "Landroid/content/Intent;", "onDestroy", "initUI", "handleIntent", "PBOTA_V1.2_1_release"})
public final class MainActivity extends com.jieli.otasdk.ui.base.BaseActivity {
    private com.jieli.otasdk.databinding.ActivityMainBinding binding;
    private com.jieli.otasdk.ui.home.MainViewModel viewModel;
    private com.jieli.otasdk.ui.settings.ConfigViewModel configViewModel;
    private boolean isSkipDestroyViewModel = false;
    
    public MainActivity() {
        super();
    }
    
    public final boolean isSkipDestroyViewModel() {
        return false;
    }
    
    public final void setSkipDestroyViewModel(boolean p0) {
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    @java.lang.Override()
    protected void onResume() {
    }
    
    @java.lang.Override()
    protected void onPause() {
    }
    
    @java.lang.Override()
    protected void onNewIntent(@org.jetbrains.annotations.Nullable()
    android.content.Intent intent) {
    }
    
    @java.lang.Override()
    protected void onDestroy() {
    }
    
    private final void initUI() {
    }
    
    private final void handleIntent(android.content.Intent intent) {
    }
}
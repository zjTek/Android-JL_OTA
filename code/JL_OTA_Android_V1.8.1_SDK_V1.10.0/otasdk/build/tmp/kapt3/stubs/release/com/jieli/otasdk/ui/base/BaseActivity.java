package com.jieli.otasdk.ui.base;

/**
 * @author zqjasonZhong
 * @since 2025/1/13
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 基类Activity
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\u0006\u0010\u0012\u001a\u00020\u0013J.\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0019\u001a\u00020\u0013J\u0016\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0012\u0010\u001f\u001a\u00020\u000f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0004J\u0014\u0010\"\u001a\u00020\u000f2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0005H\u0004J\b\u0010$\u001a\u00020\u000fH\u0004J\u0010\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u0005H\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0084\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r\u00a8\u0006\'"}, d2 = {"Lcom/jieli/otasdk/ui/base/BaseActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "loadingDialog", "Lcom/jieli/otasdk/ui/dialog/LoadingDialog;", "getLoadingDialog", "()Lcom/jieli/otasdk/ui/dialog/LoadingDialog;", "setLoadingDialog", "(Lcom/jieli/otasdk/ui/dialog/LoadingDialog;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "isValidActivity", "", "replaceFragment", "containerId", "", "fragmentName", "bundle", "isReplace", "switchPopupWindow", "context", "Landroid/app/Activity;", "it", "Landroid/view/View;", "removeFragment", "fragment", "Landroidx/fragment/app/Fragment;", "showLoading", "content", "dismissLoading", "showTips", "tips", "PBOTA_V1.2_1_release"})
public abstract class BaseActivity extends androidx.appcompat.app.AppCompatActivity {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String TAG = null;
    @org.jetbrains.annotations.Nullable()
    private com.jieli.otasdk.ui.dialog.LoadingDialog loadingDialog;
    
    public BaseActivity() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    protected final java.lang.String getTAG() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    protected final com.jieli.otasdk.ui.dialog.LoadingDialog getLoadingDialog() {
        return null;
    }
    
    protected final void setLoadingDialog(@org.jetbrains.annotations.Nullable()
    com.jieli.otasdk.ui.dialog.LoadingDialog p0) {
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    public final boolean isValidActivity() {
        return false;
    }
    
    public final void replaceFragment(int containerId, @org.jetbrains.annotations.Nullable()
    java.lang.String fragmentName, @org.jetbrains.annotations.Nullable()
    android.os.Bundle bundle, boolean isReplace) {
    }
    
    /**
     * 切换到单设备升级
     */
    public final void switchPopupWindow(@org.jetbrains.annotations.NotNull()
    android.app.Activity context, @org.jetbrains.annotations.NotNull()
    android.view.View it) {
    }
    
    protected final void removeFragment(@org.jetbrains.annotations.Nullable()
    androidx.fragment.app.Fragment fragment) {
    }
    
    protected final void showLoading(@org.jetbrains.annotations.Nullable()
    java.lang.String content) {
    }
    
    protected final void dismissLoading() {
    }
    
    protected final void showTips(@org.jetbrains.annotations.NotNull()
    java.lang.String tips) {
    }
}
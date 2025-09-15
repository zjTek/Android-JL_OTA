package com.jieli.otasdk.ui.base;

/**
 * @author zqjasonZhong
 * @since 2025/1/13
 * @email zhongzhuocheng@zh-jieli.com
 * @desc Fragment基类
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001a\u001a\u00020\u0012H\u0016J.\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010!\u001a\u00020\"J\u0014\u0010%\u001a\u00020\u00122\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0005H\u0004J\b\u0010\'\u001a\u00020\u0012H\u0004J\u0010\u0010(\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u0005H\u0004J\b\u0010)\u001a\u00020\u0012H\u0004J\b\u0010*\u001a\u00020\u0012H\u0004J\u0010\u0010+\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u0005H\u0004J$\u0010-\u001a\u00020\u00122\b\b\u0002\u0010.\u001a\u00020/2\u0010\b\u0002\u00100\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u000101H\u0004J$\u00102\u001a\u00020\u00122\b\b\u0002\u0010.\u001a\u00020/2\u0010\b\u0002\u00100\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u000101H\u0004J,\u00103\u001a\u00020\u00122\u0006\u00104\u001a\u00020\u001d2\b\b\u0002\u0010.\u001a\u00020/2\u0010\b\u0002\u00100\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u000101H\u0002R\u0010\u0010\u0004\u001a\u00020\u00058\u0004X\u0085\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R7\u0010\f\u001a\u001f\u0012\u0013\u0012\u00110\u000e\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010#\u001a\u00020\"8DX\u0084\u0004\u00a2\u0006\u0006\u001a\u0004\b#\u0010$\u00a8\u00065"}, d2 = {"Lcom/jieli/otasdk/ui/base/BaseFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "TAG", "", "backJob", "Lkotlinx/coroutines/Job;", "loadingDialog", "Lcom/jieli/otasdk/ui/dialog/LoadingDialog;", "permissionTipsDialog", "Lcom/jieli/otasdk/ui/dialog/PermissionTipsDialog;", "permissionHandler", "Lkotlin/Function1;", "Landroidx/activity/result/ActivityResult;", "Lkotlin/ParameterName;", "name", "result", "", "getPermissionHandler", "()Lkotlin/jvm/functions/Function1;", "setPermissionHandler", "(Lkotlin/jvm/functions/Function1;)V", "grantPermissionsLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "onDestroyView", "replaceFragment", "containerId", "", "fragmentName", "bundle", "Landroid/os/Bundle;", "isReplace", "", "isFragmentValid", "()Z", "showLoading", "content", "dismissLoading", "showPermissionTipsDialog", "dismissPermissionTipsDialog", "goToAppDetailsSettings", "showTips", "tips", "back", "delay", "", "handler", "Lkotlin/Function0;", "finish", "exit", "op", "PBOTA_V1.2_1_release"})
public class BaseFragment extends androidx.fragment.app.Fragment {
    @kotlin.jvm.JvmField()
    @org.jetbrains.annotations.NotNull()
    protected final java.lang.String TAG = null;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job backJob;
    @org.jetbrains.annotations.Nullable()
    private com.jieli.otasdk.ui.dialog.LoadingDialog loadingDialog;
    @org.jetbrains.annotations.Nullable()
    private com.jieli.otasdk.ui.dialog.PermissionTipsDialog permissionTipsDialog;
    @org.jetbrains.annotations.Nullable()
    private kotlin.jvm.functions.Function1<? super androidx.activity.result.ActivityResult, kotlin.Unit> permissionHandler;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<android.content.Intent> grantPermissionsLauncher = null;
    
    public BaseFragment() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final kotlin.jvm.functions.Function1<androidx.activity.result.ActivityResult, kotlin.Unit> getPermissionHandler() {
        return null;
    }
    
    public final void setPermissionHandler(@org.jetbrains.annotations.Nullable()
    kotlin.jvm.functions.Function1<? super androidx.activity.result.ActivityResult, kotlin.Unit> p0) {
    }
    
    @java.lang.Override()
    public void onDestroyView() {
    }
    
    /**
     * 替换Fragment
     *
     * @param containerId 控件ID
     * @param fragmentName Fragment路径
     * @param bundle 参数
     * @param isReplace 是否替换
     */
    public final void replaceFragment(int containerId, @org.jetbrains.annotations.Nullable()
    java.lang.String fragmentName, @org.jetbrains.annotations.Nullable()
    android.os.Bundle bundle, boolean isReplace) {
    }
    
    protected final boolean isFragmentValid() {
        return false;
    }
    
    protected final void showLoading(@org.jetbrains.annotations.Nullable()
    java.lang.String content) {
    }
    
    protected final void dismissLoading() {
    }
    
    protected final void showPermissionTipsDialog(@org.jetbrains.annotations.NotNull()
    java.lang.String content) {
    }
    
    protected final void dismissPermissionTipsDialog() {
    }
    
    protected final void goToAppDetailsSettings() {
    }
    
    protected final void showTips(@org.jetbrains.annotations.NotNull()
    java.lang.String tips) {
    }
    
    protected final void back(long delay, @org.jetbrains.annotations.Nullable()
    kotlin.jvm.functions.Function0<kotlin.Unit> handler) {
    }
    
    protected final void finish(long delay, @org.jetbrains.annotations.Nullable()
    kotlin.jvm.functions.Function0<kotlin.Unit> handler) {
    }
    
    private final void exit(int op, long delay, kotlin.jvm.functions.Function0<kotlin.Unit> handler) {
    }
}
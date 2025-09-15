package com.jieli.otasdk.ui.dialog;

/**
 * PermissionTipsDialog
 * @author zqjasonZhong
 * @since 2024/8/12
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 权限申请说明弹窗
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u001a\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u0011H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lcom/jieli/otasdk/ui/dialog/PermissionTipsDialog;", "Lcom/jieli/otasdk/ui/dialog/CommonDialog;", "builder", "Lcom/jieli/otasdk/ui/dialog/PermissionTipsDialog$Builder;", "<init>", "(Lcom/jieli/otasdk/ui/dialog/PermissionTipsDialog$Builder;)V", "binding", "Lcom/jieli/otasdk/databinding/DialogPermissionTipsBinding;", "createView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initUI", "Builder", "PBOTA_V1.2_1_release"})
public final class PermissionTipsDialog extends com.jieli.otasdk.ui.dialog.CommonDialog {
    private com.jieli.otasdk.databinding.DialogPermissionTipsBinding binding;
    
    private PermissionTipsDialog(com.jieli.otasdk.ui.dialog.PermissionTipsDialog.Builder builder) {
        super(null);
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public android.view.View createView(@org.jetbrains.annotations.NotNull()
    android.view.LayoutInflater inflater, @org.jetbrains.annotations.Nullable()
    android.view.ViewGroup container, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
        return null;
    }
    
    @java.lang.Override()
    public void onViewCreated(@org.jetbrains.annotations.NotNull()
    android.view.View view, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void initUI() {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fJ\b\u0010\r\u001a\u00020\u000eH\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u00a8\u0006\u000f"}, d2 = {"Lcom/jieli/otasdk/ui/dialog/PermissionTipsDialog$Builder;", "Lcom/jieli/otasdk/ui/dialog/CommonDialog$Builder;", "<init>", "()V", "tipsStyle", "Lcom/jieli/otasdk/ui/dialog/CommonDialog$TextStyle;", "getTipsStyle", "()Lcom/jieli/otasdk/ui/dialog/CommonDialog$TextStyle;", "setTipsStyle", "(Lcom/jieli/otasdk/ui/dialog/CommonDialog$TextStyle;)V", "tips", "text", "", "build", "Lcom/jieli/otasdk/ui/dialog/PermissionTipsDialog;", "PBOTA_V1.2_1_release"})
    public static final class Builder extends com.jieli.otasdk.ui.dialog.CommonDialog.Builder {
        @org.jetbrains.annotations.Nullable()
        private com.jieli.otasdk.ui.dialog.CommonDialog.TextStyle tipsStyle;
        
        public Builder() {
            super();
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.jieli.otasdk.ui.dialog.CommonDialog.TextStyle getTipsStyle() {
            return null;
        }
        
        public final void setTipsStyle(@org.jetbrains.annotations.Nullable()
        com.jieli.otasdk.ui.dialog.CommonDialog.TextStyle p0) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jieli.otasdk.ui.dialog.PermissionTipsDialog.Builder tips(@org.jetbrains.annotations.NotNull()
        java.lang.String text) {
            return null;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public com.jieli.otasdk.ui.dialog.PermissionTipsDialog build() {
            return null;
        }
    }
}
package com.jieli.otasdk.ui.dialog;

/**
 * @author zqjasonZhong
 * @since 2023/7/4
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 等待框
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u001a\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0006\u0010\u0013\u001a\u00020\u0011R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lcom/jieli/otasdk/ui/dialog/LoadingDialog;", "Lcom/jieli/otasdk/ui/dialog/CommonDialog;", "builder", "Lcom/jieli/otasdk/ui/dialog/LoadingDialog$Builder;", "<init>", "(Lcom/jieli/otasdk/ui/dialog/LoadingDialog$Builder;)V", "binding", "Lcom/jieli/otasdk/databinding/DialogLoadingBinding;", "createView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "updateUI", "Builder", "PBOTA_V1.2_1_release"})
public final class LoadingDialog extends com.jieli.otasdk.ui.dialog.CommonDialog {
    private com.jieli.otasdk.databinding.DialogLoadingBinding binding;
    
    private LoadingDialog(com.jieli.otasdk.ui.dialog.LoadingDialog.Builder builder) {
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
    
    public final void updateUI() {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014\u00a8\u0006\u0019"}, d2 = {"Lcom/jieli/otasdk/ui/dialog/LoadingDialog$Builder;", "Lcom/jieli/otasdk/ui/dialog/CommonDialog$Builder;", "<init>", "()V", "isChangeWidth", "", "()Z", "setChangeWidth", "(Z)V", "loadingColor", "", "getLoadingColor", "()I", "setLoadingColor", "(I)V", "textStyle", "Lcom/jieli/otasdk/ui/dialog/CommonDialog$TextStyle;", "getTextStyle", "()Lcom/jieli/otasdk/ui/dialog/CommonDialog$TextStyle;", "setTextStyle", "(Lcom/jieli/otasdk/ui/dialog/CommonDialog$TextStyle;)V", "text", "", "build", "Lcom/jieli/otasdk/ui/dialog/LoadingDialog;", "PBOTA_V1.2_1_release"})
    public static final class Builder extends com.jieli.otasdk.ui.dialog.CommonDialog.Builder {
        private boolean isChangeWidth = false;
        private int loadingColor = 0;
        @org.jetbrains.annotations.Nullable()
        private com.jieli.otasdk.ui.dialog.CommonDialog.TextStyle textStyle;
        
        public Builder() {
            super();
        }
        
        public final boolean isChangeWidth() {
            return false;
        }
        
        public final void setChangeWidth(boolean p0) {
        }
        
        public final int getLoadingColor() {
            return 0;
        }
        
        public final void setLoadingColor(int p0) {
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.jieli.otasdk.ui.dialog.CommonDialog.TextStyle getTextStyle() {
            return null;
        }
        
        public final void setTextStyle(@org.jetbrains.annotations.Nullable()
        com.jieli.otasdk.ui.dialog.CommonDialog.TextStyle p0) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jieli.otasdk.ui.dialog.LoadingDialog.Builder text(@org.jetbrains.annotations.NotNull()
        java.lang.String text) {
            return null;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public com.jieli.otasdk.ui.dialog.LoadingDialog build() {
            return null;
        }
    }
}
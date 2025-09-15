package com.jieli.otasdk.ui.dialog;

/**
 * @ClassName: DialogFileTransfer
 * @Description: 文件传输弹窗
 * @Author: ZhangHuanMing
 * @CreateDate: 2022/10/14 10:31
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u001a\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u0011H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lcom/jieli/otasdk/ui/dialog/DialogFileTransfer;", "Lcom/jieli/otasdk/ui/dialog/CommonDialog;", "builder", "Lcom/jieli/otasdk/ui/dialog/DialogFileTransfer$Builder;", "<init>", "(Lcom/jieli/otasdk/ui/dialog/DialogFileTransfer$Builder;)V", "binding", "Lcom/jieli/otasdk/databinding/FragmentDialogFileTransferBinding;", "createView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initUI", "Builder", "OnClickCallback", "PBOTA_V1.2_1_release"})
public final class DialogFileTransfer extends com.jieli.otasdk.ui.dialog.CommonDialog {
    private com.jieli.otasdk.databinding.FragmentDialogFileTransferBinding binding;
    
    private DialogFileTransfer(com.jieli.otasdk.ui.dialog.DialogFileTransfer.Builder builder) {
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
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0005J\u0010\u0010\n\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\tJ\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\t@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0010"}, d2 = {"Lcom/jieli/otasdk/ui/dialog/DialogFileTransfer$Builder;", "Lcom/jieli/otasdk/ui/dialog/CommonDialog$Builder;", "<init>", "()V", "value", "", "httpUrl", "getHttpUrl", "()Ljava/lang/String;", "Lcom/jieli/otasdk/ui/dialog/DialogFileTransfer$OnClickCallback;", "callback", "getCallback", "()Lcom/jieli/otasdk/ui/dialog/DialogFileTransfer$OnClickCallback;", "url", "build", "Lcom/jieli/otasdk/ui/dialog/DialogFileTransfer;", "PBOTA_V1.2_1_release"})
    public static final class Builder extends com.jieli.otasdk.ui.dialog.CommonDialog.Builder {
        @org.jetbrains.annotations.NotNull()
        private java.lang.String httpUrl = "";
        @org.jetbrains.annotations.Nullable()
        private com.jieli.otasdk.ui.dialog.DialogFileTransfer.OnClickCallback callback;
        
        public Builder() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getHttpUrl() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.jieli.otasdk.ui.dialog.DialogFileTransfer.OnClickCallback getCallback() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jieli.otasdk.ui.dialog.DialogFileTransfer.Builder url(@org.jetbrains.annotations.NotNull()
        java.lang.String url) {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jieli.otasdk.ui.dialog.DialogFileTransfer.Builder callback(@org.jetbrains.annotations.Nullable()
        com.jieli.otasdk.ui.dialog.DialogFileTransfer.OnClickCallback callback) {
            return null;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public com.jieli.otasdk.ui.dialog.DialogFileTransfer build() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&\u00a8\u0006\t\u00c0\u0006\u0003"}, d2 = {"Lcom/jieli/otasdk/ui/dialog/DialogFileTransfer$OnClickCallback;", "", "onClose", "", "dialog", "Lcom/jieli/otasdk/ui/dialog/CommonDialog;", "onCopyAddress", "uri", "", "PBOTA_V1.2_1_release"})
    public static abstract interface OnClickCallback {
        
        public abstract void onClose(@org.jetbrains.annotations.NotNull()
        com.jieli.otasdk.ui.dialog.CommonDialog dialog);
        
        public abstract void onCopyAddress(@org.jetbrains.annotations.NotNull()
        com.jieli.otasdk.ui.dialog.CommonDialog dialog, @org.jetbrains.annotations.NotNull()
        java.lang.String uri);
    }
}
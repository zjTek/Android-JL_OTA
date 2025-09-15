package com.jieli.otasdk.ui.dialog;

/**
 * @author zqjasonZhong
 * @since 2025/1/13
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 通用对话框
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u001a\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u0011H\u0003J\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2 = {"Lcom/jieli/otasdk/ui/dialog/DialogInputText;", "Lcom/jieli/otasdk/ui/dialog/CommonDialog;", "builder", "Lcom/jieli/otasdk/ui/dialog/DialogInputText$Builder;", "<init>", "(Lcom/jieli/otasdk/ui/dialog/DialogInputText$Builder;)V", "binding", "Lcom/jieli/otasdk/databinding/FragmentDialogInputTextBinding;", "createView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initUI", "getResult", "", "Builder", "PBOTA_V1.2_1_release"})
public final class DialogInputText extends com.jieli.otasdk.ui.dialog.CommonDialog {
    private com.jieli.otasdk.databinding.FragmentDialogInputTextBinding binding;
    
    private DialogInputText(com.jieli.otasdk.ui.dialog.DialogInputText.Builder builder) {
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
    
    @android.annotation.SuppressLint(value = {"SetTextI18n"})
    private final void initUI() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getResult() {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001eJ\"\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020\u0017J0\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010$\u001a\u00020\u00172\b\b\u0002\u0010 \u001a\u00020!2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&J0\u0010\'\u001a\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010$\u001a\u00020\u00172\b\b\u0002\u0010 \u001a\u00020!2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010(\u001a\u00020)H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000eX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b\u00a8\u0006*"}, d2 = {"Lcom/jieli/otasdk/ui/dialog/DialogInputText$Builder;", "Lcom/jieli/otasdk/ui/dialog/CommonDialog$Builder;", "<init>", "()V", "titleStyle", "Lcom/jieli/otasdk/ui/dialog/CommonDialog$TextStyle;", "getTitleStyle", "()Lcom/jieli/otasdk/ui/dialog/CommonDialog$TextStyle;", "setTitleStyle", "(Lcom/jieli/otasdk/ui/dialog/CommonDialog$TextStyle;)V", "contentStyle", "getContentStyle", "setContentStyle", "cancelBtnStyle", "Lcom/jieli/otasdk/ui/dialog/CommonDialog$ButtonStyle;", "getCancelBtnStyle", "()Lcom/jieli/otasdk/ui/dialog/CommonDialog$ButtonStyle;", "setCancelBtnStyle", "(Lcom/jieli/otasdk/ui/dialog/CommonDialog$ButtonStyle;)V", "sureBtnStyle", "getSureBtnStyle", "setSureBtnStyle", "inputType", "", "getInputType", "()I", "setInputType", "(I)V", "title", "text", "", "content", "isBold", "", "topDrawableRes", "cancelBtn", "color", "listener", "Lcom/jieli/otasdk/ui/dialog/CommonDialog$OnViewClick;", "confirmBtn", "build", "Lcom/jieli/otasdk/ui/dialog/DialogInputText;", "PBOTA_V1.2_1_release"})
    public static final class Builder extends com.jieli.otasdk.ui.dialog.CommonDialog.Builder {
        @org.jetbrains.annotations.Nullable()
        private com.jieli.otasdk.ui.dialog.CommonDialog.TextStyle titleStyle;
        @org.jetbrains.annotations.Nullable()
        private com.jieli.otasdk.ui.dialog.CommonDialog.TextStyle contentStyle;
        @org.jetbrains.annotations.Nullable()
        private com.jieli.otasdk.ui.dialog.CommonDialog.ButtonStyle cancelBtnStyle;
        @org.jetbrains.annotations.Nullable()
        private com.jieli.otasdk.ui.dialog.CommonDialog.ButtonStyle sureBtnStyle;
        private int inputType = android.text.InputType.TYPE_CLASS_TEXT;
        
        public Builder() {
            super();
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.jieli.otasdk.ui.dialog.CommonDialog.TextStyle getTitleStyle() {
            return null;
        }
        
        public final void setTitleStyle(@org.jetbrains.annotations.Nullable()
        com.jieli.otasdk.ui.dialog.CommonDialog.TextStyle p0) {
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.jieli.otasdk.ui.dialog.CommonDialog.TextStyle getContentStyle() {
            return null;
        }
        
        public final void setContentStyle(@org.jetbrains.annotations.Nullable()
        com.jieli.otasdk.ui.dialog.CommonDialog.TextStyle p0) {
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.jieli.otasdk.ui.dialog.CommonDialog.ButtonStyle getCancelBtnStyle() {
            return null;
        }
        
        public final void setCancelBtnStyle(@org.jetbrains.annotations.Nullable()
        com.jieli.otasdk.ui.dialog.CommonDialog.ButtonStyle p0) {
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.jieli.otasdk.ui.dialog.CommonDialog.ButtonStyle getSureBtnStyle() {
            return null;
        }
        
        public final void setSureBtnStyle(@org.jetbrains.annotations.Nullable()
        com.jieli.otasdk.ui.dialog.CommonDialog.ButtonStyle p0) {
        }
        
        public final int getInputType() {
            return 0;
        }
        
        public final void setInputType(int p0) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jieli.otasdk.ui.dialog.DialogInputText.Builder title(@org.jetbrains.annotations.NotNull()
        java.lang.String text) {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jieli.otasdk.ui.dialog.DialogInputText.Builder content(@org.jetbrains.annotations.NotNull()
        java.lang.String text, boolean isBold, int topDrawableRes) {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jieli.otasdk.ui.dialog.DialogInputText.Builder cancelBtn(@org.jetbrains.annotations.NotNull()
        java.lang.String text, int color, boolean isBold, @org.jetbrains.annotations.Nullable()
        com.jieli.otasdk.ui.dialog.CommonDialog.OnViewClick listener) {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jieli.otasdk.ui.dialog.DialogInputText.Builder confirmBtn(@org.jetbrains.annotations.NotNull()
        java.lang.String text, int color, boolean isBold, @org.jetbrains.annotations.Nullable()
        com.jieli.otasdk.ui.dialog.CommonDialog.OnViewClick listener) {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jieli.otasdk.ui.dialog.DialogInputText.Builder inputType(int inputType) {
            return null;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public com.jieli.otasdk.ui.dialog.DialogInputText build() {
            return null;
        }
    }
}
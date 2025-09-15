package com.jieli.otasdk.ui.dialog;

/**
 * @author zqjasonZhong
 * @since 2023/5/25
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 通用对话框
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001:\u0004\u0015\u0016\u0017\u0018B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0017J&\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J$\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0019"}, d2 = {"Lcom/jieli/otasdk/ui/dialog/CommonDialog;", "Lcom/jieli/otasdk/ui/base/BaseDialogFragment;", "builder", "Lcom/jieli/otasdk/ui/dialog/CommonDialog$Builder;", "<init>", "(Lcom/jieli/otasdk/ui/dialog/CommonDialog$Builder;)V", "getBuilder", "()Lcom/jieli/otasdk/ui/dialog/CommonDialog$Builder;", "onStart", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "createView", "TextStyle", "OnViewClick", "ButtonStyle", "Builder", "PBOTA_V1.2_1_release"})
public abstract class CommonDialog extends com.jieli.otasdk.ui.base.BaseDialogFragment {
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.otasdk.ui.dialog.CommonDialog.Builder builder = null;
    
    public CommonDialog(@org.jetbrains.annotations.NotNull()
    com.jieli.otasdk.ui.dialog.CommonDialog.Builder builder) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jieli.otasdk.ui.dialog.CommonDialog.Builder getBuilder() {
        return null;
    }
    
    @java.lang.Override()
    @android.annotation.SuppressLint(value = {"ResourceAsColor"})
    public void onStart() {
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public android.view.View onCreateView(@org.jetbrains.annotations.NotNull()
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
    
    @org.jetbrains.annotations.NotNull()
    public abstract android.view.View createView(@org.jetbrains.annotations.NotNull()
    android.view.LayoutInflater inflater, @org.jetbrains.annotations.Nullable()
    android.view.ViewGroup container, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState);
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010%\u001a\u00020&H&J\b\u0010\'\u001a\u00020(H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001e\u0010\"\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010\u000f\u00a8\u0006)"}, d2 = {"Lcom/jieli/otasdk/ui/dialog/CommonDialog$Builder;", "", "<init>", "()V", "gravity", "", "getGravity", "()I", "setGravity", "(I)V", "widthRate", "", "getWidthRate", "()F", "setWidthRate", "(F)V", "heightRate", "getHeightRate", "setHeightRate", "cancelable", "", "getCancelable", "()Z", "setCancelable", "(Z)V", "x", "getX", "setX", "y", "getY", "setY", "backgroundColor", "getBackgroundColor", "setBackgroundColor", "dimAmount", "getDimAmount", "setDimAmount", "build", "Lcom/jieli/otasdk/ui/dialog/CommonDialog;", "toString", "", "PBOTA_V1.2_1_release"})
    public static abstract class Builder {
        private int gravity = android.view.Gravity.CENTER;
        @androidx.annotation.FloatRange(from = 0.0, to = 1.0)
        private float widthRate = 0.9F;
        @androidx.annotation.FloatRange(from = 0.0, to = 1.0)
        private float heightRate = 0.0F;
        private boolean cancelable = true;
        private int x = 0;
        private int y = 0;
        private int backgroundColor = 0;
        @androidx.annotation.FloatRange(from = 0.0, to = 1.0)
        private float dimAmount = 0.5F;
        
        public Builder() {
            super();
        }
        
        public final int getGravity() {
            return 0;
        }
        
        public final void setGravity(int p0) {
        }
        
        public final float getWidthRate() {
            return 0.0F;
        }
        
        public final void setWidthRate(float p0) {
        }
        
        public final float getHeightRate() {
            return 0.0F;
        }
        
        public final void setHeightRate(float p0) {
        }
        
        public final boolean getCancelable() {
            return false;
        }
        
        public final void setCancelable(boolean p0) {
        }
        
        public final int getX() {
            return 0;
        }
        
        public final void setX(int p0) {
        }
        
        public final int getY() {
            return 0;
        }
        
        public final void setY(int p0) {
        }
        
        public final int getBackgroundColor() {
            return 0;
        }
        
        public final void setBackgroundColor(int p0) {
        }
        
        public final float getDimAmount() {
            return 0.0F;
        }
        
        public final void setDimAmount(float p0) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public abstract com.jieli.otasdk.ui.dialog.CommonDialog build();
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u00a2\u0006\u0004\b\r\u0010\u000e\u00a8\u0006\u000f"}, d2 = {"Lcom/jieli/otasdk/ui/dialog/CommonDialog$ButtonStyle;", "Lcom/jieli/otasdk/ui/dialog/CommonDialog$TextStyle;", "text", "", "color", "", "size", "isBold", "", "gravity", "onClick", "Lcom/jieli/otasdk/ui/dialog/CommonDialog$OnViewClick;", "topDrawableRes", "<init>", "(Ljava/lang/String;IIZILcom/jieli/otasdk/ui/dialog/CommonDialog$OnViewClick;I)V", "PBOTA_V1.2_1_release"})
    public static final class ButtonStyle extends com.jieli.otasdk.ui.dialog.CommonDialog.TextStyle {
        
        public ButtonStyle(@org.jetbrains.annotations.NotNull()
        java.lang.String text, int color, int size, boolean isBold, int gravity, @org.jetbrains.annotations.Nullable()
        com.jieli.otasdk.ui.dialog.CommonDialog.OnViewClick onClick, int topDrawableRes) {
            super(null, 0, 0, false, 0, null, 0);
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00e6\u0080\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&\u00a8\u0006\b\u00c0\u0006\u0003"}, d2 = {"Lcom/jieli/otasdk/ui/dialog/CommonDialog$OnViewClick;", "", "onClick", "", "dialog", "Lcom/jieli/otasdk/ui/dialog/CommonDialog;", "view", "Landroid/view/View;", "PBOTA_V1.2_1_release"})
    public static abstract interface OnViewClick {
        
        public abstract void onClick(@org.jetbrains.annotations.NotNull()
        com.jieli.otasdk.ui.dialog.CommonDialog dialog, @org.jetbrains.annotations.NotNull()
        android.view.View view);
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0016\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u00a2\u0006\u0004\b\r\u0010\u000eJ\b\u0010$\u001a\u00020\u0003H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0014\"\u0004\b\u001d\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\f\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0014\"\u0004\b#\u0010\u0016\u00a8\u0006%"}, d2 = {"Lcom/jieli/otasdk/ui/dialog/CommonDialog$TextStyle;", "", "text", "", "color", "", "size", "isBold", "", "gravity", "onClick", "Lcom/jieli/otasdk/ui/dialog/CommonDialog$OnViewClick;", "topDrawableRes", "<init>", "(Ljava/lang/String;IIZILcom/jieli/otasdk/ui/dialog/CommonDialog$OnViewClick;I)V", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "getColor", "()I", "setColor", "(I)V", "getSize", "setSize", "()Z", "setBold", "(Z)V", "getGravity", "setGravity", "getOnClick", "()Lcom/jieli/otasdk/ui/dialog/CommonDialog$OnViewClick;", "setOnClick", "(Lcom/jieli/otasdk/ui/dialog/CommonDialog$OnViewClick;)V", "getTopDrawableRes", "setTopDrawableRes", "toString", "PBOTA_V1.2_1_release"})
    public static class TextStyle {
        @org.jetbrains.annotations.NotNull()
        private java.lang.String text;
        private int color;
        private int size;
        private boolean isBold;
        private int gravity;
        @org.jetbrains.annotations.Nullable()
        private com.jieli.otasdk.ui.dialog.CommonDialog.OnViewClick onClick;
        private int topDrawableRes;
        
        public TextStyle(@org.jetbrains.annotations.NotNull()
        java.lang.String text, int color, int size, boolean isBold, int gravity, @org.jetbrains.annotations.Nullable()
        com.jieli.otasdk.ui.dialog.CommonDialog.OnViewClick onClick, int topDrawableRes) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getText() {
            return null;
        }
        
        public final void setText(@org.jetbrains.annotations.NotNull()
        java.lang.String p0) {
        }
        
        public final int getColor() {
            return 0;
        }
        
        public final void setColor(int p0) {
        }
        
        public final int getSize() {
            return 0;
        }
        
        public final void setSize(int p0) {
        }
        
        public final boolean isBold() {
            return false;
        }
        
        public final void setBold(boolean p0) {
        }
        
        public final int getGravity() {
            return 0;
        }
        
        public final void setGravity(int p0) {
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.jieli.otasdk.ui.dialog.CommonDialog.OnViewClick getOnClick() {
            return null;
        }
        
        public final void setOnClick(@org.jetbrains.annotations.Nullable()
        com.jieli.otasdk.ui.dialog.CommonDialog.OnViewClick p0) {
        }
        
        public final int getTopDrawableRes() {
            return 0;
        }
        
        public final void setTopDrawableRes(int p0) {
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
}
package com.jieli.otasdk.ui.dialog;

/**
 * @ClassName: DialogSeekBar
 * @Description: 滑动条弹窗
 * @Author: ZhangHuanMing
 * @CreateDate: 2022/10/21 10:19
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u00162\u00020\u0001:\u0003\u0016\u0017\u0018B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u001a\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u00020\u0011H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2 = {"Lcom/jieli/otasdk/ui/dialog/DialogSeekBar;", "Lcom/jieli/otasdk/ui/dialog/CommonDialog;", "builder", "Lcom/jieli/otasdk/ui/dialog/DialogSeekBar$Builder;", "<init>", "(Lcom/jieli/otasdk/ui/dialog/DialogSeekBar$Builder;)V", "binding", "Lcom/jieli/otasdk/databinding/FragmentDialogSeekBarBinding;", "createView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "getProgress", "", "initUI", "Companion", "ProgressStyle", "Builder", "PBOTA_V1.2_1_release"})
public final class DialogSeekBar extends com.jieli.otasdk.ui.dialog.CommonDialog {
    public static final int MAX = 512;
    public static final int MIN = 23;
    private com.jieli.otasdk.databinding.FragmentDialogSeekBarBinding binding;
    @org.jetbrains.annotations.NotNull()
    public static final com.jieli.otasdk.ui.dialog.DialogSeekBar.Companion Companion = null;
    
    private DialogSeekBar(com.jieli.otasdk.ui.dialog.DialogSeekBar.Builder builder) {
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
    
    public final int getProgress() {
        return 0;
    }
    
    private final void initUI() {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001bJ0\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"J0\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"J\"\u0010$\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\u001e2\b\b\u0002\u0010%\u001a\u00020\u001e2\b\b\u0002\u0010&\u001a\u00020\u001eJ\b\u0010\'\u001a\u00020(H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018\u00a8\u0006)"}, d2 = {"Lcom/jieli/otasdk/ui/dialog/DialogSeekBar$Builder;", "Lcom/jieli/otasdk/ui/dialog/CommonDialog$Builder;", "<init>", "()V", "titleStyle", "Lcom/jieli/otasdk/ui/dialog/CommonDialog$TextStyle;", "getTitleStyle", "()Lcom/jieli/otasdk/ui/dialog/CommonDialog$TextStyle;", "setTitleStyle", "(Lcom/jieli/otasdk/ui/dialog/CommonDialog$TextStyle;)V", "cancelBtnStyle", "Lcom/jieli/otasdk/ui/dialog/CommonDialog$ButtonStyle;", "getCancelBtnStyle", "()Lcom/jieli/otasdk/ui/dialog/CommonDialog$ButtonStyle;", "setCancelBtnStyle", "(Lcom/jieli/otasdk/ui/dialog/CommonDialog$ButtonStyle;)V", "sureBtnStyle", "getSureBtnStyle", "setSureBtnStyle", "progressStyle", "Lcom/jieli/otasdk/ui/dialog/DialogSeekBar$ProgressStyle;", "getProgressStyle", "()Lcom/jieli/otasdk/ui/dialog/DialogSeekBar$ProgressStyle;", "setProgressStyle", "(Lcom/jieli/otasdk/ui/dialog/DialogSeekBar$ProgressStyle;)V", "title", "text", "", "cancelBtn", "color", "", "isBold", "", "listener", "Lcom/jieli/otasdk/ui/dialog/CommonDialog$OnViewClick;", "confirmBtn", "progress", "min", "max", "build", "Lcom/jieli/otasdk/ui/dialog/DialogSeekBar;", "PBOTA_V1.2_1_release"})
    public static final class Builder extends com.jieli.otasdk.ui.dialog.CommonDialog.Builder {
        @org.jetbrains.annotations.Nullable()
        private com.jieli.otasdk.ui.dialog.CommonDialog.TextStyle titleStyle;
        @org.jetbrains.annotations.Nullable()
        private com.jieli.otasdk.ui.dialog.CommonDialog.ButtonStyle cancelBtnStyle;
        @org.jetbrains.annotations.Nullable()
        private com.jieli.otasdk.ui.dialog.CommonDialog.ButtonStyle sureBtnStyle;
        @org.jetbrains.annotations.NotNull()
        private com.jieli.otasdk.ui.dialog.DialogSeekBar.ProgressStyle progressStyle;
        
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
        
        @org.jetbrains.annotations.NotNull()
        public final com.jieli.otasdk.ui.dialog.DialogSeekBar.ProgressStyle getProgressStyle() {
            return null;
        }
        
        public final void setProgressStyle(@org.jetbrains.annotations.NotNull()
        com.jieli.otasdk.ui.dialog.DialogSeekBar.ProgressStyle p0) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jieli.otasdk.ui.dialog.DialogSeekBar.Builder title(@org.jetbrains.annotations.NotNull()
        java.lang.String text) {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jieli.otasdk.ui.dialog.DialogSeekBar.Builder cancelBtn(@org.jetbrains.annotations.NotNull()
        java.lang.String text, int color, boolean isBold, @org.jetbrains.annotations.Nullable()
        com.jieli.otasdk.ui.dialog.CommonDialog.OnViewClick listener) {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jieli.otasdk.ui.dialog.DialogSeekBar.Builder confirmBtn(@org.jetbrains.annotations.NotNull()
        java.lang.String text, int color, boolean isBold, @org.jetbrains.annotations.Nullable()
        com.jieli.otasdk.ui.dialog.CommonDialog.OnViewClick listener) {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jieli.otasdk.ui.dialog.DialogSeekBar.Builder progress(int progress, int min, int max) {
            return null;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public com.jieli.otasdk.ui.dialog.DialogSeekBar build() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2 = {"Lcom/jieli/otasdk/ui/dialog/DialogSeekBar$Companion;", "", "<init>", "()V", "MAX", "", "MIN", "PBOTA_V1.2_1_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b\u00a8\u0006\u001a"}, d2 = {"Lcom/jieli/otasdk/ui/dialog/DialogSeekBar$ProgressStyle;", "", "progress", "", "max", "min", "<init>", "(III)V", "getProgress", "()I", "setProgress", "(I)V", "getMax", "setMax", "getMin", "setMin", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "PBOTA_V1.2_1_release"})
    public static final class ProgressStyle {
        private int progress;
        private int max;
        private int min;
        
        public ProgressStyle(int progress, int max, int min) {
            super();
        }
        
        public final int getProgress() {
            return 0;
        }
        
        public final void setProgress(int p0) {
        }
        
        public final int getMax() {
            return 0;
        }
        
        public final void setMax(int p0) {
        }
        
        public final int getMin() {
            return 0;
        }
        
        public final void setMin(int p0) {
        }
        
        public ProgressStyle() {
            super();
        }
        
        public final int component1() {
            return 0;
        }
        
        public final int component2() {
            return 0;
        }
        
        public final int component3() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jieli.otasdk.ui.dialog.DialogSeekBar.ProgressStyle copy(int progress, int max, int min) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
}
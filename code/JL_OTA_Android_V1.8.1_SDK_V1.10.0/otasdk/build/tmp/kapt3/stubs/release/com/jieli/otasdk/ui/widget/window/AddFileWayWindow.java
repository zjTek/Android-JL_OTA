package com.jieli.otasdk.ui.widget.window;

/**
 * SelectFileWayWindow
 *
 * @author zqjasonZhong
 * @since 2025/1/14
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 添加文件方式浮窗
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0002\u0011\u0012B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2 = {"Lcom/jieli/otasdk/ui/widget/window/AddFileWayWindow;", "", "context", "Landroid/content/Context;", "callback", "Lcom/jieli/otasdk/ui/widget/window/AddFileWayWindow$OnOperationCallback;", "<init>", "(Landroid/content/Context;Lcom/jieli/otasdk/ui/widget/window/AddFileWayWindow$OnOperationCallback;)V", "popupWindow", "Landroid/widget/PopupWindow;", "binding", "Lcom/jieli/otasdk/databinding/DialogAddFileOperationBinding;", "show", "", "parent", "Landroid/view/View;", "initUI", "Companion", "OnOperationCallback", "PBOTA_V1.2_1_release"})
public final class AddFileWayWindow {
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.otasdk.ui.widget.window.AddFileWayWindow.OnOperationCallback callback = null;
    
    /**
     * 选择本地文件
     */
    public static final int OP_SELECT_LOCAL_FILE = 1;
    
    /**
     * 选择网络文件
     */
    public static final int OP_SELECT_WEB_FILE = 2;
    
    /**
     * 选择扫描二维码
     */
    public static final int OP_SCAN_QR_CODE = 3;
    @org.jetbrains.annotations.NotNull()
    private final android.widget.PopupWindow popupWindow = null;
    @org.jetbrains.annotations.Nullable()
    private com.jieli.otasdk.databinding.DialogAddFileOperationBinding binding;
    @org.jetbrains.annotations.NotNull()
    public static final com.jieli.otasdk.ui.widget.window.AddFileWayWindow.Companion Companion = null;
    
    public AddFileWayWindow(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.jieli.otasdk.ui.widget.window.AddFileWayWindow.OnOperationCallback callback) {
        super();
    }
    
    public final void show(@org.jetbrains.annotations.NotNull()
    android.view.View parent) {
    }
    
    private final void initUI() {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2 = {"Lcom/jieli/otasdk/ui/widget/window/AddFileWayWindow$Companion;", "", "<init>", "()V", "OP_SELECT_LOCAL_FILE", "", "OP_SELECT_WEB_FILE", "OP_SCAN_QR_CODE", "PBOTA_V1.2_1_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u00e6\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&\u00a8\u0006\u0006\u00c0\u0006\u0003"}, d2 = {"Lcom/jieli/otasdk/ui/widget/window/AddFileWayWindow$OnOperationCallback;", "", "onOperation", "", "op", "", "PBOTA_V1.2_1_release"})
    public static abstract interface OnOperationCallback {
        
        public abstract void onOperation(int op);
    }
}
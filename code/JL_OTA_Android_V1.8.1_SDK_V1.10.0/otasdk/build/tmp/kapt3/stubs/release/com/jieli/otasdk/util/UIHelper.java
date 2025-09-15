package com.jieli.otasdk.util;

/**
 * UIHelper
 * @author zqjasonZhong
 * @since 2025/1/13
 * @email zhongzhuocheng@zh-jieli.com
 * @desc UI辅助类
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ0\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010J:\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\f2\b\b\u0002\u0010\u0017\u001a\u00020\f2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u000e\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013JF\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u001c2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u001e\u001a\u00020\f2\b\b\u0002\u0010\u0017\u001a\u00020\f2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u001fJ\u000e\u0010 \u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u001cJ:\u0010!\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\"2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\f2\b\b\u0002\u0010\u0017\u001a\u00020\f2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u001fJ\u000e\u0010#\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\"J\u0018\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u0015H\u0002\u00a8\u0006\'"}, d2 = {"Lcom/jieli/otasdk/util/UIHelper;", "", "<init>", "()V", "showWebFileTransferDialog", "", "context", "Landroid/content/Context;", "manager", "Landroidx/fragment/app/FragmentManager;", "callback", "Landroidx/core/util/Consumer;", "", "showSaveFileDialog", "uri", "Landroid/net/Uri;", "Lcom/jieli/jl_bt_ota/interfaces/IActionCallback;", "updateSettingsSwitchUI", "itemBinding", "Lcom/jieli/otasdk/databinding/ItemSettingsSwitchBinding;", "title", "", "isCheck", "isShowLine", "listener", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "getBooleanValue", "updateSettingsTextUI", "Lcom/jieli/otasdk/databinding/ItemSettingsTextBinding;", "value", "isShowIcon", "Landroid/view/View$OnClickListener;", "getStringValue", "updateSettingsCheckUI", "Lcom/jieli/otasdk/databinding/ItemSettingsCheckBinding;", "getCheckValue", "showTips", "tag", "tips", "PBOTA_V1.2_1_release"})
public final class UIHelper {
    @org.jetbrains.annotations.NotNull()
    public static final com.jieli.otasdk.util.UIHelper INSTANCE = null;
    
    private UIHelper() {
        super();
    }
    
    /**
     * 显示网络文件传输对话框
     *
     * @param context Context 上下文
     * @param manager FragmentManager Fragment管理器
     */
    public final void showWebFileTransferDialog(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    androidx.fragment.app.FragmentManager manager, @org.jetbrains.annotations.NotNull()
    androidx.core.util.Consumer<java.lang.Boolean> callback) {
    }
    
    /**
     * 显示保存文件对话框
     *
     * @param context Context 上下文
     * @param manager FragmentManager Fragment管理器
     * @param uri Uri 文件链接
     */
    public final void showSaveFileDialog(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    androidx.fragment.app.FragmentManager manager, @org.jetbrains.annotations.NotNull()
    android.net.Uri uri, @org.jetbrains.annotations.Nullable()
    com.jieli.jl_bt_ota.interfaces.IActionCallback<java.lang.Boolean> callback) {
    }
    
    public final void updateSettingsSwitchUI(@org.jetbrains.annotations.NotNull()
    com.jieli.otasdk.databinding.ItemSettingsSwitchBinding itemBinding, @org.jetbrains.annotations.Nullable()
    java.lang.String title, boolean isCheck, boolean isShowLine, @org.jetbrains.annotations.Nullable()
    android.widget.CompoundButton.OnCheckedChangeListener listener) {
    }
    
    public final boolean getBooleanValue(@org.jetbrains.annotations.NotNull()
    com.jieli.otasdk.databinding.ItemSettingsSwitchBinding itemBinding) {
        return false;
    }
    
    public final void updateSettingsTextUI(@org.jetbrains.annotations.NotNull()
    com.jieli.otasdk.databinding.ItemSettingsTextBinding itemBinding, @org.jetbrains.annotations.Nullable()
    java.lang.String title, @org.jetbrains.annotations.Nullable()
    java.lang.String value, boolean isShowIcon, boolean isShowLine, @org.jetbrains.annotations.Nullable()
    android.view.View.OnClickListener listener) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getStringValue(@org.jetbrains.annotations.NotNull()
    com.jieli.otasdk.databinding.ItemSettingsTextBinding itemBinding) {
        return null;
    }
    
    public final void updateSettingsCheckUI(@org.jetbrains.annotations.NotNull()
    com.jieli.otasdk.databinding.ItemSettingsCheckBinding itemBinding, @org.jetbrains.annotations.Nullable()
    java.lang.String title, boolean isCheck, boolean isShowLine, @org.jetbrains.annotations.Nullable()
    android.view.View.OnClickListener listener) {
    }
    
    public final boolean getCheckValue(@org.jetbrains.annotations.NotNull()
    com.jieli.otasdk.databinding.ItemSettingsCheckBinding itemBinding) {
        return false;
    }
    
    private final void showTips(java.lang.String tag, java.lang.String tips) {
    }
}
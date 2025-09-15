package com.jieli.otasdk.data.model.setting;

/**
 * @ClassName:      InputTextSettings
 * @Description:     带输入型的设置选项
 * @Author:         ZhangHuanMing
 * @CreateDate:     2022/9/29 15:14
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\u0018\u00002\u00020\u0001BW\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u00a2\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0014\u0010\f\u001a\u00020\rX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010%\u00a8\u0006&"}, d2 = {"Lcom/jieli/otasdk/data/model/setting/InputTextSettings;", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "settingsOpName", "", "settingsSwitchStatus", "", "settingsInputTip", "settingsInputContent", "checkedChangeListener", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "inputClickListener", "Landroid/view/View$OnClickListener;", "itemType", "", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Landroid/widget/CompoundButton$OnCheckedChangeListener;Landroid/view/View$OnClickListener;I)V", "getSettingsOpName", "()Ljava/lang/String;", "setSettingsOpName", "(Ljava/lang/String;)V", "getSettingsSwitchStatus", "()Z", "setSettingsSwitchStatus", "(Z)V", "getSettingsInputTip", "setSettingsInputTip", "getSettingsInputContent", "setSettingsInputContent", "getCheckedChangeListener", "()Landroid/widget/CompoundButton$OnCheckedChangeListener;", "setCheckedChangeListener", "(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V", "getInputClickListener", "()Landroid/view/View$OnClickListener;", "setInputClickListener", "(Landroid/view/View$OnClickListener;)V", "getItemType", "()I", "PBOTA_V1.2_1_release"})
public final class InputTextSettings implements com.chad.library.adapter.base.entity.MultiItemEntity {
    @org.jetbrains.annotations.Nullable()
    private java.lang.String settingsOpName;
    private boolean settingsSwitchStatus;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String settingsInputTip;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String settingsInputContent;
    @org.jetbrains.annotations.Nullable()
    private android.widget.CompoundButton.OnCheckedChangeListener checkedChangeListener;
    @org.jetbrains.annotations.Nullable()
    private android.view.View.OnClickListener inputClickListener;
    private final int itemType = 0;
    
    public InputTextSettings(@org.jetbrains.annotations.Nullable()
    java.lang.String settingsOpName, boolean settingsSwitchStatus, @org.jetbrains.annotations.Nullable()
    java.lang.String settingsInputTip, @org.jetbrains.annotations.Nullable()
    java.lang.String settingsInputContent, @org.jetbrains.annotations.Nullable()
    android.widget.CompoundButton.OnCheckedChangeListener checkedChangeListener, @org.jetbrains.annotations.Nullable()
    android.view.View.OnClickListener inputClickListener, int itemType) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getSettingsOpName() {
        return null;
    }
    
    public final void setSettingsOpName(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
    }
    
    public final boolean getSettingsSwitchStatus() {
        return false;
    }
    
    public final void setSettingsSwitchStatus(boolean p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getSettingsInputTip() {
        return null;
    }
    
    public final void setSettingsInputTip(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getSettingsInputContent() {
        return null;
    }
    
    public final void setSettingsInputContent(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final android.widget.CompoundButton.OnCheckedChangeListener getCheckedChangeListener() {
        return null;
    }
    
    public final void setCheckedChangeListener(@org.jetbrains.annotations.Nullable()
    android.widget.CompoundButton.OnCheckedChangeListener p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final android.view.View.OnClickListener getInputClickListener() {
        return null;
    }
    
    public final void setInputClickListener(@org.jetbrains.annotations.Nullable()
    android.view.View.OnClickListener p0) {
    }
    
    @java.lang.Override()
    public int getItemType() {
        return 0;
    }
    
    public InputTextSettings() {
        super();
    }
}
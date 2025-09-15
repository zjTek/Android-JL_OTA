package com.jieli.otasdk.data.model.setting;

/**
 * @ClassName:      BaseSettings
 * @Description:     基础的设置项
 * @Author:         ZhangHuanMing
 * @CreateDate:     2022/9/29 15:13
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u00a2\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019\u00a8\u0006\u001a"}, d2 = {"Lcom/jieli/otasdk/data/model/setting/BaseSettings;", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "settingsOpName", "", "settingsSwitchStatus", "", "checkedChangeListener", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "itemType", "", "<init>", "(Ljava/lang/String;ZLandroid/widget/CompoundButton$OnCheckedChangeListener;I)V", "getSettingsOpName", "()Ljava/lang/String;", "setSettingsOpName", "(Ljava/lang/String;)V", "getSettingsSwitchStatus", "()Z", "setSettingsSwitchStatus", "(Z)V", "getCheckedChangeListener", "()Landroid/widget/CompoundButton$OnCheckedChangeListener;", "setCheckedChangeListener", "(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V", "getItemType", "()I", "PBOTA_V1.2_1_release"})
public final class BaseSettings implements com.chad.library.adapter.base.entity.MultiItemEntity {
    @org.jetbrains.annotations.Nullable()
    private java.lang.String settingsOpName;
    private boolean settingsSwitchStatus;
    @org.jetbrains.annotations.Nullable()
    private android.widget.CompoundButton.OnCheckedChangeListener checkedChangeListener;
    private final int itemType = 0;
    
    public BaseSettings(@org.jetbrains.annotations.Nullable()
    java.lang.String settingsOpName, boolean settingsSwitchStatus, @org.jetbrains.annotations.Nullable()
    android.widget.CompoundButton.OnCheckedChangeListener checkedChangeListener, int itemType) {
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
    public final android.widget.CompoundButton.OnCheckedChangeListener getCheckedChangeListener() {
        return null;
    }
    
    public final void setCheckedChangeListener(@org.jetbrains.annotations.Nullable()
    android.widget.CompoundButton.OnCheckedChangeListener p0) {
    }
    
    @java.lang.Override()
    public int getItemType() {
        return 0;
    }
    
    public BaseSettings() {
        super();
    }
}
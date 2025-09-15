package com.jieli.otasdk.ui.settings;

/**
 * 配置界面
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J$\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u001a\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u0011H\u0002J\b\u0010\u0014\u001a\u00020\u0011H\u0002J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u001a\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\"\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010#\u001a\u00020\u001eH\u0002J\u0012\u0010$\u001a\u00020\u00112\b\b\u0002\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010%\u001a\u00020\u0011H\u0002J;\u0010&\u001a\u00020\u00112\u0006\u0010\'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\u00192!\u0010)\u001a\u001d\u0012\u0013\u0012\u00110\u001b\u00a2\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\u00110*H\u0002J\b\u0010.\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006/"}, d2 = {"Lcom/jieli/otasdk/ui/settings/SettingsFragment;", "Lcom/jieli/otasdk/ui/base/BaseFragment;", "<init>", "()V", "binding", "Lcom/jieli/otasdk/databinding/FragmentSettingsBinding;", "viewModel", "Lcom/jieli/otasdk/ui/settings/ConfigViewModel;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initUI", "addObserver", "updateSaveBtnUI", "isChange", "", "formatBleMtu", "", "mtu", "", "updateCommonSettings", "cfg", "Lcom/jieli/otasdk/data/model/setting/OtaConfiguration;", "refreshAutoTestUI", "updateCommunicationChannelUI", "isSpp", "refreshUI", "getCurrentOtaConfiguration", "compareOtaConfiguration", "tryToSaveConfiguration", "showInputNumberDialog", "title", "content", "handle", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "value", "updateSetting", "PBOTA_V1.2_1_release"})
public final class SettingsFragment extends com.jieli.otasdk.ui.base.BaseFragment {
    private com.jieli.otasdk.databinding.FragmentSettingsBinding binding;
    private com.jieli.otasdk.ui.settings.ConfigViewModel viewModel;
    
    public SettingsFragment() {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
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
    
    private final void initUI() {
    }
    
    private final void addObserver() {
    }
    
    private final void updateSaveBtnUI(boolean isChange) {
    }
    
    private final java.lang.String formatBleMtu(int mtu) {
        return null;
    }
    
    private final void updateCommonSettings(com.jieli.otasdk.data.model.setting.OtaConfiguration cfg) {
    }
    
    private final void refreshAutoTestUI(com.jieli.otasdk.data.model.setting.OtaConfiguration cfg) {
    }
    
    private final void updateCommunicationChannelUI(boolean isSpp, int mtu) {
    }
    
    private final void refreshUI(com.jieli.otasdk.data.model.setting.OtaConfiguration cfg) {
    }
    
    private final com.jieli.otasdk.data.model.setting.OtaConfiguration getCurrentOtaConfiguration() {
        return null;
    }
    
    private final void compareOtaConfiguration(com.jieli.otasdk.data.model.setting.OtaConfiguration cfg) {
    }
    
    private final void tryToSaveConfiguration() {
    }
    
    private final void showInputNumberDialog(java.lang.String title, java.lang.String content, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> handle) {
    }
    
    private final void updateSetting() {
    }
}
package com.jieli.otasdk_autotest.ui.dialog;

/**
 * OTA进度提示-自动化测试
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\'B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0015\u001a\u00020\u0013H\u0002J\b\u0010\u0016\u001a\u00020\u0013H\u0002J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001bH\u0002J\u0010\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!H\u0002J\u0018\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006("}, d2 = {"Lcom/jieli/otasdk_autotest/ui/dialog/DialogOTAAutoTest;", "Lcom/jieli/otasdk/ui/dialog/CommonDialog;", "builder", "Lcom/jieli/otasdk_autotest/ui/dialog/DialogOTAAutoTest$Builder;", "<init>", "(Lcom/jieli/otasdk_autotest/ui/dialog/DialogOTAAutoTest$Builder;)V", "binding", "Lcom/jieli/otasdk/databinding/FragmentDialogOtaBinding;", "isOTAError", "", "createView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initUI", "addObserver", "formatProgressText", "", "state", "progress", "", "formatTestLoop", "count", "total", "updateOtaState", "otaState", "Lcom/jieli/otasdk/data/model/ota/OTAState;", "updateTestState", "testState", "Lcom/jieli/otasdk_autotest/data/auto/TestState;", "testParam", "Lcom/jieli/otasdk_autotest/data/auto/TestParam;", "Builder", "PBOTA_V1.2_1_release"})
public final class DialogOTAAutoTest extends com.jieli.otasdk.ui.dialog.CommonDialog {
    private com.jieli.otasdk.databinding.FragmentDialogOtaBinding binding;
    private boolean isOTAError = false;
    
    private DialogOTAAutoTest(com.jieli.otasdk_autotest.ui.dialog.DialogOTAAutoTest.Builder builder) {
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
    
    private final void addObserver() {
    }
    
    private final java.lang.String formatProgressText(java.lang.String state, int progress) {
        return null;
    }
    
    private final java.lang.String formatTestLoop(int count, int total) {
        return null;
    }
    
    private final void updateOtaState(com.jieli.otasdk.data.model.ota.OTAState otaState) {
    }
    
    private final void updateTestState(com.jieli.otasdk_autotest.data.auto.TestState testState, com.jieli.otasdk_autotest.data.auto.TestParam testParam) {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\n"}, d2 = {"Lcom/jieli/otasdk_autotest/ui/dialog/DialogOTAAutoTest$Builder;", "Lcom/jieli/otasdk/ui/dialog/CommonDialog$Builder;", "viewModel", "Lcom/jieli/otasdk_autotest/ui/auto_ota/OTAAutoTestViewModel;", "<init>", "(Lcom/jieli/otasdk_autotest/ui/auto_ota/OTAAutoTestViewModel;)V", "getViewModel", "()Lcom/jieli/otasdk_autotest/ui/auto_ota/OTAAutoTestViewModel;", "build", "Lcom/jieli/otasdk_autotest/ui/dialog/DialogOTAAutoTest;", "PBOTA_V1.2_1_release"})
    public static final class Builder extends com.jieli.otasdk.ui.dialog.CommonDialog.Builder {
        @org.jetbrains.annotations.NotNull()
        private final com.jieli.otasdk_autotest.ui.auto_ota.OTAAutoTestViewModel viewModel = null;
        
        public Builder(@org.jetbrains.annotations.NotNull()
        com.jieli.otasdk_autotest.ui.auto_ota.OTAAutoTestViewModel viewModel) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jieli.otasdk_autotest.ui.auto_ota.OTAAutoTestViewModel getViewModel() {
            return null;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public com.jieli.otasdk_autotest.ui.dialog.DialogOTAAutoTest build() {
            return null;
        }
    }
}
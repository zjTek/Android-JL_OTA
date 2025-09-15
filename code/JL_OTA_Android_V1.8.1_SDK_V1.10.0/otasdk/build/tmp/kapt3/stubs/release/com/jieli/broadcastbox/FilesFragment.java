package com.jieli.broadcastbox;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u001a\u001a\u00020\u0018H\u0016J\b\u0010\u001b\u001a\u00020\u0018H\u0016J\u000e\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u0010J\u0010\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R:\u0010!\u001a.\u0012*\u0012(\u0012\f\u0012\n #*\u0004\u0018\u00010\u000e0\u000e #*\u0014\u0012\u000e\b\u0001\u0012\n #*\u0004\u0018\u00010\u000e0\u000e\u0018\u00010\"0\"0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"}, d2 = {"Lcom/jieli/broadcastbox/FilesFragment;", "Lcom/jieli/otasdk/ui/base/BaseFragment;", "<init>", "()V", "binding", "Lcom/jieli/otasdk/databinding/FragmentFilesBinding;", "adapter", "Lcom/jieli/broadcastbox/adapter/UpgradeFileAdapter;", "fileOpViewModel", "Lcom/jieli/broadcastbox/viewmodel/FileOpViewModel;", "broadcastBoxViewModel", "Lcom/jieli/broadcastbox/viewmodel/BroadcastBoxViewModel;", "filePicker", "Landroidx/activity/result/ActivityResultLauncher;", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onResume", "onPause", "chooseFilePopupWindow", "it", "pickFileDialog", "Landroid/net/Uri;", "tryToAddFile", "storagePermissionLauncher", "", "kotlin.jvm.PlatformType", "PBOTA_V1.2_1_release"})
public final class FilesFragment extends com.jieli.otasdk.ui.base.BaseFragment {
    private com.jieli.otasdk.databinding.FragmentFilesBinding binding;
    private com.jieli.broadcastbox.adapter.UpgradeFileAdapter adapter;
    private com.jieli.broadcastbox.viewmodel.FileOpViewModel fileOpViewModel;
    private com.jieli.broadcastbox.viewmodel.BroadcastBoxViewModel broadcastBoxViewModel;
    @org.jetbrains.annotations.Nullable()
    private androidx.activity.result.ActivityResultLauncher<java.lang.String> filePicker;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<java.lang.String[]> storagePermissionLauncher = null;
    
    public FilesFragment() {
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
    
    @java.lang.Override()
    public void onResume() {
    }
    
    @java.lang.Override()
    public void onPause() {
    }
    
    public final void chooseFilePopupWindow(@org.jetbrains.annotations.NotNull()
    android.view.View it) {
    }
    
    private final void pickFileDialog(android.net.Uri it) {
    }
    
    private final void tryToAddFile() {
    }
}
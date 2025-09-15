package com.jieli.broadcastbox;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u001a\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u001b\u001a\u00020\u0019H\u0016J\b\u0010\u001c\u001a\u00020\u0019H\u0016J\b\u0010\u001d\u001a\u00020\u0019H\u0016J\u0012\u0010!\u001a\u00020\u00192\b\b\u0002\u0010\"\u001a\u00020\u000fH\u0002J\b\u0010#\u001a\u00020\u0019H\u0002J\b\u0010$\u001a\u00020\u0019H\u0002J\b\u0010%\u001a\u00020\u0019H\u0002J\b\u0010&\u001a\u00020\u0019H\u0002J\u0012\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020,H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\'\u001a\u00020(X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006-"}, d2 = {"Lcom/jieli/broadcastbox/ConnectFragment;", "Lcom/jieli/otasdk/ui/device/BaseBluetoothFragment;", "<init>", "()V", "binding", "Lcom/jieli/otasdk/databinding/FragmentConnectBinding;", "connectViewModel", "Lcom/jieli/broadcastbox/viewmodel/BroadcastBoxViewModel;", "adapter", "Lcom/jieli/broadcastbox/adapter/DeviceAdapter;", "handler", "Landroid/os/Handler;", "mNotifyDialog", "Lcom/jieli/jl_dialog/Jl_Dialog;", "isRefreshing", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onResume", "onStop", "onDestroy", "btConnectionObserver", "Landroidx/lifecycle/Observer;", "Lcom/jieli/otasdk/data/model/device/DeviceConnection;", "tryToScan", "isUser", "setObserverListener", "showConnectionDialog", "dismissConnectionDialog", "updateConnectedDevices", "onRefreshListener", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$OnRefreshListener;", "filterBroadcastBox", "Lcom/jieli/broadcastbox/model/BroadcastBoxInfo;", "scanDevice", "Lcom/jieli/otasdk/data/model/device/ScanDevice;", "PBOTA_V1.2_1_release"})
public final class ConnectFragment extends com.jieli.otasdk.ui.device.BaseBluetoothFragment {
    private com.jieli.otasdk.databinding.FragmentConnectBinding binding;
    private com.jieli.broadcastbox.viewmodel.BroadcastBoxViewModel connectViewModel;
    private com.jieli.broadcastbox.adapter.DeviceAdapter adapter;
    @org.jetbrains.annotations.NotNull()
    private final android.os.Handler handler = null;
    @org.jetbrains.annotations.Nullable()
    private com.jieli.jl_dialog.Jl_Dialog mNotifyDialog;
    private boolean isRefreshing = false;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.Observer<com.jieli.otasdk.data.model.device.DeviceConnection> btConnectionObserver = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener onRefreshListener = null;
    
    public ConnectFragment() {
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
    public void onStop() {
    }
    
    @java.lang.Override()
    public void onDestroy() {
    }
    
    private final void tryToScan(boolean isUser) {
    }
    
    private final void setObserverListener() {
    }
    
    private final void showConnectionDialog() {
    }
    
    private final void dismissConnectionDialog() {
    }
    
    private final void updateConnectedDevices() {
    }
    
    private final com.jieli.broadcastbox.model.BroadcastBoxInfo filterBroadcastBox(com.jieli.otasdk.data.model.device.ScanDevice scanDevice) {
        return null;
    }
}
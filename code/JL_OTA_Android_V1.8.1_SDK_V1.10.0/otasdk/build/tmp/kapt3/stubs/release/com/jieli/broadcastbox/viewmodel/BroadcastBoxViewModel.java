package com.jieli.broadcastbox.viewmodel;

/**
 * Des:
 * author: Bob
 * date: 2022/12/02
 * Copyright: Jieli Technology
 * Modify date:
 * Modified by:
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\'\u001a\u00020\u0015H\u0002J\u0006\u0010(\u001a\u00020)J\u0006\u0010*\u001a\u00020)J\u0010\u0010+\u001a\u00020\u00152\b\u0010,\u001a\u0004\u0018\u00010-J\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u000fJ\u0010\u0010/\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010-J\u0010\u00100\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010-J\u0006\u00101\u001a\u00020)J\u0012\u00102\u001a\u0004\u0018\u00010\u000b2\b\u00103\u001a\u0004\u0018\u00010\u0005R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0015X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\u001c\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u001c\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR \u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001cX\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001e\"\u0004\b%\u0010&R\u0010\u00104\u001a\u000205X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u00106\u00a8\u00067"}, d2 = {"Lcom/jieli/broadcastbox/viewmodel/BroadcastBoxViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "tag", "", "kotlin.jvm.PlatformType", "bleManager", "Lcom/jieli/otasdk/tool/ota/ble/BleManager;", "cacheAdvInfo", "Ljava/util/HashMap;", "Lcom/jieli/broadcastbox/model/BroadcastBoxInfo;", "getCacheAdvInfo", "()Ljava/util/HashMap;", "connectedBleDevices", "", "getConnectedBleDevices", "()Ljava/util/List;", "selectedDeviceList", "getSelectedDeviceList", "isFilterDevice", "", "()Z", "setFilterDevice", "(Z)V", "isAddObserver", "setAddObserver", "bluetoothStateMLD", "Landroidx/lifecycle/MutableLiveData;", "getBluetoothStateMLD", "()Landroidx/lifecycle/MutableLiveData;", "scanResultMLD", "Lcom/jieli/otasdk/data/model/ScanResult;", "getScanResultMLD", "deviceConnectionMLD", "Lcom/jieli/otasdk/data/model/device/DeviceConnection;", "getDeviceConnectionMLD", "setDeviceConnectionMLD", "(Landroidx/lifecycle/MutableLiveData;)V", "isScanning", "startScan", "", "stopScan", "isConnectedDevice", "device", "Landroid/bluetooth/BluetoothDevice;", "getConnectedDevices", "connectBle", "disconnectBle", "destroy", "findCacheAdvMessage", "address", "bleEventCallback", "Lcom/jieli/otasdk/tool/ota/ble/interfaces/BleEventCallback;", "Lcom/jieli/otasdk/tool/ota/ble/interfaces/BleEventCallback;", "PBOTA_V1.2_1_release"})
public final class BroadcastBoxViewModel extends androidx.lifecycle.ViewModel {
    private final java.lang.String tag = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.otasdk.tool.ota.ble.BleManager bleManager = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.HashMap<java.lang.String, com.jieli.broadcastbox.model.BroadcastBoxInfo> cacheAdvInfo = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.jieli.broadcastbox.model.BroadcastBoxInfo> connectedBleDevices = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.jieli.broadcastbox.model.BroadcastBoxInfo> selectedDeviceList = null;
    private boolean isFilterDevice = true;
    private boolean isAddObserver = false;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> bluetoothStateMLD = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.jieli.otasdk.data.model.ScanResult> scanResultMLD = null;
    public androidx.lifecycle.MutableLiveData<com.jieli.otasdk.data.model.device.DeviceConnection> deviceConnectionMLD;
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.otasdk.tool.ota.ble.interfaces.BleEventCallback bleEventCallback = null;
    
    public BroadcastBoxViewModel() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.HashMap<java.lang.String, com.jieli.broadcastbox.model.BroadcastBoxInfo> getCacheAdvInfo() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.jieli.broadcastbox.model.BroadcastBoxInfo> getConnectedBleDevices() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.jieli.broadcastbox.model.BroadcastBoxInfo> getSelectedDeviceList() {
        return null;
    }
    
    public final boolean isFilterDevice() {
        return false;
    }
    
    public final void setFilterDevice(boolean p0) {
    }
    
    public final boolean isAddObserver() {
        return false;
    }
    
    public final void setAddObserver(boolean p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> getBluetoothStateMLD() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.MutableLiveData<com.jieli.otasdk.data.model.ScanResult> getScanResultMLD() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.MutableLiveData<com.jieli.otasdk.data.model.device.DeviceConnection> getDeviceConnectionMLD() {
        return null;
    }
    
    public final void setDeviceConnectionMLD(@org.jetbrains.annotations.NotNull()
    androidx.lifecycle.MutableLiveData<com.jieli.otasdk.data.model.device.DeviceConnection> p0) {
    }
    
    private final boolean isScanning() {
        return false;
    }
    
    public final void startScan() {
    }
    
    public final void stopScan() {
    }
    
    public final boolean isConnectedDevice(@org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice device) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<android.bluetooth.BluetoothDevice> getConnectedDevices() {
        return null;
    }
    
    public final void connectBle(@org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice device) {
    }
    
    public final void disconnectBle(@org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice device) {
    }
    
    public final void destroy() {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.jieli.broadcastbox.model.BroadcastBoxInfo findCacheAdvMessage(@org.jetbrains.annotations.Nullable()
    java.lang.String address) {
        return null;
    }
}
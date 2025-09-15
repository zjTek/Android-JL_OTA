package com.jieli.otasdk.ui.device;

/**
 * 扫描设备适配器
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0014J\u0012\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0007J\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eJ\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0002J\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0012H\u0002\u00a8\u0006\u0013"}, d2 = {"Lcom/jieli/otasdk/ui/device/ScanDeviceAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/jieli/otasdk/data/model/device/ScanDevice;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "<init>", "()V", "convert", "", "holder", "item", "addDevice", "device", "updateDeviceConnection", "connection", "Lcom/jieli/otasdk/data/model/device/DeviceConnection;", "getDeviceDesc", "", "findItemByDevice", "Landroid/bluetooth/BluetoothDevice;", "PBOTA_V1.2_1_release"})
public final class ScanDeviceAdapter extends com.chad.library.adapter.base.BaseQuickAdapter<com.jieli.otasdk.data.model.device.ScanDevice, com.chad.library.adapter.base.viewholder.BaseViewHolder> {
    
    public ScanDeviceAdapter() {
        super(0, null);
    }
    
    @java.lang.Override()
    protected void convert(@org.jetbrains.annotations.NotNull()
    com.chad.library.adapter.base.viewholder.BaseViewHolder holder, @org.jetbrains.annotations.NotNull()
    com.jieli.otasdk.data.model.device.ScanDevice item) {
    }
    
    @android.annotation.SuppressLint(value = {"NotifyDataSetChanged"})
    public final void addDevice(@org.jetbrains.annotations.Nullable()
    com.jieli.otasdk.data.model.device.ScanDevice device) {
    }
    
    public final void updateDeviceConnection(@org.jetbrains.annotations.NotNull()
    com.jieli.otasdk.data.model.device.DeviceConnection connection) {
    }
    
    private final java.lang.String getDeviceDesc(com.jieli.otasdk.data.model.device.ScanDevice device) {
        return null;
    }
    
    private final com.jieli.otasdk.data.model.device.ScanDevice findItemByDevice(android.bluetooth.BluetoothDevice device) {
        return null;
    }
}
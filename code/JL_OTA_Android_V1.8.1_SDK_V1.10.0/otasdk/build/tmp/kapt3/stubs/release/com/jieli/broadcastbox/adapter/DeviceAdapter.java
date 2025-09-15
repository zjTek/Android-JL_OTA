package com.jieli.broadcastbox.adapter;

/**
 * Des:
 * author: Bob
 * date: 2022/11/14
 * Copyright: Jieli Technology
 * Modify date:
 * Modified by:
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002J\u0010\u0010\t\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0002J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0014\u00a8\u0006\u0011"}, d2 = {"Lcom/jieli/broadcastbox/adapter/DeviceAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/jieli/broadcastbox/model/BroadcastBoxInfo;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "<init>", "()V", "add", "", "dev", "addDevice", "broadcastBoxInfo", "getBroadcastBoxInfo", "device", "Landroid/bluetooth/BluetoothDevice;", "convert", "holder", "item", "PBOTA_V1.2_1_release"})
public final class DeviceAdapter extends com.chad.library.adapter.base.BaseQuickAdapter<com.jieli.broadcastbox.model.BroadcastBoxInfo, com.chad.library.adapter.base.viewholder.BaseViewHolder> {
    
    public DeviceAdapter() {
        super(0, null);
    }
    
    public final void add(@org.jetbrains.annotations.NotNull()
    com.jieli.broadcastbox.model.BroadcastBoxInfo dev) {
    }
    
    public final void addDevice(@org.jetbrains.annotations.Nullable()
    com.jieli.broadcastbox.model.BroadcastBoxInfo broadcastBoxInfo) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.jieli.broadcastbox.model.BroadcastBoxInfo getBroadcastBoxInfo(@org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice device) {
        return null;
    }
    
    @java.lang.Override()
    protected void convert(@org.jetbrains.annotations.NotNull()
    com.chad.library.adapter.base.viewholder.BaseViewHolder holder, @org.jetbrains.annotations.NotNull()
    com.jieli.broadcastbox.model.BroadcastBoxInfo item) {
    }
}
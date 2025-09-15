package com.jieli.otasdk.data.model.ota;

/**
 * @author zqjasonZhong
 * @since 2022/9/9
 * @email zhongzhuocheng@zh-jieli.com
 * @desc OTA工作状态
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0014"}, d2 = {"Lcom/jieli/otasdk/data/model/ota/OTAWorking;", "Lcom/jieli/otasdk/data/model/ota/OTAState;", "device", "Landroid/bluetooth/BluetoothDevice;", "type", "", "progress", "", "<init>", "(Landroid/bluetooth/BluetoothDevice;IF)V", "getType", "()I", "setType", "(I)V", "getProgress", "()F", "setProgress", "(F)V", "toString", "", "PBOTA_V1.2_1_release"})
public final class OTAWorking extends com.jieli.otasdk.data.model.ota.OTAState {
    private int type;
    private float progress;
    
    public OTAWorking(@org.jetbrains.annotations.Nullable()
    android.bluetooth.BluetoothDevice device, int type, float progress) {
        super(0, null);
    }
    
    public final int getType() {
        return 0;
    }
    
    public final void setType(int p0) {
    }
    
    public final float getProgress() {
        return 0.0F;
    }
    
    public final void setProgress(float p0) {
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}
package com.jieli.otasdk.data.model;

/**
 * @author zqjasonZhong
 * @since 2022/9/9
 * @email zhongzhuocheng@zh-jieli.com
 * @desc
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\b\u0004\u0010\bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0005R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0011"}, d2 = {"Lcom/jieli/otasdk/data/model/ScanResult;", "", "state", "", "<init>", "(I)V", "device", "Lcom/jieli/otasdk/data/model/device/ScanDevice;", "(ILcom/jieli/otasdk/data/model/device/ScanDevice;)V", "getState", "()I", "setState", "getDevice", "()Lcom/jieli/otasdk/data/model/device/ScanDevice;", "setDevice", "(Lcom/jieli/otasdk/data/model/device/ScanDevice;)V", "Companion", "PBOTA_V1.2_1_release"})
public final class ScanResult {
    private int state;
    @org.jetbrains.annotations.Nullable()
    private com.jieli.otasdk.data.model.device.ScanDevice device;
    public static final int SCAN_STATUS_IDLE = 0;
    public static final int SCAN_STATUS_SCANNING = 1;
    public static final int SCAN_STATUS_FOUND_DEV = 2;
    @org.jetbrains.annotations.NotNull()
    public static final com.jieli.otasdk.data.model.ScanResult.Companion Companion = null;
    
    public ScanResult(int state) {
        super();
    }
    
    public final int getState() {
        return 0;
    }
    
    public final void setState(int p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.jieli.otasdk.data.model.device.ScanDevice getDevice() {
        return null;
    }
    
    public final void setDevice(@org.jetbrains.annotations.Nullable()
    com.jieli.otasdk.data.model.device.ScanDevice p0) {
    }
    
    public ScanResult(int state, @org.jetbrains.annotations.Nullable()
    com.jieli.otasdk.data.model.device.ScanDevice device) {
        super();
    }
    
    public ScanResult() {
        super();
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2 = {"Lcom/jieli/otasdk/data/model/ScanResult$Companion;", "", "<init>", "()V", "SCAN_STATUS_IDLE", "", "SCAN_STATUS_SCANNING", "SCAN_STATUS_FOUND_DEV", "PBOTA_V1.2_1_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}
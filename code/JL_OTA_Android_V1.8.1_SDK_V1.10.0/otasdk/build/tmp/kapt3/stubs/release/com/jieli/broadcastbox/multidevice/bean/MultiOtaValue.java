package com.jieli.broadcastbox.multidevice.bean;

/**
 * @author zqjasonZhong
 * @since 2022/12/12
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 多设备升级
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013\u00a8\u0006\u0014"}, d2 = {"Lcom/jieli/broadcastbox/multidevice/bean/MultiOtaValue;", "", "manager", "Lcom/jieli/broadcastbox/multidevice/MultiOTAManager;", "<init>", "(Lcom/jieli/broadcastbox/multidevice/MultiOTAManager;)V", "otaManager", "getOtaManager", "()Lcom/jieli/broadcastbox/multidevice/MultiOTAManager;", "seq", "", "getSeq", "()I", "setSeq", "(I)V", "isReadOta", "", "()Z", "setReadOta", "(Z)V", "PBOTA_V1.2_1_release"})
public final class MultiOtaValue {
    @org.jetbrains.annotations.NotNull()
    private final com.jieli.broadcastbox.multidevice.MultiOTAManager otaManager = null;
    private int seq = 0;
    private boolean isReadOta = false;
    
    public MultiOtaValue(@org.jetbrains.annotations.NotNull()
    com.jieli.broadcastbox.multidevice.MultiOTAManager manager) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jieli.broadcastbox.multidevice.MultiOTAManager getOtaManager() {
        return null;
    }
    
    public final int getSeq() {
        return 0;
    }
    
    public final void setSeq(int p0) {
    }
    
    public final boolean isReadOta() {
        return false;
    }
    
    public final void setReadOta(boolean p0) {
    }
}
package com.jieli.broadcastbox.multidevice.callback;

/**
 * @author zqjasonZhong
 * @since 2022/12/12
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 多设备升级回调
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J \u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH&J \u0010\r\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\tH&J\"\u0010\u0010\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u0013H&J\u001e\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H&\u00a8\u0006\u0018\u00c0\u0006\u0003"}, d2 = {"Lcom/jieli/broadcastbox/multidevice/callback/OnMultiOTACallback;", "", "onMultiOTAStart", "", "total", "", "otaWay", "onMultiOTAProgress", "address", "", "type", "progress", "", "onMultiOTAStop", "code", "message", "onMultiOTANeedReconnect", "reconnectAddr", "isUseNewAdv", "", "onMultiOTAFinish", "success", "", "Lcom/jieli/broadcastbox/multidevice/bean/MultiOtaParam;", "PBOTA_V1.2_1_release"})
public abstract interface OnMultiOTACallback {
    
    /**
     * 多设备OTA开始
     *
     * @param total 升级总数
     * @param otaWay 多设备升级方式
     */
    public abstract void onMultiOTAStart(int total, int otaWay);
    
    /**
     * 多设备OTA进度
     *
     * @param address 设备标识
     * @param type 升级进度类型
     * @param progress 升级进度
     */
    public abstract void onMultiOTAProgress(@org.jetbrains.annotations.NotNull()
    java.lang.String address, int type, float progress);
    
    /**
     * 多设备OTA结束
     *
     * @param address 设备标识
     * @param code 结果码
     * @param message 结果描述
     */
    public abstract void onMultiOTAStop(@org.jetbrains.annotations.NotNull()
    java.lang.String address, int code, @org.jetbrains.annotations.NotNull()
    java.lang.String message);
    
    /**
     * 多设备OTA需要回连
     *
     * @param address 设备标识
     * @param reconnectAddr 回连标识
     * @param isUseNewAdv 是否用新的广播包回连
     */
    public abstract void onMultiOTANeedReconnect(@org.jetbrains.annotations.NotNull()
    java.lang.String address, @org.jetbrains.annotations.Nullable()
    java.lang.String reconnectAddr, boolean isUseNewAdv);
    
    /**
     * 多设备OTA结束
     *
     * @param total 测试总数
     * @param success 成功列表
     */
    public abstract void onMultiOTAFinish(int total, @org.jetbrains.annotations.NotNull()
    java.util.List<com.jieli.broadcastbox.multidevice.bean.MultiOtaParam> success);
}
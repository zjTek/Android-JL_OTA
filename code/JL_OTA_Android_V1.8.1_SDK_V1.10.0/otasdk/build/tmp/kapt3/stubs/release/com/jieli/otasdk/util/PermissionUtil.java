package com.jieli.otasdk.util;

/**
 * PermissionUtil
 * @author zqjasonZhong
 * @since 2024/8/12
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 权限工具类
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u00a8\u0006\u000e"}, d2 = {"Lcom/jieli/otasdk/util/PermissionUtil;", "", "<init>", "()V", "hasLocationPermission", "", "context", "Landroid/content/Context;", "hasBluetoothConnectPermission", "hasBluetoothScanPermission", "hasBluetoothPermission", "isLocationServiceEnabled", "hasReadStoragePermission", "hasWriteStoragePermission", "PBOTA_V1.2_1_release"})
public final class PermissionUtil {
    @org.jetbrains.annotations.NotNull()
    public static final com.jieli.otasdk.util.PermissionUtil INSTANCE = null;
    
    private PermissionUtil() {
        super();
    }
    
    /**
     * 应用是否具有位置权限
     *
     * @param context Context 上下文
     * @return Boolean 结果
     */
    public final boolean hasLocationPermission(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    /**
     * 是否授予蓝牙连接权限
     *
     * @param context Context 上下文
     * @return Boolean 结果
     */
    public final boolean hasBluetoothConnectPermission(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    /**
     * 是否授予蓝牙扫描权限
     *
     * @param context Context 上下文
     * @return Boolean 结果
     */
    public final boolean hasBluetoothScanPermission(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    /**
     * 是否授予蓝牙权限
     *
     * @param context Context 上下文
     * @return Boolean 结果
     */
    public final boolean hasBluetoothPermission(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    /**
     * 手机系统是否开启位置服务
     *
     * @param context Context 上下文
     * @return Boolean 结果
     */
    public final boolean isLocationServiceEnabled(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    /**
     * 应用是否具有读取外部存储器权限
     *
     * @param context Context 上下文
     * @return Boolean 结果
     */
    public final boolean hasReadStoragePermission(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
    
    /**
     * 应用是否具有写入外部存储器权限
     *
     * @param context Context 上下文
     * @return Boolean 结果
     */
    public final boolean hasWriteStoragePermission(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return false;
    }
}
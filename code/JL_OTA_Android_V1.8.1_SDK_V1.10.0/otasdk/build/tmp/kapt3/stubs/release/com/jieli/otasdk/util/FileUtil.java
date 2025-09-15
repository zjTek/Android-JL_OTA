package com.jieli.otasdk.util;

/**
 * FileUtil
 * @author zqjasonZhong
 * @since 2024/9/20
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 文件工具类
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J-\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0016\u0010\f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\r\"\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0005J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005J\u0010\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0013J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005J\u0016\u0010\u001a\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0005J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u0005J\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!J,\u0010#\u001a\u00020$2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00052\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\'J$\u0010(\u001a\u00020$2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00052\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\'J.\u0010)\u001a\u00020$2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u00052\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\'H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006+"}, d2 = {"Lcom/jieli/otasdk/util/FileUtil;", "", "<init>", "()V", "TAG", "", "DIR_JL_OTA", "DIR_UPGRADE", "DIR_LOGCAT", "createFilePath", "context", "Landroid/content/Context;", "dirNames", "", "(Landroid/content/Context;[Ljava/lang/String;)Ljava/lang/String;", "formatFileSize", "fileSize", "", "isScopedStorage", "", "isLogFile", "filePath", "getFileNameByPath", "getDownloadFolderPath", "getDownloadFilePath", "fileName", "isFileInDownload", "getDownloadDirectoryUri", "Landroid/net/Uri;", "getUriByPath", "path", "getUriByFile", "file", "Ljava/io/File;", "deleteFile", "shareFile", "", "shareTitle", "callback", "Lcom/jieli/jl_bt_ota/interfaces/IActionCallback;", "downloadFile", "copyFile", "folderUri", "PBOTA_V1.2_1_release"})
public final class FileUtil {
    @org.jetbrains.annotations.Nullable()
    private static final java.lang.String TAG = null;
    
    /**
     * 杰理OTA文件夹
     */
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DIR_JL_OTA = "JieLiOTA";
    
    /**
     * 升级文件夹
     */
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DIR_UPGRADE = "upgrade";
    
    /**
     * 日志文件夹
     */
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DIR_LOGCAT = "logcat";
    @org.jetbrains.annotations.NotNull()
    public static final com.jieli.otasdk.util.FileUtil INSTANCE = null;
    
    private FileUtil() {
        super();
    }
    
    /**
     * 创建文件夹路径
     *
     * @param context  上下文
     * @param dirNames 文件夹名称
     * @return 文件夹路径
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String createFilePath(@org.jetbrains.annotations.Nullable()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String... dirNames) {
        return null;
    }
    
    /**
     * 格式化文件大小
     * @param fileSize long 文件大小
     * @return String 格式化内容
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String formatFileSize(long fileSize) {
        return null;
    }
    
    /**
     * 是否分区存储
     */
    public final boolean isScopedStorage() {
        return false;
    }
    
    /**
     * 是否打印文件
     *
     * @param filePath String 文件路径
     * @return Boolean 结果
     */
    public final boolean isLogFile(@org.jetbrains.annotations.NotNull()
    java.lang.String filePath) {
        return false;
    }
    
    /**
     * 从文件路径读取文件名
     *
     * @param filePath String 文件路径
     * @return String 文件名
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getFileNameByPath(@org.jetbrains.annotations.NotNull()
    java.lang.String filePath) {
        return null;
    }
    
    /**
     * 获取Download文件夹对应文件的文件夹路径
     *
     * @param isLogFile Boolean 是否打印文件
     * @return String 文件路径
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getDownloadFolderPath(boolean isLogFile) {
        return null;
    }
    
    /**
     * 获取文件的Download文件夹路径
     *
     * @param fileName String 文件名
     * @return String 对应的Download文件夹路径
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getDownloadFilePath(@org.jetbrains.annotations.NotNull()
    java.lang.String fileName) {
        return null;
    }
    
    /**
     * 判断文件是否Download文件夹
     *
     * @param context Context 上下文
     * @param fileName String 文件名
     * @return Boolean 结果
     */
    public final boolean isFileInDownload(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String fileName) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final android.net.Uri getDownloadDirectoryUri() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final android.net.Uri getUriByPath(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String path) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final android.net.Uri getUriByFile(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.io.File file) {
        return null;
    }
    
    /**
     * 删除文件/文件夹
     *
     * @param file File 文件/文件夹
     * @return Boolean 结果
     */
    public final boolean deleteFile(@org.jetbrains.annotations.NotNull()
    java.io.File file) {
        return false;
    }
    
    /**
     * 分享文件
     *
     * @param context Context 上下文
     * @param filePath String 文件路径
     * @param shareTitle String 分享标题
     * @param callback IActionCallback<String> 结果回调
     */
    public final void shareFile(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String filePath, @org.jetbrains.annotations.NotNull()
    java.lang.String shareTitle, @org.jetbrains.annotations.NotNull()
    com.jieli.jl_bt_ota.interfaces.IActionCallback<java.lang.String> callback) {
    }
    
    /**
     * 下载文件
     *
     * @param context Context 上下文
     * @param filePath String 文件路径
     * @param callback IActionCallback<String> 结果回调
     */
    public final void downloadFile(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String filePath, @org.jetbrains.annotations.NotNull()
    com.jieli.jl_bt_ota.interfaces.IActionCallback<java.lang.String> callback) {
    }
    
    private final void copyFile(android.content.Context context, android.net.Uri folderUri, java.lang.String filePath, com.jieli.jl_bt_ota.interfaces.IActionCallback<java.lang.String> callback) {
    }
}
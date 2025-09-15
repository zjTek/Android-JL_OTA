package com.jieli.otasdk.tool.file;

/**
 * FileManager
 * @author zqjasonZhong
 * @since 2025/4/9
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 文件管理器
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2 = {"Lcom/jieli/otasdk/tool/file/FileManager;", "", "<init>", "()V", "context", "Lcom/jieli/otasdk/MainApplication;", "isUpgradeFile", "", "fileName", "", "readUpgradeFile", "", "Ljava/io/File;", "PBOTA_V1.2_1_release"})
public final class FileManager {
    @org.jetbrains.annotations.NotNull()
    private static final com.jieli.otasdk.MainApplication context = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.jieli.otasdk.tool.file.FileManager INSTANCE = null;
    
    private FileManager() {
        super();
    }
    
    public final boolean isUpgradeFile(@org.jetbrains.annotations.NotNull()
    java.lang.String fileName) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.io.File> readUpgradeFile() {
        return null;
    }
}
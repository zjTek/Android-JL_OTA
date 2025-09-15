package com.jieli.broadcastbox.viewmodel;

/**
 * @author zqjasonZhong
 * @since 2022/12/6
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 文件操作逻辑实现
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005J\u000e\u0010 \u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010!\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001eJ\b\u0010\"\u001a\u00020\u001aH\u0014R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR*\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u000fj\b\u0012\u0004\u0012\u00020\u000b`\u0010X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006#"}, d2 = {"Lcom/jieli/broadcastbox/viewmodel/FileOpViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "fileListMLD", "Landroidx/lifecycle/MutableLiveData;", "", "Ljava/io/File;", "getFileListMLD", "()Landroidx/lifecycle/MutableLiveData;", "upgradeFiles", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "getUpgradeFiles", "()Ljava/util/HashSet;", "setUpgradeFiles", "(Ljava/util/HashSet;)V", "handler", "Landroid/os/Handler;", "readRunnable", "Ljava/lang/Runnable;", "readFileList", "", "checkIfGranted", "", "context", "Landroid/content/Context;", "permission", "startWebService", "stopWebService", "onCleared", "PBOTA_V1.2_1_release"})
public final class FileOpViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String TAG = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.util.List<java.io.File>> fileListMLD = null;
    @org.jetbrains.annotations.NotNull()
    private java.util.HashSet<java.io.File> upgradeFiles;
    @org.jetbrains.annotations.NotNull()
    private final android.os.Handler handler = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.Runnable readRunnable = null;
    
    public FileOpViewModel() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getTAG() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.MutableLiveData<java.util.List<java.io.File>> getFileListMLD() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.HashSet<java.io.File> getUpgradeFiles() {
        return null;
    }
    
    public final void setUpgradeFiles(@org.jetbrains.annotations.NotNull()
    java.util.HashSet<java.io.File> p0) {
    }
    
    public final void readFileList() {
    }
    
    public final boolean checkIfGranted(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.Nullable()
    java.lang.String permission) {
        return false;
    }
    
    public final void startWebService(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    public final void stopWebService(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    @java.lang.Override()
    protected void onCleared() {
    }
}
package com.jieli.otasdk.ui.ota;

/**
 * @ClassName: DownloadFileViewModel
 * @Description: java类作用描述
 * @Author: ZhangHuanMing
 * @CreateDate: 2023/4/25 14:41
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u000f"}, d2 = {"Lcom/jieli/otasdk/ui/ota/DownloadFileViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "TAG", "", "httpUrl", "downloadStatusMLD", "Landroidx/lifecycle/MutableLiveData;", "Lcom/jieli/otasdk/util/DownloadFileUtil$DownloadFileEvent;", "getDownloadStatusMLD", "()Landroidx/lifecycle/MutableLiveData;", "getHttpUrl", "downloadFile", "", "PBOTA_V1.2_1_release"})
public final class DownloadFileViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String TAG = "DownloadFileViewModel";
    @org.jetbrains.annotations.Nullable()
    private java.lang.String httpUrl;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.jieli.otasdk.util.DownloadFileUtil.DownloadFileEvent> downloadStatusMLD = null;
    
    public DownloadFileViewModel() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.MutableLiveData<com.jieli.otasdk.util.DownloadFileUtil.DownloadFileEvent> getDownloadStatusMLD() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getHttpUrl() {
        return null;
    }
    
    public final void downloadFile(@org.jetbrains.annotations.NotNull()
    java.lang.String httpUrl) {
    }
}
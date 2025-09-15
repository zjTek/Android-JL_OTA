package com.jieli.otasdk.ui.ota;

/**
 * 文件适配器
 *
 * @author zqjasonZhong
 * @since 2021/1/7
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0014J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0014\u0010\u0013\u001a\u00020\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015J\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007J\u0010\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002H\u0002\u00a2\u0006\u0002\u0010\u001aJ\u0012\u0010\u001b\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2 = {"Lcom/jieli/otasdk/ui/ota/FileAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Ljava/io/File;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "isAutoTest", "", "data", "", "<init>", "(ZLjava/util/List;)V", "selectedFilePaths", "", "convert", "", "holder", "item", "setSelectedIndex", "pos", "", "onUpdateDataList", "files", "", "getSelectedItems", "isSelectedFile", "file", "getSelectedFilePosition", "(Ljava/io/File;)Ljava/lang/Integer;", "getFileMsg", "PBOTA_V1.2_1_release"})
public final class FileAdapter extends com.chad.library.adapter.base.BaseQuickAdapter<java.io.File, com.chad.library.adapter.base.viewholder.BaseViewHolder> {
    private boolean isAutoTest;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> selectedFilePaths = null;
    
    public FileAdapter(boolean isAutoTest, @org.jetbrains.annotations.Nullable()
    java.util.List<java.io.File> data) {
        super(0, null);
    }
    
    @java.lang.Override()
    protected void convert(@org.jetbrains.annotations.NotNull()
    com.chad.library.adapter.base.viewholder.BaseViewHolder holder, @org.jetbrains.annotations.NotNull()
    java.io.File item) {
    }
    
    @android.annotation.SuppressLint(value = {"NotifyDataSetChanged"})
    public final void setSelectedIndex(int pos) {
    }
    
    public final void onUpdateDataList(@org.jetbrains.annotations.NotNull()
    java.util.List<? extends java.io.File> files) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getSelectedItems() {
        return null;
    }
    
    public final boolean isSelectedFile(@org.jetbrains.annotations.Nullable()
    java.io.File file) {
        return false;
    }
    
    private final java.lang.Integer getSelectedFilePosition(java.io.File file) {
        return null;
    }
    
    private final java.lang.String getFileMsg(java.io.File file) {
        return null;
    }
}
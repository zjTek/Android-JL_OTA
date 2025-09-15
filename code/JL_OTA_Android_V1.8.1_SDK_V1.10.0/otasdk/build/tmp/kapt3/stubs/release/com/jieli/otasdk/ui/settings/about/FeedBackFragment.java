package com.jieli.otasdk.ui.settings.about;

/**
 * FeedBackFragment
 *
 * @author zqjasonZhong
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 用户反馈界面
 * @since 2025/8/7
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0002J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0018\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2 = {"Lcom/jieli/otasdk/ui/settings/about/FeedBackFragment;", "Lcom/jieli/otasdk/ui/base/BaseFragment;", "<init>", "()V", "binding", "Lcom/jieli/otasdk/databinding/FragmentFeedbackBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initUI", "updateContentLen", "len", "", "postAsynsRequest", "feedbackContent", "", "feedbackPhone", "Companion", "PBOTA_V1.2_1_release"})
public final class FeedBackFragment extends com.jieli.otasdk.ui.base.BaseFragment {
    private com.jieli.otasdk.databinding.FragmentFeedbackBinding binding;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_FEEDBACK_CONTENT = "feedbackContent";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_FEEDBACK_PHONE = "feedbackPhone";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String FEEDBACK_URL = "https://www.zh-jieli.com/";
    private static final int CONTENT_LIMIT = 200;
    @org.jetbrains.annotations.NotNull()
    public static final com.jieli.otasdk.ui.settings.about.FeedBackFragment.Companion Companion = null;
    
    public FeedBackFragment() {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public android.view.View onCreateView(@org.jetbrains.annotations.NotNull()
    android.view.LayoutInflater inflater, @org.jetbrains.annotations.Nullable()
    android.view.ViewGroup container, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
        return null;
    }
    
    @java.lang.Override()
    public void onViewCreated(@org.jetbrains.annotations.NotNull()
    android.view.View view, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void initUI() {
    }
    
    private final void updateContentLen(int len) {
    }
    
    /**
     * 异步发送数据
     */
    private final void postAsynsRequest(java.lang.String feedbackContent, java.lang.String feedbackPhone) {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"Lcom/jieli/otasdk/ui/settings/about/FeedBackFragment$Companion;", "", "<init>", "()V", "KEY_FEEDBACK_CONTENT", "", "KEY_FEEDBACK_PHONE", "FEEDBACK_URL", "CONTENT_LIMIT", "", "PBOTA_V1.2_1_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}
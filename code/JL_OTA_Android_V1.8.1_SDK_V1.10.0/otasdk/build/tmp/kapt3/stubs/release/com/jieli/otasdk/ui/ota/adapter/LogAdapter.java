package com.jieli.otasdk.ui.ota.adapter;

/**
 * Adapter for displaying log entries in a RecyclerView
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007J\u0006\u0010\u000f\u001a\u00020\rJ\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011J\u0018\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\tH\u0016J\u0018\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\tH\u0016J\b\u0010\u0019\u001a\u00020\tH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lcom/jieli/otasdk/ui/ota/adapter/LogAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/jieli/otasdk/ui/ota/adapter/LogAdapter$LogViewHolder;", "<init>", "()V", "logEntries", "", "Lcom/jieli/otasdk/data/model/LogEntry;", "maxLogEntries", "", "lock", "", "addLogEntry", "", "logEntry", "clearLogs", "getLogEntries", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "getItemCount", "LogViewHolder", "PBOTA_V1.2_1_release"})
public final class LogAdapter extends androidx.recyclerview.widget.RecyclerView.Adapter<com.jieli.otasdk.ui.ota.adapter.LogAdapter.LogViewHolder> {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.jieli.otasdk.data.model.LogEntry> logEntries = null;
    private int maxLogEntries = 100;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.Object lock = null;
    
    public LogAdapter() {
        super();
    }
    
    public final void addLogEntry(@org.jetbrains.annotations.NotNull()
    com.jieli.otasdk.data.model.LogEntry logEntry) {
    }
    
    public final void clearLogs() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.jieli.otasdk.data.model.LogEntry> getLogEntries() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public com.jieli.otasdk.ui.ota.adapter.LogAdapter.LogViewHolder onCreateViewHolder(@org.jetbrains.annotations.NotNull()
    android.view.ViewGroup parent, int viewType) {
        return null;
    }
    
    @java.lang.Override()
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull()
    com.jieli.otasdk.ui.ota.adapter.LogAdapter.LogViewHolder holder, int position) {
    }
    
    @java.lang.Override()
    public int getItemCount() {
        return 0;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2 = {"Lcom/jieli/otasdk/ui/ota/adapter/LogAdapter$LogViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "tvTimestamp", "Landroid/widget/TextView;", "tvLevel", "tvMessage", "bind", "", "logEntry", "Lcom/jieli/otasdk/data/model/LogEntry;", "PBOTA_V1.2_1_release"})
    public static final class LogViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        @org.jetbrains.annotations.NotNull()
        private final android.widget.TextView tvTimestamp = null;
        @org.jetbrains.annotations.NotNull()
        private final android.widget.TextView tvLevel = null;
        @org.jetbrains.annotations.NotNull()
        private final android.widget.TextView tvMessage = null;
        
        public LogViewHolder(@org.jetbrains.annotations.NotNull()
        android.view.View itemView) {
            super(null);
        }
        
        public final void bind(@org.jetbrains.annotations.NotNull()
        com.jieli.otasdk.data.model.LogEntry logEntry) {
        }
    }
}
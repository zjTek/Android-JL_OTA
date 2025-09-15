package com.jieli.otasdk.ui.ota.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.jieli.otasdk.R
import com.jieli.otasdk.data.model.LogEntry
import com.jieli.otasdk.data.model.LogLevel

/**
 * Adapter for displaying log entries in a RecyclerView
 */
class LogAdapter : RecyclerView.Adapter<LogAdapter.LogViewHolder>() {
    
    private val logEntries = mutableListOf<LogEntry>()
    private var maxLogEntries = 100 // Limit to prevent memory issues
    private val lock = Any() // For thread safety
    
    fun addLogEntry(logEntry: LogEntry) {
        synchronized(lock) {
            val oldSize = logEntries.size
            
            // Check if we need to remove old entries before adding new one
            val entriesToRemove = if (oldSize >= maxLogEntries) {
                oldSize - maxLogEntries + 1
            } else {
                0
            }
            
            // Remove old entries if needed
            if (entriesToRemove > 0) {
                for (i in 0 until entriesToRemove) {
                    logEntries.removeAt(0)
                }
                notifyItemRangeRemoved(0, entriesToRemove)
            }
            
            // Add new entry
            logEntries.add(logEntry)
            notifyItemInserted(logEntries.size - 1)
        }
    }
    
    fun clearLogs() {
        synchronized(lock) {
            val size = logEntries.size
            logEntries.clear()
            notifyItemRangeRemoved(0, size)
        }
    }
    
    fun getLogEntries(): List<LogEntry> = synchronized(lock) { logEntries.toList() }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LogViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_log_entry, parent, false)
        return LogViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: LogViewHolder, position: Int) {
        synchronized(lock) {
            if (position >= 0 && position < logEntries.size) {
                holder.bind(logEntries[position])
            }
        }
    }
    
    override fun getItemCount(): Int = synchronized(lock) { logEntries.size }
    
    class LogViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvTimestamp: TextView = itemView.findViewById(R.id.tv_log_timestamp)
        private val tvLevel: TextView = itemView.findViewById(R.id.tv_log_level)
        private val tvMessage: TextView = itemView.findViewById(R.id.tv_log_message)
        
        fun bind(logEntry: LogEntry) {
            tvTimestamp.text = logEntry.getFormattedTimestamp()
            tvLevel.text = logEntry.level.displayName
            tvLevel.setBackgroundResource(logEntry.level.drawableRes)
            tvMessage.text = logEntry.message
        }
    }
}

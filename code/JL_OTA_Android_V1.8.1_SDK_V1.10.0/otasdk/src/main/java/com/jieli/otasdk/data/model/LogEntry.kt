package com.jieli.otasdk.data.model

import java.text.SimpleDateFormat
import java.util.*

/**
 * Represents a log entry with timestamp, level, and message
 */
data class LogEntry(
    val timestamp: Long = System.currentTimeMillis(),
    val level: LogLevel,
    val message: String
) {
    fun getFormattedTimestamp(): String {
        val sdf = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
        return sdf.format(Date(timestamp))
    }
}

enum class LogLevel(val displayName: String, val drawableRes: Int) {
    DEBUG("DEBUG", com.jieli.otasdk.R.drawable.bg_log_level_debug),
    INFO("INFO", com.jieli.otasdk.R.drawable.bg_log_level_info),
    WARNING("WARN", com.jieli.otasdk.R.drawable.bg_log_level_warning),
    ERROR("ERROR", com.jieli.otasdk.R.drawable.bg_log_level_error)
}

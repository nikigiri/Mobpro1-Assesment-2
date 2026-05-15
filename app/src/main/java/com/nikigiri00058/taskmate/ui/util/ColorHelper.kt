package com.nikigiri00058.taskmate.ui.util

import androidx.compose.ui.graphics.Color
import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.TimeUnit

fun getPriorityColor(prioritas: String): Color {
    return when (prioritas) {
        "Tinggi" -> Color.Red
        "Sedang" -> Color(0xFFFF9800)
        else -> Color(0xFF4CAF50)
    }
}
fun getDeadlineColor(deadline: String): Color {
    return try {
        val formatter = SimpleDateFormat(
            "dd MMM yyyy",
            Locale.getDefault()
        )
        val deadlineDate = formatter.parse(deadline)
        val currentDate = Date()
        val diff = deadlineDate.time - currentDate.time
        val days = TimeUnit.MILLISECONDS.toDays(diff)
        when {
            days < 0 -> Color.Red
            days <= 1 -> Color(0xFFFF5722)
            days <= 3 -> Color(0xFFFFC107)
            else -> Color(0xFF4CAF50)
        }
    } catch (e: Exception) {
        Color.Gray
    }
}
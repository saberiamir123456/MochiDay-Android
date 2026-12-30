
package com.mochiday.app.data

data class SchoolSubject(
    val id: String,
    val name: String,
    val startTime: String,
    val endTime: String,
    val color: Long
)

data class Reminder(
    val id: String,
    val title: String,
    val description: String = "",
    val dateTimeMillis: Long,
    val isCompleted: Boolean = false
)

data class TimerPreset(
    val minutes: Int,
    val label: String
)

data class AppSettings(
    val language: String = "en",
    val isDarkMode: Boolean = false,
    val isDarkModeAutomatic: Boolean = true,
    val soundEnabled: Boolean = true,
    val calendarType: String = "both"
)

data class TimerState(
    val durationMillis: Long = 0L,
    val remainingMillis: Long = 0L,
    val isRunning: Boolean = false
)

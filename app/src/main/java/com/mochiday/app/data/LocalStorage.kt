
package com.mochiday.app.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

class LocalStorage(context: Context) {

    private val preferences = context.getSharedPreferences(
        "mochiday_local_data",
        Context.MODE_PRIVATE
    )

    fun saveSubjects(subjects: List<SchoolSubject>) {
        val array = JSONArray()

        subjects.forEach { subject ->
            val item = JSONObject().apply {
                put("id", subject.id)
                put("name", subject.name)
                put("startTime", subject.startTime)
                put("endTime", subject.endTime)
                put("color", subject.color)
            }
            array.put(item)
        }

        preferences.edit()
            .putString("subjects", array.toString())
            .apply()
    }

    fun loadSubjects(): List<SchoolSubject> {
        val result = mutableListOf<SchoolSubject>()
        val raw = preferences.getString("subjects", "[]") ?: "[]"

        return try {
            val array = JSONArray(raw)

            for (i in 0 until array.length()) {
                val item = array.getJSONObject(i)

                result.add(
                    SchoolSubject(
                        id = item.getString("id"),
                        name = item.getString("name"),
                        startTime = item.getString("startTime"),
                        endTime = item.getString("endTime"),
                        color = item.getLong("color")
                    )
                )
            }

            result
        } catch (_: Exception) {
            emptyList()
        }
    }

    fun saveReminders(reminders: List<Reminder>) {
        val array = JSONArray()

        reminders.forEach { reminder ->
            val item = JSONObject().apply {
                put("id", reminder.id)
                put("title", reminder.title)
                put("description", reminder.description)
                put("dateTimeMillis", reminder.dateTimeMillis)
                put("isCompleted", reminder.isCompleted)
            }
            array.put(item)
        }

        preferences.edit()
            .putString("reminders", array.toString())
            .apply()
    }

    fun loadReminders(): List<Reminder> {
        val result = mutableListOf<Reminder>()
        val raw = preferences.getString("reminders", "[]") ?: "[]"

        return try {
            val array = JSONArray(raw)

            for (i in 0 until array.length()) {
                val item = array.getJSONObject(i)

                result.add(
                    Reminder(
                        id = item.getString("id"),
                        title = item.getString("title"),
                        description = item.optString("description", ""),
                        dateTimeMillis = item.getLong("dateTimeMillis"),
                        isCompleted = item.optBoolean("isCompleted", false)
                    )
                )
            }

            result
        } catch (_: Exception) {
            emptyList()
        }
    }

    fun saveSettings(settings: AppSettings) {
        preferences.edit()
            .putString("language", settings.language)
            .putBoolean("darkMode", settings.isDarkMode)
            .putBoolean("automaticDarkMode", settings.isDarkModeAutomatic)
            .putBoolean("soundEnabled", settings.soundEnabled)
            .putString("calendarType", settings.calendarType)
            .apply()
    }

    fun loadSettings(): AppSettings {
        return AppSettings(
            language = preferences.getString("language", "en") ?: "en",
            isDarkMode = preferences.getBoolean("darkMode", false),
            isDarkModeAutomatic = preferences.getBoolean(
                "automaticDarkMode", true
            ),
            soundEnabled = preferences.getBoolean("soundEnabled", true),
            calendarType = preferences.getString("calendarType", "both")
                ?: "both"
        )
    }
}

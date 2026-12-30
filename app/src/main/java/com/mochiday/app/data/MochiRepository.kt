
package com.mochiday.app.data

import android.content.Context

class MochiRepository(context: Context) {

    private val storage = LocalStorage(context.applicationContext)

    fun getSubjects(): List<SchoolSubject> {
        return storage.loadSubjects()
    }

    fun addSubject(subject: SchoolSubject) {
        val subjects = storage.loadSubjects().toMutableList()
        subjects.add(subject)
        storage.saveSubjects(subjects)
    }

    fun updateSubject(updated: SchoolSubject) {
        val subjects = storage.loadSubjects().map { subject ->
            if (subject.id == updated.id) updated else subject
        }
        storage.saveSubjects(subjects)
    }

    fun deleteSubject(id: String) {
        val subjects = storage.loadSubjects().filterNot {
            it.id == id
        }
        storage.saveSubjects(subjects)
    }

    fun getReminders(): List<Reminder> {
        return storage.loadReminders()
    }

    fun addReminder(reminder: Reminder) {
        val reminders = storage.loadReminders().toMutableList()
        reminders.add(reminder)
        storage.saveReminders(reminders)
    }

    fun updateReminder(updated: Reminder) {
        val reminders = storage.loadReminders().map { reminder ->
            if (reminder.id == updated.id) updated else reminder
        }
        storage.saveReminders(reminders)
    }

    fun deleteReminder(id: String) {
        val reminders = storage.loadReminders().filterNot {
            it.id == id
        }
        storage.saveReminders(reminders)
    }

    fun getSettings(): AppSettings {
        return storage.loadSettings()
    }

    fun updateSettings(settings: AppSettings) {
        storage.saveSettings(settings)
    }
}

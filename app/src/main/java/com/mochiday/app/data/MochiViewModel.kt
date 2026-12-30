package com.mochiday.app.data

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MochiViewModel(application: Application) :
    AndroidViewModel(application) {

    private val repository = MochiRepository(application)

    private val _subjects = MutableStateFlow(repository.getSubjects())
    val subjects: StateFlow<List<SchoolSubject>> =
        _subjects.asStateFlow()

    private val _reminders = MutableStateFlow(repository.getReminders())
    val reminders: StateFlow<List<Reminder>> =
        _reminders.asStateFlow()

    private val _settings = MutableStateFlow(repository.getSettings())
    val settings: StateFlow<AppSettings> =
        _settings.asStateFlow()

    fun addSubject(subject: SchoolSubject) {
        viewModelScope.launch {
            repository.addSubject(subject)
            _subjects.value = repository.getSubjects()
        }
    }

    fun updateSubject(subject: SchoolSubject) {
        viewModelScope.launch {
            repository.updateSubject(subject)
            _subjects.value = repository.getSubjects()
        }
    }

    fun deleteSubject(id: String) {
        viewModelScope.launch {
            repository.deleteSubject(id)
            _subjects.value = repository.getSubjects()
        }
    }

    fun addReminder(reminder: Reminder) {
        viewModelScope.launch {
            repository.addReminder(reminder)
            _reminders.value = repository.getReminders()
        }
    }

    fun updateReminder(reminder: Reminder) {
        viewModelScope.launch {
            repository.updateReminder(reminder)
            _reminders.value = repository.getReminders()
        }
    }

    fun deleteReminder(id: String) {
        viewModelScope.launch {
            repository.deleteReminder(id)
            _reminders.value = repository.getReminders()
        }
    }

    fun updateSettings(settings: AppSettings) {
        viewModelScope.launch {
            repository.updateSettings(settings)
            _settings.value = repository.getSettings()
        }
    }
    }

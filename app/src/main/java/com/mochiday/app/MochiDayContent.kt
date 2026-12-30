package com.mochiday.app

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.mochiday.app.data.MochiViewModel
import com.mochiday.app.notifications.ReminderScheduler
import com.mochiday.app.ui.MochiScreen
import com.mochiday.app.ui.components.MochiBottomNavigation
import com.mochiday.app.ui.components.ScreenTransition
import com.mochiday.app.ui.screens.HomeScreen
import com.mochiday.app.ui.screens.SchoolScreen
import com.mochiday.app.ui.screens.ReminderScreen
import com.mochiday.app.ui.screens.TimerScreen
import com.mochiday.app.ui.screens.SettingsScreen

@Composable
fun MochiDayContent(
    viewModel: MochiViewModel,
    isPersian: Boolean
) {
    val context = LocalContext.current

    var currentScreen by remember {
        mutableStateOf(MochiScreen.HOME)
    }

    val subjects by viewModel.subjects.collectAsState()
    val reminders by viewModel.reminders.collectAsState()
    val settings by viewModel.settings.collectAsState()

    Scaffold(
        bottomBar = {
            MochiBottomNavigation(
                currentScreen = currentScreen,
                isPersian = isPersian,
                onScreenSelected = {
                    currentScreen = it
                }
            )
        }
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            ScreenTransition(
                targetState = currentScreen.name
            ) { screen ->

                when (MochiScreen.valueOf(screen)) {

                    MochiScreen.HOME -> {
                        HomeScreen(
                            isPersian = isPersian
                        )
                    }

                    MochiScreen.SCHOOL -> {
                        SchoolScreen(
                            subjects = subjects,
                            isPersian = isPersian,
                            onAddSubject = { subject ->
                                viewModel.addSubject(subject)
                            },
                            onDeleteSubject = { id ->
                                viewModel.deleteSubject(id)
                            }
                        )
                    }

                    MochiScreen.REMINDERS -> {
                        ReminderScreen(
                            reminders = reminders,
                            isPersian = isPersian,

                            onAddReminder = { reminder ->
                                viewModel.addReminder(reminder)

                                ReminderScheduler.schedule(
                                    context = context,
                                    notificationId = reminder.id.hashCode(),
                                    title = reminder.title,
                                    message = reminder.description,
                                    triggerAtMillis = reminder.dateTimeMillis
                                )
                            },

                            onDeleteReminder = { id ->
                                ReminderScheduler.cancel(
                                    context = context,
                                    notificationId = id.hashCode()
                                )

                                viewModel.deleteReminder(id)
                            },

                            onUpdateReminder = { reminder ->
                                if (reminder.isCompleted) {
                                    ReminderScheduler.cancel(
                                        context = context,
                                        notificationId = reminder.id.hashCode()
                                    )
                                } else {
                                    ReminderScheduler.schedule(
                                        context = context,
                                        notificationId = reminder.id.hashCode(),
                                        title = reminder.title,
                                        message = reminder.description,
                                        triggerAtMillis = reminder.dateTimeMillis
                                    )
                                }

                                viewModel.updateReminder(reminder)
                            }
                        )
                    }

                    MochiScreen.TIMER -> {
                        TimerScreen(
                            isPersian = isPersian
                        )
                    }

                    MochiScreen.SETTINGS -> {
                        SettingsScreen(
                            settings = settings,
                            onSettingsChange = {
                                viewModel.updateSettings(it)
                            },
                            isPersian = isPersian
                        )
                    }
                }
            }
        }
    }
}

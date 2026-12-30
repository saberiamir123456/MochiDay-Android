package com.mochiday.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mochiday.app.data.Reminder
import com.mochiday.app.ui.components.MochiCard
import java.util.UUID

@Composable
fun ReminderScreen(
    reminders: List<Reminder>,
    isPersian: Boolean,
    onAddReminder: (Reminder) -> Unit = {},
    onDeleteReminder: (String) -> Unit = {},
    onUpdateReminder: (Reminder) -> Unit = {}
) {
    var showDialog by remember { mutableStateOf(false) }
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (isPersian) "یادآورها 🔔" else "Reminders 🔔",
                style = MaterialTheme.typography.headlineMedium
            )

            FloatingActionButton(
                onClick = {
                    title = ""
                    description = ""
                    showDialog = true
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add reminder"
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (reminders.isEmpty()) {
            MochiCard {
                Text(
                    text = if (isPersian)
                        "هنوز یادآوری‌ای نداری. یک یادآور جدید بساز!"
                    else
                        "You have no reminders yet. Add one!",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        } else {
            reminders.forEach { reminder ->
                MochiCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = reminder.title,
                                style = MaterialTheme.typography.titleLarge
                            )

                            if (reminder.description.isNotBlank()) {
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = reminder.description,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Checkbox(
                                    checked = reminder.isCompleted,
                                    onCheckedChange = {
                                        onUpdateReminder(
                                            reminder.copy(isCompleted = it)
                                        )
                                    }
                                )

                                Text(
                                    text = if (reminder.isCompleted)
                                        if (isPersian) "انجام شد" else "Completed"
                                    else
                                        if (isPersian) "در انتظار" else "Pending"
                                )
                            }
                        }

                        IconButton(
                            onClick = {
                                onDeleteReminder(reminder.id)
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Delete reminder"
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = {
                showDialog = false
            },
            title = {
                Text(
                    if (isPersian) "یادآور جدید" else "New reminder"
                )
            },
            text = {
                Column {
                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        label = {
                            Text(if (isPersian) "عنوان" else "Title")
                        },
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = description,
                        onValueChange = { description = it },
                        label = {
                            Text(if (isPersian) "توضیحات" else "Description")
                        }
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = if (isPersian)
                            "فعلاً زمان یادآور یک دقیقه بعد از ساخت تنظیم می‌شود."
                        else
                            "For now, the reminder is set for one minute after creation.",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (title.isNotBlank()) {
                            onAddReminder(
                                Reminder(
                                    id = UUID.randomUUID().toString(),
                                    title = title.trim(),
                                    description = description.trim(),
                                    dateTimeMillis =
                                        System.currentTimeMillis() + 60_000L,
                                    isCompleted = false
                                )
                            )
                            showDialog = false
                        }
                    }
                ) {
                    Text(if (isPersian) "ذخیره" else "Save")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDialog = false
                    }
                ) {
                    Text(if (isPersian) "لغو" else "Cancel")
                }
            }
        )
    }
}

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
import com.mochiday.app.data.SchoolSubject
import com.mochiday.app.ui.components.MochiCard
import java.util.UUID

@Composable
fun SchoolScreen(
    subjects: List<SchoolSubject>,
    isPersian: Boolean,
    onAddSubject: (SchoolSubject) -> Unit = {},
    onDeleteSubject: (String) -> Unit = {}
) {
    var showDialog by remember { mutableStateOf(false) }
    var name by remember { mutableStateOf("") }
    var startTime by remember { mutableStateOf("08:00") }
    var endTime by remember { mutableStateOf("09:00") }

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
                text = if (isPersian) "برنامه مدرسه 📚"
                else "School Schedule 📚",
                style = MaterialTheme.typography.headlineMedium
            )

            FloatingActionButton(
                onClick = { showDialog = true }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }

        Spacer(Modifier.height(20.dp))

        if (subjects.isEmpty()) {
            MochiCard {
                Text(
                    if (isPersian) "هنوز درسی اضافه نکردی."
                    else "No subjects added yet."
                )
            }
        } else {
            subjects.forEach { subject ->
                MochiCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                subject.name,
                                style = MaterialTheme.typography.titleLarge
                            )
                            Text("${subject.startTime} - ${subject.endTime}")
                        }

                        IconButton(
                            onClick = { onDeleteSubject(subject.id) }
                        ) {
                            Icon(
                                Icons.Default.Delete,
                                contentDescription = "Delete"
                            )
                        }
                    }
                }

                Spacer(Modifier.height(12.dp))
            }
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = {
                Text(if (isPersian) "افزودن درس" else "Add subject")
            },
            text = {
                Column {
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = {
                            Text(if (isPersian) "نام درس" else "Subject name")
                        },
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = startTime,
                        onValueChange = { startTime = it },
                        label = {
                            Text(if (isPersian) "زمان شروع" else "Start time")
                        },
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = endTime,
                        onValueChange = { endTime = it },
                        label = {
                            Text(if (isPersian) "زمان پایان" else "End time")
                        },
                        singleLine = true
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (name.isNotBlank()) {
                            onAddSubject(
                                SchoolSubject(
                                    id = UUID.randomUUID().toString(),
                                    name = name.trim(),
                                    startTime = startTime,
                                    endTime = endTime,
                                    color = 0xFFC9B6F0
                                )
                            )

                            name = ""
                            startTime = "08:00"
                            endTime = "09:00"
                            showDialog = false
                        }
                    }
                ) {
                    Text(if (isPersian) "ذخیره" else "Save")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showDialog = false }
                ) {
                    Text(if (isPersian) "لغو" else "Cancel")
                }
            }
        )
    }
}

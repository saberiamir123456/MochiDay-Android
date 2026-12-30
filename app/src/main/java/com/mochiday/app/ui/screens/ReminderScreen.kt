
package com.mochiday.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mochiday.app.data.Reminder
import com.mochiday.app.ui.components.MochiCard

@Composable
fun ReminderScreen(
    reminders: List<Reminder>,
    isPersian: Boolean
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = if (isPersian) "یادآورها 🔔" else "Reminders 🔔",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (reminders.isEmpty()) {
            MochiCard {
                Text(
                    text = if (isPersian)
                        "هنوز یادآوری‌ای نداری."
                    else
                        "You have no reminders yet.",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        } else {
            reminders.forEach { reminder ->
                MochiCard {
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

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = if (reminder.isCompleted)
                            if (isPersian) "انجام شد ✓" else "Completed ✓"
                        else
                            if (isPersian) "در انتظار" else "Pending",
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

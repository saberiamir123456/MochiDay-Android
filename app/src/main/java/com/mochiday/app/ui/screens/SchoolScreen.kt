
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
import com.mochiday.app.data.SchoolSubject
import com.mochiday.app.ui.components.MochiCard

@Composable
fun SchoolScreen(
    subjects: List<SchoolSubject>,
    isPersian: Boolean
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = if (isPersian) "برنامه مدرسه 📚" else "School Schedule 📚",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (subjects.isEmpty()) {
            MochiCard {
                Text(
                    text = if (isPersian)
                        "هنوز درسی اضافه نکردی."
                    else
                        "No subjects added yet.",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        } else {
            subjects.forEach { subject ->
                MochiCard {
                    Text(
                        text = subject.name,
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "${subject.startTime} - ${subject.endTime}",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}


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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mochiday.app.data.CalendarUtils
import com.mochiday.app.ui.components.MochiCard
import java.time.LocalDate

@Composable
fun HomeScreen(
    isPersian: Boolean
) {
    val today = LocalDate.now()
    val dateText = CalendarUtils.formatBoth(today)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = if (isPersian) "سلام! روزت بخیر 🌸" else "Hello! Have a lovely day 🌸",
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = dateText,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "🐱",
            style = MaterialTheme.typography.displayLarge
        )

        Text(
            text = "Mochi",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(24.dp))

        MochiCard {
            Text(
                text = if (isPersian) "برنامه امروز" else "Today's plan",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = if (isPersian)
                    "هنوز برنامه‌ای اضافه نکردی."
                else
                    "You haven't added anything yet.",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

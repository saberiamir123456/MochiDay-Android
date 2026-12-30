
package com.mochiday.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import androidx.compose.runtime.mutableStateOf
@Composable
fun TimerScreen(isPersian: Boolean) {
    var selectedMinutes by remember { mutableIntStateOf(25) }
    var remainingSeconds by remember { mutableIntStateOf(25 * 60) }
    var isRunning by remember { mutableStateOf(false) }

    LaunchedEffect(isRunning) {
        while (isRunning && remainingSeconds > 0) {
            delay(1000)
            remainingSeconds--
        }
        if (remainingSeconds == 0) {
            isRunning = false
        }
    }

    val minutes = remainingSeconds / 60
    val seconds = remainingSeconds % 60

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = if (isPersian) "ساعت‌شنی ⏳" else "Focus Timer ⏳",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "%02d:%02d".format(minutes, seconds),
            style = MaterialTheme.typography.displayLarge
        )

        Spacer(modifier = Modifier.height(24.dp))

        if (!isRunning) {
            Text(
                text = if (isPersian) "انتخاب زمان" else "Choose duration",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(12.dp))

            listOf(5, 10, 15, 25, 30, 50).forEach { value ->
                OutlinedButton(
                    onClick = {
                        selectedMinutes = value
                        remainingSeconds = value * 60
                    }
                ) {
                    Text("$value ${if (isPersian) "دقیقه" else "min"}")
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = { isRunning = true }
            ) {
                Text(if (isPersian) "شروع" else "Start")
            }
        } else {
            Button(
                onClick = { isRunning = false }
            ) {
                Text(if (isPersian) "توقف" else "Pause")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = {
                isRunning = false
                remainingSeconds = selectedMinutes * 60
            }
        ) {
            Text(if (isPersian) "شروع دوباره" else "Reset")
        }
    }
}

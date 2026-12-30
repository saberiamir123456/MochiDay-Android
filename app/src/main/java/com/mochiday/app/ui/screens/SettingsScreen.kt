
package com.mochiday.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mochiday.app.data.AppSettings
import com.mochiday.app.ui.components.MochiCard

@Composable
fun SettingsScreen(
    settings: AppSettings,
    onSettingsChange: (AppSettings) -> Unit,
    isPersian: Boolean
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = if (isPersian) "تنظیمات ⚙️" else "Settings ⚙️",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        MochiCard {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(if (isPersian) "حالت تاریک" else "Dark mode")

                Switch(
                    checked = settings.isDarkMode,
                    onCheckedChange = {
                        onSettingsChange(
                            settings.copy(
                                isDarkMode = it,
                                isDarkModeAutomatic = false
                            )
                        )
                    }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(if (isPersian) "صدای برنامه" else "App sounds")

                Switch(
                    checked = settings.soundEnabled,
                    onCheckedChange = {
                        onSettingsChange(
                            settings.copy(soundEnabled = it)
                        )
                    }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = if (isPersian) "زبان برنامه" else "App language",
                style = MaterialTheme.typography.titleMedium
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                androidx.compose.material3.OutlinedButton(
                    onClick = {
                        onSettingsChange(settings.copy(language = "en"))
                    }
                ) {
                    Text("English")
                }

                androidx.compose.material3.OutlinedButton(
                    onClick = {
                        onSettingsChange(settings.copy(language = "fa"))
                    }
                ) {
                    Text("فارسی")
                }
            }
        }
    }
}

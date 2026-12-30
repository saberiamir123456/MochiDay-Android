
package com.mochiday.app.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.HourglassEmpty
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import com.mochiday.app.ui.MochiScreen

@Composable
fun MochiBottomNavigation(
    currentScreen: MochiScreen,
    isPersian: Boolean,
    onScreenSelected: (MochiScreen) -> Unit
) {
    val items = listOf(
        Triple(MochiScreen.HOME, Icons.Default.Home, "Home" to "خانه"),
        Triple(MochiScreen.SCHOOL, Icons.Default.School, "School" to "مدرسه"),
        Triple(MochiScreen.REMINDERS, Icons.Default.Notifications, "Reminders" to "یادآورها"),
        Triple(MochiScreen.TIMER, Icons.Default.HourglassEmpty, "Timer" to "تایمر"),
        Triple(MochiScreen.SETTINGS, Icons.Default.Settings, "Settings" to "تنظیمات")
    )

    NavigationBar {
        items.forEach { (screen, icon, labels) ->
            NavigationBarItem(
                selected = currentScreen == screen,
                onClick = { onScreenSelected(screen) },
                icon = {
                    Icon(
                        imageVector = icon,
                        contentDescription = labels.first
                    )
                },
                label = {
                    Text(if (isPersian) labels.second else labels.first)
                }
            )
        }
    }
}

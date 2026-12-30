
package com.mochiday.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Lavender = Color(0xFFC9B6F0)
private val Pink = Color(0xFFEFC4DC)
private val Cream = Color(0xFFFFF1DE)
private val Ink = Color(0xFF393047)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MochiDayApp()
        }
    }
}

@Composable
fun MochiDayApp() {
    var darkMode by remember { mutableStateOf(false) }
    var english by remember { mutableStateOf(true) }
    var selectedPage by remember { mutableIntStateOf(0) }

    val background = if (darkMode) Color(0xFF211D2B) else Color(0xFFFAF8FC)
    val surface = if (darkMode) Color(0xFF332D40) else Color.White
    val textColor = if (darkMode) Color(0xFFF7F0FF) else Ink

    MaterialTheme(
        colorScheme = if (darkMode) darkColorScheme(
            primary = Lavender,
            secondary = Pink,
            background = background,
            surface = surface
        ) else lightColorScheme(
            primary = Color(0xFF9B80CF),
            secondary = Pink,
            background = background,
            surface = surface
        )
    ) {
        Scaffold(
            containerColor = background,
            bottomBar = {
                NavigationBar(
                    containerColor = surface
                ) {
                    val labels = if (english)
                        listOf("Home", "School", "Reminders", "Timer", "Settings")
                    else
                        listOf("خانه", "مدرسه", "یادآورها", "تایمر", "تنظیمات")

                    val icons = listOf(
                        Icons.Default.Home,
                        Icons.Default.School,
                        Icons.Default.Notifications,
                        Icons.Default.HourglassEmpty,
                        Icons.Default.Settings
                    )

                    labels.forEachIndexed { index, label ->
                        NavigationBarItem(
                            selected = selectedPage == index,
                            onClick = { selectedPage = index },
                            icon = {
                                Icon(icons[index], contentDescription = label)
                            },
                            label = {
                                Text(label, fontSize = 10.sp)
                            }
                        )
                    }
                }
            }
        ) { padding ->
            AnimatedContent(
                targetState = selectedPage,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                transitionSpec = {
                    (fadeIn() + slideInHorizontally { it / 12 }) togetherWith
                    (fadeOut() + slideOutHorizontally { -it / 12 })
                },
                label = "PageTransition"
            ) { page ->
                when (page) {
                    0 -> HomeScreen(english, textColor, surface)
                    1 -> SimpleScreen(
                        if (english) "School Schedule" else "برنامه مدرسه",
                        if (english) "Your weekly lessons" else "برنامه هفتگی درس‌ها",
                        textColor,
                        surface
                    )
                    2 -> SimpleScreen(
                        if (english) "Reminders" else "یادآورها",
                        if (english) "Your reminders will appear here" else "یادآورهای تو اینجا نمایش داده می‌شوند",
                        textColor,
                        surface
                    )
                    3 -> SimpleScreen(
                        if (english) "Hourglass Timer" else "ساعت‌شنی",
                        if (english) "Choose your focus time" else "زمان تمرکزت را انتخاب کن",
                        textColor,
                        surface
                    )
                    else -> SettingsScreen(
                        english,
                        { english = it },
                        darkMode,
                        { darkMode = it },
                        textColor,
                        surface
                    )
                }
            }
        }
    }
}

@Composable
fun HomeScreen(
    english: Boolean,
    textColor: Color,
    surface: Color
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(22.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Text(
            "MochiDay",
            fontSize = 29.sp,
            fontWeight = FontWeight.Bold,
            color = textColor
        )

        Text(
            if (english) "A little day, a little magic ✨"
            else "یک روز قشنگ با موچی ✨",
            color = textColor,
            fontSize = 15.sp
        )

        Card(
            colors = CardDefaults.cardColors(containerColor = Lavender),
            shape = RoundedCornerShape(28.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("🐱", fontSize = 76.sp)
                Text(
                    "Mochi",
                    color = Ink,
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    if (english) "Welcome back!"
                    else "خوش برگشتی!",
                    color = Ink
                )
            }
        }

        Text(
            if (english) "Your day" else "برنامه امروز",
            color = textColor,
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold
        )

        Card(
            colors = CardDefaults.cardColors(containerColor = surface),
            shape = RoundedCornerShape(22.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                if (english) "Your tasks and reminders will appear here."
                else "کارها و یادآورهای تو اینجا نمایش داده می‌شوند.",
                modifier = Modifier.padding(20.dp),
                color = textColor
            )
        }
    }
}

@Composable
fun SimpleScreen(
    title: String,
    subtitle: String,
    textColor: Color,
    surface: Color
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(22.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Text(
            title,
            color = textColor,
            fontSize = 27.sp,
            fontWeight = FontWeight.Bold
        )

        Card(
            colors = CardDefaults.cardColors(containerColor = surface),
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                subtitle,
                modifier = Modifier.padding(22.dp),
                color = textColor
            )
        }
    }
}

@Composable
fun SettingsScreen(
    english: Boolean,
    onLanguageChange: (Boolean) -> Unit,
    darkMode: Boolean,
    onDarkChange: (Boolean) -> Unit,
    textColor: Color,
    surface: Color
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(22.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Text(
            if (english) "Settings" else "تنظیمات",
            fontSize = 27.sp,
            fontWeight = FontWeight.Bold,
            color = textColor
        )

        Card(
            colors = CardDefaults.cardColors(containerColor = surface),
            shape = RoundedCornerShape(22.dp)
        ) {
            Column(Modifier.padding(18.dp)) {
                Text(
                    if (english) "Language" else "زبان",
                    color = textColor
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("فارسی", color = textColor)
                    Spacer(Modifier.width(12.dp))
                    Switch(
                        checked = english,
                        onCheckedChange = onLanguageChange
                    )
                    Spacer(Modifier.width(12.dp))
                    Text("English", color = textColor)
                }

                HorizontalDivider()

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        if (english) "Dark mode" else "حالت تاریک",
                        color = textColor
                    )
                    Switch(
                        checked = darkMode,
                        onCheckedChange = onDarkChange
                    )
                }
            }
        }
    }
}

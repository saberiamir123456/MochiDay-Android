
package com.mochiday.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = MochiColors.Lavender,
    secondary = MochiColors.Pink,
    tertiary = MochiColors.Cream,
    background = MochiColors.Cream,
    surface = MochiColors.White,
    onPrimary = MochiColors.Ink,
    onSecondary = MochiColors.Ink,
    onBackground = MochiColors.Ink,
    onSurface = MochiColors.Ink
)

private val DarkColors = darkColorScheme(
    primary = MochiColors.Lavender,
    secondary = MochiColors.Pink,
    tertiary = MochiColors.LightLavender,
    background = MochiColors.DarkBackground,
    surface = MochiColors.DarkSurface,
    onPrimary = MochiColors.Ink,
    onSecondary = MochiColors.Ink,
    onBackground = MochiColors.DarkText,
    onSurface = MochiColors.DarkText
)

@Composable
fun MochiDayTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = MochiTypography,
        content = content
    )
}


package com.mochiday.app.ui.theme

import androidx.compose.ui.graphics.Color

object MochiColors {
    val Lavender = Color(0xFFC9B6F0)
    val LightLavender = Color(0xFFE9DFF9)
    val Pink = Color(0xFFEFC4DC)
    val LightPink = Color(0xFFF9E5EF)
    val Cream = Color(0xFFFFF1DE)
    val White = Color(0xFFFFFFFF)

    val Ink = Color(0xFF393047)
    val SoftInk = Color(0xFF756D80)
    val DarkBackground = Color(0xFF211D2B)
    val DarkSurface = Color(0xFF302A3B)
    val DarkText = Color(0xFFF5EFFA)
}

object MochiThemeColors {
    fun light() = MochiColors

    fun dark() = MochiColors
}

package com.example.travelbuddy.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColors = darkColorScheme(
    primary = NeonPink,
    secondary = NeonBlue,
    background = DarkBg,
    surface = GlassWhite
)

@Composable
fun TravelBuddyTheme(content: @Composable () -> Unit) {
    val colors = DarkColors
    MaterialTheme(
        colorScheme = colors,
        typography = Typography,
        content = content
    )
}

package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val SunBlasterColorScheme = darkColorScheme(
    primary = ClassicGold,
    onPrimary = Color(0xFF1F1200),
    secondary = ChallengeMagenta,
    onSecondary = Color.White,
    tertiary = TimeCyan,
    onTertiary = Color(0xFF04222D),
    background = HomeBgMid,
    onBackground = Color.White,
    surface = HomePanelBg,
    onSurface = Color.White,
    surfaceVariant = SecondaryPurpleBtn,
    onSurfaceVariant = Color(0xFFE3D8F8),
)

@Composable
fun SunBlasterTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = SunBlasterColorScheme,
        typography = AppTypography,
        content = content,
    )
}

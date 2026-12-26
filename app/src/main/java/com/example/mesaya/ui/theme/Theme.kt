package com.example.mesaya.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val MesaYaColorScheme = darkColorScheme(
    primary = Color(0xFFD8B4FE),
    onPrimary = Color(0xFF241039),

    secondary = Color(0xFFA78BFA),
    onSecondary = Color(0xFF211B2E),

    tertiary = Color(0xFFE9D5FF),

    background = Color(0xFF121018),
    onBackground = Color(0xFFF5F0FC),

    surface = Color(0xFF211B2E),
    onSurface = Color(0xFFF5F0FC),

    surfaceVariant = Color(0xFF30263F),
    onSurfaceVariant = Color(0xFFD7CFE2),

    outline = Color(0xFF927DAE),

    error = Color(0xFFFCA5A5),
    onError = Color(0xFF450A0A)
)

@Composable
fun MesaYaTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = MesaYaColorScheme,
        typography = Typography,
        content = content
    )
}
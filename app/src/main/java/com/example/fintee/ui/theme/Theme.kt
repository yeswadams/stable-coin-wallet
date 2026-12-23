package com.example.fintee.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = FinteeBlue,
    onPrimary = Color.White,
    primaryContainer = FinteeBlueLight,
    onPrimaryContainer = FinteeNavy,

    secondary = LightSecondary,
    onSecondary = Color.White,

    background = LightBackground,
    onBackground = LightOnBackground,

    surface = LightSurface,
    onSurface = LightOnSurface,

    surfaceVariant = Color(0xFFEDF2F8),
    onSurfaceVariant = LightSecondary,

    outline = LightOutline,


    error = FinteeError,
    onError = Color.White

)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF8AB4FF),
    onPrimary = Color(0xFF003062),
    primaryContainer = Color(0xFF174A87),
    onPrimaryContainer = Color(0xFFD8E6FF),

    secondary = DarkSecondary,
    onSecondary = Color(0xFF172337),

    background = DarkBackground,
    onBackground = DarkOnBackground,

    surface = DarkSurface,
    onSurface = DarkOnSurface,

    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkSecondary,

    outline = DarkOutline,

    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005)
)

@Composable
fun FinteeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
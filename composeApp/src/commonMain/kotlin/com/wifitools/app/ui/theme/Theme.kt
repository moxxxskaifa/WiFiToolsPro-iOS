package com.wifitools.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = DeepNavy,
    onPrimary = CardLight,
    primaryContainer = Teal200,
    secondary = Teal500,
    secondaryContainer = Teal200,
    background = SurfaceLight,
    surface = CardLight,
    surfaceVariant = SurfaceVariantLight,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    onSurfaceVariant = TextSecondary,
    outline = DividerLight,
    error = Error
)

private val DarkColorScheme = darkColorScheme(
    primary = Teal400,
    onPrimary = CardDark,
    primaryContainer = Teal500,
    secondary = Teal200,
    background = SurfaceDark,
    surface = CardDark,
    onBackground = TextOnDark,
    onSurface = TextOnDark,
    onSurfaceVariant = TextSecondary,
    error = Error
)

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}

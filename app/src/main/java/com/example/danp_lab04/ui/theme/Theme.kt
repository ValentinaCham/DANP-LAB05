package com.example.danp_lab04.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

enum class AppThemeMode { BLUE, GREEN, PURPLE, ORANGE }

private val PurpleColorScheme = lightColorScheme(
    primary = LuminaPrimary,
    onPrimary = LuminaOnPrimary,
    primaryContainer = LuminaPrimaryContainer,
    onPrimaryContainer = LuminaOnPrimaryContainer,
    secondary = LuminaSecondary,
    onSecondary = LuminaOnSecondary,
    secondaryContainer = LuminaSecondaryContainer,
    onSecondaryContainer = LuminaOnSecondaryContainer,
    background = LuminaBackground,
    onBackground = LuminaOnBackground,
    surface = LuminaSurface,
    onSurface = LuminaOnSurface,
    surfaceVariant = LuminaSurfaceVariant,
    onSurfaceVariant = LuminaOnSurfaceVariant,
    outline = LuminaOutline,
    outlineVariant = LuminaOutlineVariant
)

private val BlueColorScheme = PurpleColorScheme.copy(
    primary = BluePrimary,
    primaryContainer = BluePrimaryContainer,
    onPrimaryContainer = BlueOnPrimaryContainer
)

private val GreenColorScheme = PurpleColorScheme.copy(
    primary = GreenPrimary,
    primaryContainer = GreenPrimaryContainer,
    onPrimaryContainer = GreenOnPrimaryContainer
)

private val OrangeColorScheme = PurpleColorScheme.copy(
    primary = OrangePrimary,
    primaryContainer = OrangePrimaryContainer,
    onPrimaryContainer = OrangeOnPrimaryContainer,
    background = OrangeBackground,
    surface = OrangeSurface
)

@Composable
fun ModularStoreTheme(
    themeMode: AppThemeMode,
    content: @Composable () -> Unit
) {
    val colorScheme = when (themeMode) {
        AppThemeMode.PURPLE -> PurpleColorScheme
        AppThemeMode.BLUE -> BlueColorScheme
        AppThemeMode.GREEN -> GreenColorScheme
        AppThemeMode.ORANGE -> OrangeColorScheme
    }

    val typography = if (themeMode == AppThemeMode.ORANGE) LuminaTypographySerif else LuminaTypography

    MaterialTheme(
        colorScheme = colorScheme,
        typography = typography,
        content = content
    )
}

// Keep DANPlab04Theme for compatibility if needed by MainActivity
@Composable
fun DANPlab04Theme(
    content: @Composable () -> Unit
) {
    ModularStoreTheme(themeMode = AppThemeMode.PURPLE, content = content)
}

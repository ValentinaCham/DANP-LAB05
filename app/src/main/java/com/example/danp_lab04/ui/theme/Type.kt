package com.example.danp_lab04.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val LuminaTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Bold,
        fontSize = 40.sp,
        lineHeight = 48.sp,
        letterSpacing = (-0.02).sp
    ),
    headlineLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp,
        lineHeight = 40.sp,
        letterSpacing = (-0.01).sp
    ),
    headlineMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 28.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 18.sp,
        lineHeight = 28.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp
    ),
    labelLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.28.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp
    )
)

val LuminaTypographySerif = Typography(
    displayLarge = LuminaTypography.displayLarge.copy(fontFamily = FontFamily.Serif),
    headlineLarge = LuminaTypography.headlineLarge.copy(fontFamily = FontFamily.Serif),
    headlineMedium = LuminaTypography.headlineMedium.copy(fontFamily = FontFamily.Serif),
    bodyLarge = LuminaTypography.bodyLarge.copy(fontFamily = FontFamily.Serif),
    bodyMedium = LuminaTypography.bodyMedium.copy(fontFamily = FontFamily.Serif),
    labelLarge = LuminaTypography.labelLarge.copy(fontFamily = FontFamily.Serif),
    labelSmall = LuminaTypography.labelSmall.copy(fontFamily = FontFamily.Serif)
)

// Backwards compatibility if needed
val Typography = LuminaTypography
val TypographyOrange = LuminaTypographySerif

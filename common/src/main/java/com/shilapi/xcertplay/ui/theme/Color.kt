package com.shilapi.xcertplay.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/*
 * Lavender design system colour roles (MD3 TonalSpot from seed #A898DC).
 * Light uses tone 40/100/90/10, dark uses tone 80/20/30/90. UI code references roles only.
 */

internal val LavenderLight: ColorScheme = lightColorScheme(
    primary = Color(0xFF0062CC),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFDCEBFF),
    onPrimaryContainer = Color(0xFF0B1B33),
    inversePrimary = Color(0xFF64AEFF),
    secondary = Color(0xFF505A6B),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFE1E6EF),
    onSecondaryContainer = Color(0xFF111722),
    tertiary = Color(0xFF864D5E),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFFFD9E2),
    onTertiaryContainer = Color(0xFF3A071B),
    error = Color(0xFFBA1929),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF3F0400),
    background = Color(0xFFF2F3F7),
    onBackground = Color(0xFF101216),
    surface = Color(0xFFF2F3F7),
    onSurface = Color(0xFF101216),
    surfaceVariant = Color(0xFFE3E5EC),
    onSurfaceVariant = Color(0xFF454B57),
    surfaceTint = Color(0xFF0062CC),
    inverseSurface = Color(0xFF313035),
    inverseOnSurface = Color(0xFFF2F0F7),
    outline = Color(0xFF737A87),
    outlineVariant = Color(0xFFCDD1DA),
    scrim = Color(0xFF000002),
    surfaceBright = Color(0xFFF9FAFC),
    surfaceDim = Color(0xFFD9DBE2),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF8F9FB),
    surfaceContainer = Color(0xFFFFFFFF),
    surfaceContainerHigh = Color(0xFFECEEF3),
    surfaceContainerHighest = Color(0xFFE3E5EC),
)

internal val LavenderDark: ColorScheme = darkColorScheme(
    primary = Color(0xFF64AEFF),
    onPrimary = Color(0xFF00264D),
    primaryContainer = Color(0xFF12345C),
    onPrimaryContainer = Color(0xFFE5F0FF),
    inversePrimary = Color(0xFF0062CC),
    secondary = Color(0xFFB8C2D4),
    onSecondary = Color(0xFF332D44),
    secondaryContainer = Color(0xFF2A303C),
    onSecondaryContainer = Color(0xFFE6EAF2),
    tertiary = Color(0xFFF6B5C6),
    onTertiary = Color(0xFF521F30),
    tertiaryContainer = Color(0xFF6C3646),
    onTertiaryContainer = Color(0xFFFFD9E2),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF68000F),
    errorContainer = Color(0xFF93001A),
    onErrorContainer = Color(0xFFFFDAD6),
    background = Color(0xFF07090F),
    onBackground = Color(0xFFF2F4F8),
    surface = Color(0xFF07090F),
    onSurface = Color(0xFFF2F4F8),
    surfaceVariant = Color(0xFF2C303A),
    onSurfaceVariant = Color(0xFFBCC3D0),
    surfaceTint = Color(0xFF64AEFF),
    inverseSurface = Color(0xFFE4E1E9),
    inverseOnSurface = Color(0xFF313035),
    outline = Color(0xFF8A92A1),
    outlineVariant = Color(0xFF3A404C),
    scrim = Color(0xFF000002),
    surfaceBright = Color(0xFF323744),
    surfaceDim = Color(0xFF07090F),
    surfaceContainerLowest = Color(0xFF040509),
    surfaceContainerLow = Color(0xFF10131A),
    surfaceContainer = Color(0xFF171B23),
    surfaceContainerHigh = Color(0xFF222732),
    surfaceContainerHighest = Color(0xFF2C313D),
)

/** Extended semantic roles that Material 3 does not carry: success and warning. */
@Immutable
data class LavenderExtendedColors(
    val success: Color,
    val onSuccess: Color,
    val successContainer: Color,
    val onSuccessContainer: Color,
    val warning: Color,
    val onWarning: Color,
    val warningContainer: Color,
    val onWarningContainer: Color,
)

internal val LavenderExtendedLight = LavenderExtendedColors(
    success = Color(0xFF236A4B),
    onSuccess = Color(0xFFFFFFFF),
    successContainer = Color(0xFFA9F2CC),
    onSuccessContainer = Color(0xFF002113),
    warning = Color(0xFF88510F),
    onWarning = Color(0xFFFFFFFF),
    warningContainer = Color(0xFFFFDCBF),
    onWarningContainer = Color(0xFF2A1800),
)

internal val LavenderExtendedDark = LavenderExtendedColors(
    success = Color(0xFF8ED5B1),
    onSuccess = Color(0xFF003823),
    successContainer = Color(0xFF005235),
    onSuccessContainer = Color(0xFFA9F2CC),
    warning = Color(0xFFFEB874),
    onWarning = Color(0xFF492900),
    warningContainer = Color(0xFF6A3C00),
    onWarningContainer = Color(0xFFFFDCBF),
)

val LocalExtendedColors = staticCompositionLocalOf { LavenderExtendedLight }

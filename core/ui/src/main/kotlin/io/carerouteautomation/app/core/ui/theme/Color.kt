package io.carerouteautomation.app.core.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * Raw brand palette, taken from carerouteautomation.io.
 * Never use these directly in screens: use MaterialTheme.colorScheme or LocalBrandColors,
 * so light/dark and contrast rules are applied automatically.
 */
internal object BrandPalette {
    val Navy900 = Color(0xFF040C17)
    val Navy850 = Color(0xFF06111F)
    val Navy800 = Color(0xFF0B1F3A) // brand primary
    val Navy750 = Color(0xFF0C1B30)
    val Navy700 = Color(0xFF0D2437)
    val Navy600 = Color(0xFF1A3556)

    val Teal700 = Color(0xFF0A7A70) // accessible teal for text/buttons on light (5.2:1 on white)
    val Teal500 = Color(0xFF0FB5A6) // brand accent: decoration, icons, charts only on light
    val Teal400 = Color(0xFF14C7B7)
    val Teal300 = Color(0xFF4FE3D4) // primary accent on dark (12:1 on #06111F)
    val Teal200 = Color(0xFF7FE9DE)
    val Teal100 = Color(0xFFB8F3EC)
    val Teal50 = Color(0xFFE8FAF7)

    val Mint25 = Color(0xFFF2FBFA)
    val Slate50 = Color(0xFFF8FAFC)
    val Slate200 = Color(0xFFCBD5E1)
    val Slate300 = Color(0xFFBCCAD9)
    val Slate400 = Color(0xFFAFC3D6)
    val Slate450 = Color(0xFF8FA1B6)
    val Slate500 = Color(0xFF64748B) // 4.8:1 on white: used for input outlines
    val Slate700 = Color(0xFF334155)

    val Red700 = Color(0xFFB3261E)
    val Red100 = Color(0xFFF9DEDC)
    val Red300 = Color(0xFFFFB4AB)
    val Red900 = Color(0xFF690005)

    val Amber700 = Color(0xFF8A5300)
    val Amber100 = Color(0xFFFFE8C7)
    val Amber300 = Color(0xFFFFC66B)

    val White = Color(0xFFFFFFFF)
}

/**
 * Material 3 mapping.
 * - primary   = the action colour (filled CTA buttons). Teal, so the main CTA stands out from navy brand surfaces.
 * - secondary = brand navy (light) / soft slate (dark), for headers and secondary buttons.
 * - tertiary  = bright brand teal for highlights and charts.
 */
val LightColors: ColorScheme = lightColorScheme(
    primary = BrandPalette.Teal700,
    onPrimary = BrandPalette.White,
    primaryContainer = BrandPalette.Teal50,
    onPrimaryContainer = BrandPalette.Navy800,
    inversePrimary = BrandPalette.Teal300,
    secondary = BrandPalette.Navy800,
    onSecondary = BrandPalette.White,
    secondaryContainer = Color(0xFFDCE6F2),
    onSecondaryContainer = BrandPalette.Navy800,
    tertiary = BrandPalette.Teal500,
    onTertiary = BrandPalette.Navy800,
    tertiaryContainer = BrandPalette.Teal100,
    onTertiaryContainer = BrandPalette.Navy800,
    background = BrandPalette.Slate50,
    onBackground = BrandPalette.Navy800,
    surface = BrandPalette.White,
    onSurface = BrandPalette.Navy800,
    surfaceVariant = BrandPalette.Teal50,
    onSurfaceVariant = BrandPalette.Slate700,
    surfaceTint = BrandPalette.Teal700,
    inverseSurface = BrandPalette.Navy800,
    inverseOnSurface = BrandPalette.Mint25,
    error = BrandPalette.Red700,
    onError = BrandPalette.White,
    errorContainer = BrandPalette.Red100,
    onErrorContainer = BrandPalette.Red900,
    outline = BrandPalette.Slate500,
    outlineVariant = BrandPalette.Slate200,
    scrim = Color(0xFF000000),
    surfaceBright = BrandPalette.White,
    surfaceDim = Color(0xFFE2E8EF),
    surfaceContainerLowest = BrandPalette.White,
    surfaceContainerLow = BrandPalette.Mint25,
    surfaceContainer = Color(0xFFEFF6F7),
    surfaceContainerHigh = Color(0xFFEAF6F8),
    surfaceContainerHighest = Color(0xFFE1EEF0),
)

val DarkColors: ColorScheme = darkColorScheme(
    primary = BrandPalette.Teal300,
    onPrimary = BrandPalette.Navy850,
    primaryContainer = Color(0xFF0F4A47),
    onPrimaryContainer = BrandPalette.Teal100,
    inversePrimary = BrandPalette.Teal700,
    secondary = BrandPalette.Slate400,
    onSecondary = BrandPalette.Navy850,
    secondaryContainer = BrandPalette.Navy600,
    onSecondaryContainer = BrandPalette.Mint25,
    tertiary = BrandPalette.Teal200,
    onTertiary = BrandPalette.Navy850,
    tertiaryContainer = Color(0xFF0F4A47),
    onTertiaryContainer = BrandPalette.Teal100,
    background = BrandPalette.Navy850,
    onBackground = BrandPalette.Mint25,
    surface = BrandPalette.Navy850,
    onSurface = BrandPalette.Mint25,
    surfaceVariant = BrandPalette.Navy700,
    onSurfaceVariant = BrandPalette.Slate400,
    surfaceTint = BrandPalette.Teal300,
    inverseSurface = BrandPalette.Mint25,
    inverseOnSurface = BrandPalette.Navy800,
    error = BrandPalette.Red300,
    onError = BrandPalette.Red900,
    errorContainer = Color(0xFF93000A),
    onErrorContainer = BrandPalette.Red100,
    outline = BrandPalette.Slate450,
    outlineVariant = BrandPalette.Navy600,
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFF1C3150),
    surfaceDim = BrandPalette.Navy900,
    surfaceContainerLowest = BrandPalette.Navy900,
    surfaceContainerLow = BrandPalette.Navy750,
    surfaceContainer = Color(0xFF0D2036),
    surfaceContainerHigh = BrandPalette.Navy700,
    surfaceContainerHighest = Color(0xFF142C45),
)

/** Colours Material 3 has no slot for. */
@Immutable
data class BrandColors(
    val heroBackground: Color,
    val onHero: Color,
    val onHeroMuted: Color,
    val heroAccent: Color,
    val success: Color,
    val successContainer: Color,
    val onSuccessContainer: Color,
    val warning: Color,
    val warningContainer: Color,
    val onWarningContainer: Color,
    val chartBefore: Color,
    val chartAfter: Color,
    val whatsApp: Color,
    val skeletonBase: Color,
    val skeletonHighlight: Color,
)

val LightBrandColors = BrandColors(
    heroBackground = BrandPalette.Navy800,
    onHero = BrandPalette.White,
    onHeroMuted = BrandPalette.Slate400,
    heroAccent = BrandPalette.Teal300,
    success = BrandPalette.Teal700,
    successContainer = BrandPalette.Teal50,
    onSuccessContainer = BrandPalette.Navy800,
    warning = BrandPalette.Amber700,
    warningContainer = BrandPalette.Amber100,
    onWarningContainer = Color(0xFF4A2C00),
    chartBefore = BrandPalette.Slate450,
    chartAfter = BrandPalette.Teal500,
    whatsApp = Color(0xFF107A42), // 5.4:1 with white text
    skeletonBase = Color(0xFFE6EDF2),
    skeletonHighlight = Color(0xFFF4F8FA),
)

val DarkBrandColors = BrandColors(
    heroBackground = BrandPalette.Navy750,
    onHero = BrandPalette.Mint25,
    onHeroMuted = BrandPalette.Slate400,
    heroAccent = BrandPalette.Teal300,
    success = BrandPalette.Teal300,
    successContainer = Color(0xFF0F4A47),
    onSuccessContainer = BrandPalette.Teal100,
    warning = BrandPalette.Amber300,
    warningContainer = Color(0xFF4A2C00),
    onWarningContainer = BrandPalette.Amber100,
    chartBefore = BrandPalette.Slate450,
    chartAfter = BrandPalette.Teal300,
    whatsApp = Color(0xFF107A42),
    skeletonBase = BrandPalette.Navy700,
    skeletonHighlight = Color(0xFF16304A),
)

val LocalBrandColors = staticCompositionLocalOf { LightBrandColors }

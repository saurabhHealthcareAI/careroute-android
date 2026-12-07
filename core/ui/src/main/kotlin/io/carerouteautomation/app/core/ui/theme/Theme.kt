package io.carerouteautomation.app.core.ui.theme

import android.provider.Settings
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode

/** User's theme choice, stored in DataStore by the settings feature. */
enum class ThemeMode { System, Light, Dark }

/**
 * The single entry point for styling. Fixed brand colours: dynamic (wallpaper) colour is
 * deliberately not used, so the brand looks the same on every phone.
 *
 * @param reduceMotionOverride null = follow the system "Remove animations" setting.
 */
@Composable
fun CareRouteTheme(themeMode: ThemeMode = ThemeMode.System, reduceMotionOverride: Boolean? = null, content: @Composable () -> Unit) {
    val dark = when (themeMode) {
        ThemeMode.System -> isSystemInDarkTheme()
        ThemeMode.Light -> false
        ThemeMode.Dark -> true
    }
    val systemReducedMotion = systemAnimationsDisabled()
    val motion = if (reduceMotionOverride ?: systemReducedMotion) Motion.Reduced else Motion.Default

    CompositionLocalProvider(
        LocalBrandColors provides if (dark) DarkBrandColors else LightBrandColors,
        LocalMotion provides motion,
    ) {
        MaterialTheme(
            colorScheme = if (dark) DarkColors else LightColors,
            typography = CareRouteTypography,
            shapes = CareRouteShapes,
            content = content,
        )
    }
}

@Composable
private fun systemAnimationsDisabled(): Boolean {
    if (LocalInspectionMode.current) return false
    val resolver = LocalContext.current.contentResolver
    return remember(resolver) {
        Settings.Global.getFloat(resolver, Settings.Global.ANIMATOR_DURATION_SCALE, 1f) == 0f
    }
}

/** Short accessors: CareRoute.brand.heroBackground, CareRoute.motion.duration(...) */
object CareRoute {
    val brand: BrandColors
        @Composable @ReadOnlyComposable
        get() = LocalBrandColors.current
    val motion: Motion
        @Composable @ReadOnlyComposable
        get() = LocalMotion.current
}

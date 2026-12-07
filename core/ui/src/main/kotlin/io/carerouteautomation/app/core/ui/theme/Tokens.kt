package io.carerouteautomation.app.core.ui.theme

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Easing
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** 4/8 spacing grid. Use these names, never raw dp values, in screens. */
@Immutable
object Spacing {
    val xxs: Dp = 4.dp
    val xs: Dp = 8.dp
    val sm: Dp = 12.dp
    val md: Dp = 16.dp
    val lg: Dp = 24.dp
    val xl: Dp = 32.dp
    val xxl: Dp = 48.dp
    val xxxl: Dp = 64.dp

    /** Horizontal page padding by window width class. */
    val pageCompact: Dp = 16.dp
    val pageMedium: Dp = 24.dp
    val pageExpanded: Dp = 32.dp

    /** Readable line length cap for text-heavy screens on tablets. */
    val maxContentWidth: Dp = 720.dp

    /** Minimum touch target (WCAG 2.2 / Android guidance). */
    val minTouchTarget: Dp = 48.dp
}

val CareRouteShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

/** Tonal elevation levels (dp). Shadows are avoided; depth comes from surface tone. */
@Immutable
object Elevation {
    val level0: Dp = 0.dp
    val level1: Dp = 1.dp
    val level2: Dp = 3.dp
    val level3: Dp = 6.dp
}

/** Motion: 150–300 ms, calm easing. All durations become 0 when reduced motion is on. */
@Immutable
data class Motion(
    val short: Int = 150,
    val medium: Int = 220,
    val long: Int = 300,
    val standard: Easing = CubicBezierEasing(0.2f, 0f, 0f, 1f),
    val decelerate: Easing = CubicBezierEasing(0.05f, 0.7f, 0.1f, 1f),
    val accelerate: Easing = CubicBezierEasing(0.3f, 0f, 0.8f, 0.15f),
    val reduced: Boolean = false,
) {
    fun duration(ms: Int): Int = if (reduced) 0 else ms

    companion object {
        val Default = Motion()
        val Reduced = Motion(reduced = true)
    }
}

val LocalMotion = staticCompositionLocalOf { Motion.Default }

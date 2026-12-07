package io.carerouteautomation.app.core.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import io.carerouteautomation.app.core.ui.R

/**
 * Fonts are bundled (res/font) rather than downloaded through Google Play Services,
 * so text looks right offline and on phones without Google services (Huawei, some Indus users).
 * Both families are SIL Open Font License, free for commercial use.
 */
val JakartaFamily = FontFamily(
    Font(R.font.plus_jakarta_sans_semibold, FontWeight.SemiBold),
    Font(R.font.plus_jakarta_sans_bold, FontWeight.Bold),
    Font(R.font.plus_jakarta_sans_extrabold, FontWeight.ExtraBold),
)

val InterFamily = FontFamily(
    Font(R.font.inter_regular, FontWeight.Normal),
    Font(R.font.inter_medium, FontWeight.Medium),
    Font(R.font.inter_semibold, FontWeight.SemiBold),
)

private fun display(size: Int, line: Int, weight: FontWeight, tracking: Double = -0.01) = TextStyle(
    fontFamily = JakartaFamily,
    fontWeight = weight,
    fontSize = size.sp,
    lineHeight = line.sp,
    letterSpacing = tracking.em,
)

private fun body(size: Int, line: Int, weight: FontWeight = FontWeight.Normal, tracking: Double = 0.0) = TextStyle(
    fontFamily = InterFamily,
    fontWeight = weight,
    fontSize = size.sp,
    lineHeight = line.sp,
    letterSpacing = tracking.em,
)

/**
 * Type scale (all in sp, so it follows the user's font size up to 200%).
 * Headings: Plus Jakarta Sans. Everything people read at length: Inter.
 * Body text defaults to 16 sp; nothing a user must read is smaller than 12 sp.
 */
val CareRouteTypography = Typography(
    displayLarge = display(48, 56, FontWeight.ExtraBold, -0.02),
    displayMedium = display(40, 48, FontWeight.ExtraBold, -0.02),
    displaySmall = display(34, 42, FontWeight.ExtraBold),
    headlineLarge = display(30, 38, FontWeight.Bold),
    headlineMedium = display(26, 34, FontWeight.Bold),
    headlineSmall = display(22, 30, FontWeight.Bold),
    titleLarge = display(20, 28, FontWeight.SemiBold, 0.0),
    titleMedium = body(16, 24, FontWeight.SemiBold),
    titleSmall = body(14, 20, FontWeight.SemiBold),
    bodyLarge = body(16, 24),
    bodyMedium = body(14, 20),
    bodySmall = body(12, 16, tracking = 0.01),
    labelLarge = body(15, 20, FontWeight.SemiBold, 0.01),
    labelMedium = body(13, 18, FontWeight.Medium, 0.02),
    labelSmall = body(12, 16, FontWeight.Medium, 0.03),
)

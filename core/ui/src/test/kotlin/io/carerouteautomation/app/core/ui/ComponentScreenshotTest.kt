package io.carerouteautomation.app.core.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.unit.Density
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.github.takahirom.roborazzi.RoborazziOptions
import com.github.takahirom.roborazzi.captureRoboImage
import io.carerouteautomation.app.core.ui.components.HeroCard
import io.carerouteautomation.app.core.ui.components.NoticeCard
import io.carerouteautomation.app.core.ui.components.NoticeTone
import io.carerouteautomation.app.core.ui.components.PrimaryButtonFullWidth
import io.carerouteautomation.app.core.ui.components.SecondaryButton
import io.carerouteautomation.app.core.ui.components.ServiceTile
import io.carerouteautomation.app.core.ui.theme.CareRouteTheme
import io.carerouteautomation.app.core.ui.theme.Spacing
import io.carerouteautomation.app.core.ui.theme.ThemeMode
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/**
 * Screenshot tests for the design system: light, dark and 200% font.
 * Record:  ./gradlew :core:ui:recordRoborazziDebug
 * Verify:  ./gradlew :core:ui:verifyRoborazziDebug   (CI fails if pixels change unexpectedly)
 */
@RunWith(AndroidJUnit4::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [35], qualifiers = "w411dp-h891dp-xxhdpi")
class ComponentScreenshotTest {

    @get:Rule
    val compose = createComposeRule()

    @Test
    fun components_light() = snap(ThemeMode.Light, fontScale = 1f, name = "components_light")

    @Test
    fun components_dark() = snap(ThemeMode.Dark, fontScale = 1f, name = "components_dark")

    @Test
    fun components_largeFont() = snap(ThemeMode.Light, fontScale = 2f, name = "components_font200")

    private fun snap(mode: ThemeMode, fontScale: Float, name: String) {
        compose.setContent {
            val density = LocalDensity.current
            CompositionLocalProvider(LocalDensity provides Density(density.density, fontScale)) {
                CareRouteTheme(themeMode = mode, reduceMotionOverride = true) { Sample() }
            }
        }
        compose.onRoot().captureRoboImage(
            filePath = "src/test/screenshots/$name.png",
            // Up to 1% of pixels may differ: covers tiny font anti-aliasing differences between Windows and Linux CI.
            roborazziOptions = RoborazziOptions(compareOptions = RoborazziOptions.CompareOptions(changeThreshold = 0.01f)),
        )
    }

    @Composable
    private fun Sample() {
        Surface(color = MaterialTheme.colorScheme.background) {
            Column(Modifier.padding(Spacing.md), verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                HeroCard(
                    eyebrow = "Automate the admin. Elevate the care.",
                    headline = "Less paperwork. More patient care.",
                    body = "AI and workflow automation for healthcare businesses.",
                    action = { PrimaryButtonFullWidth("Book Free Automation Audit", onClick = {}) },
                )
                ServiceTile("Booking & WhatsApp Reminders", "Fewer no-shows.", Icons.Outlined.DateRange, onClick = {})
                NoticeCard("Please don't share patient information here.", tone = NoticeTone.Warning)
                SecondaryButton("Share result", onClick = {})
            }
        }
    }
}

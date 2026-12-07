package io.carerouteautomation.app.core.ui.preview

import android.content.res.Configuration
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview

/**
 * One annotation = the four checks every component and screen must pass:
 * light, dark, 200% font size, and a tablet/unfolded width.
 * The same set is used by the screenshot tests.
 */
@Preview(name = "Light", group = "theme", showBackground = true)
@Preview(
    name = "Dark",
    group = "theme",
    showBackground = true,
    backgroundColor = 0xFF06111F,
    uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL,
)
@Preview(name = "Font 200%", group = "a11y", showBackground = true, fontScale = 2f)
@Preview(name = "Tablet", group = "size", showBackground = true, device = Devices.TABLET)
annotation class CareRoutePreviews

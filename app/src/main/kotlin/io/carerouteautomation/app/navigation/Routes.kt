package io.carerouteautomation.app.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.automirrored.outlined.List
import androidx.compose.material.icons.automirrored.outlined.Send
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.ui.graphics.vector.ImageVector
import io.carerouteautomation.app.R
import kotlinx.serialization.Serializable

// Type-safe routes (Navigation Compose 2.8+). Feature routes are added with each feature.
@Serializable data object HomeRoute

@Serializable data object ServicesRoute

@Serializable data object RoiRoute

@Serializable data object AskRoute

@Serializable data object MoreRoute

/**
 * The five top-level destinations (bottom bar on phones, rail on tablets/foldables).
 * Icons are temporary Material core icons; Material Symbols drawables replace them with the feature screens.
 */
enum class TopLevelDestination(
    val route: Any,
    @StringRes val label: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
) {
    Home(HomeRoute, R.string.nav_home, Icons.Filled.Home, Icons.Outlined.Home),
    Services(ServicesRoute, R.string.nav_services, Icons.AutoMirrored.Filled.List, Icons.AutoMirrored.Outlined.List),
    Roi(RoiRoute, R.string.nav_roi, Icons.Filled.Info, Icons.Outlined.Info),
    Ask(AskRoute, R.string.nav_ask, Icons.AutoMirrored.Filled.Send, Icons.AutoMirrored.Outlined.Send),
    More(MoreRoute, R.string.nav_more, Icons.Filled.Menu, Icons.Outlined.Menu),
}

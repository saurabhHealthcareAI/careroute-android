package io.carerouteautomation.app.ui

import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import io.carerouteautomation.app.navigation.AskRoute
import io.carerouteautomation.app.navigation.HomeRoute
import io.carerouteautomation.app.navigation.MoreRoute
import io.carerouteautomation.app.navigation.RoiRoute
import io.carerouteautomation.app.navigation.ServicesRoute
import io.carerouteautomation.app.navigation.TopLevelDestination

/**
 * App shell: adaptive navigation (bottom bar on phones, rail on foldables/tablets)
 * around a single NavHost. Edge-to-edge insets are handled by the scaffold and each screen.
 */
@Composable
fun CareRouteAppUi() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination
    val context = LocalContext.current
    val openWhatsApp = { ExternalActions.openWhatsApp(context) }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            TopLevelDestination.entries.forEach { dest ->
                val selected = currentDestination?.hierarchy?.any { it.hasRoute(dest.route::class) } == true
                item(
                    selected = selected,
                    onClick = {
                        navController.navigate(dest.route) {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    icon = {
                        Icon(
                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                            contentDescription = null,
                        )
                    },
                    label = { Text(stringResource(dest.label), style = MaterialTheme.typography.labelMedium) },
                )
            }
        },
    ) {
        NavHost(navController = navController, startDestination = HomeRoute) {
            composable<HomeRoute> { HomeScreen(onBookAudit = openWhatsApp) }
            composable<ServicesRoute> { InProgressScreen(onWhatsApp = openWhatsApp) }
            composable<RoiRoute> { InProgressScreen(onWhatsApp = openWhatsApp) }
            composable<AskRoute> { InProgressScreen(onWhatsApp = openWhatsApp) }
            composable<MoreRoute> { InProgressScreen(onWhatsApp = openWhatsApp) }
        }
    }
}

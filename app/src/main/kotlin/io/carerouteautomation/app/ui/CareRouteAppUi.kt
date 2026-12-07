package io.carerouteautomation.app.ui

import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import io.carerouteautomation.app.navigation.AboutRoute
import io.carerouteautomation.app.navigation.AskRoute
import io.carerouteautomation.app.navigation.BookingRoute
import io.carerouteautomation.app.navigation.ContactRoute
import io.carerouteautomation.app.navigation.FaqRoute
import io.carerouteautomation.app.navigation.HomeRoute
import io.carerouteautomation.app.navigation.IndustryDetailRoute
import io.carerouteautomation.app.navigation.MoreRoute
import io.carerouteautomation.app.navigation.QuizRoute
import io.carerouteautomation.app.navigation.RoiRoute
import io.carerouteautomation.app.navigation.SecurityRoute
import io.carerouteautomation.app.navigation.ServiceDetailRoute
import io.carerouteautomation.app.navigation.ServicesRoute
import io.carerouteautomation.app.navigation.SettingsRoute
import io.carerouteautomation.app.navigation.TopLevelDestination

/**
 * App shell: adaptive navigation (bottom bar on phones, rail on foldables/tablets)
 * around a single NavHost.
 */
@Composable
fun CareRouteAppUi() {
    val nav = rememberNavController()
    val backStackEntry by nav.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    val back: () -> Unit = { nav.popBackStack() }
    val book: (String, String) -> Unit = { type, msg -> nav.navigate(BookingRoute(type, msg)) }
    val openService: (String) -> Unit = { nav.navigate(ServiceDetailRoute(it)) }
    val openIndustry: (String) -> Unit = { nav.navigate(IndustryDetailRoute(it)) }
    val openQuiz: () -> Unit = { nav.navigate(QuizRoute) }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            TopLevelDestination.entries.forEach { dest ->
                val selected = currentDestination?.hierarchy?.any { it.hasRoute(dest.route::class) } == true
                item(
                    selected = selected,
                    onClick = { nav.navigateTopLevel(dest.route) },
                    icon = { Icon(if (selected) dest.selectedIcon else dest.unselectedIcon, contentDescription = null) },
                    label = { Text(stringResource(dest.label), style = MaterialTheme.typography.labelMedium) },
                )
            }
        },
    ) {
        NavHost(navController = nav, startDestination = HomeRoute) {
            composable<HomeRoute> {
                HomeScreen(
                    onBookAudit = { book("", "") },
                    onOpenService = openService,
                    onOpenIndustry = openIndustry,
                    onOpenQuiz = openQuiz,
                    onOpenAbout = { nav.navigate(AboutRoute) },
                    onSeeAllServices = { nav.navigateTopLevel(ServicesRoute) },
                )
            }
            composable<ServicesRoute> { ServicesScreen(openService, openIndustry, openQuiz) }
            composable<RoiRoute> { RoiScreen(onBook = { summary -> book("", summary) }) }
            composable<AskRoute> { AskScreen(onBook = { book("", "") }) }
            composable<MoreRoute> {
                MoreScreen(
                    onFaq = { nav.navigate(FaqRoute) },
                    onSecurity = { nav.navigate(SecurityRoute) },
                    onAbout = { nav.navigate(AboutRoute) },
                    onContact = { nav.navigate(ContactRoute) },
                    onSettings = { nav.navigate(SettingsRoute) },
                )
            }
            composable<ServiceDetailRoute> { entry ->
                ServiceDetailScreen(
                    id = entry.toRoute<ServiceDetailRoute>().id,
                    onBack = back,
                    onBook = { msg -> book("", msg) },
                    onSeeAll = { nav.navigateTopLevel(ServicesRoute) },
                )
            }
            composable<IndustryDetailRoute> { entry ->
                IndustryDetailScreen(entry.toRoute<IndustryDetailRoute>().id, back, openService, book)
            }
            composable<QuizRoute> { QuizScreen(onBack = back, onOpenService = openService, onBook = book) }
            composable<BookingRoute> { entry ->
                val r = entry.toRoute<BookingRoute>()
                BookingScreen(r.businessType, r.message, onBack = back, onDone = { nav.navigateTopLevel(HomeRoute) })
            }
            composable<FaqRoute> { FaqScreen(back) }
            composable<SecurityRoute> { SecurityScreen(back) }
            composable<AboutRoute> { AboutScreen(back, onBook = { book("", "") }) }
            composable<ContactRoute> { ContactScreen(back) }
            composable<SettingsRoute> { SettingsScreen(back) }
        }
    }
}

private fun NavHostController.navigateTopLevel(route: Any) = navigate(route) {
    popUpTo(graph.findStartDestination().id) { saveState = true }
    launchSingleTop = true
    restoreState = true
}

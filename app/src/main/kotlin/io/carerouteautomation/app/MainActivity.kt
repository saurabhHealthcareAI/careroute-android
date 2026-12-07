package io.carerouteautomation.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dagger.hilt.android.AndroidEntryPoint
import io.carerouteautomation.app.core.domain.model.ThemePreference
import io.carerouteautomation.app.core.ui.theme.CareRouteTheme
import io.carerouteautomation.app.core.ui.theme.ThemeMode
import io.carerouteautomation.app.ui.CareRouteAppUi

/** Single activity. Every screen is a Compose destination inside [CareRouteAppUi]. */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        val splash = installSplashScreen()
        super.onCreate(savedInstanceState)
        // Keep the splash only until saved preferences are read (a few ms), so the right theme shows first.
        splash.setKeepOnScreenCondition { viewModel.uiState.value is MainUiState.Loading }
        enableEdgeToEdge()

        setContent {
            val state by viewModel.uiState.collectAsStateWithLifecycle()
            val prefs = (state as? MainUiState.Ready)?.preferences ?: return@setContent
            CareRouteTheme(
                themeMode = prefs.theme.toThemeMode(),
                reduceMotionOverride = prefs.reduceMotion,
            ) {
                CareRouteAppUi()
            }
        }
    }
}

internal fun ThemePreference.toThemeMode(): ThemeMode = when (this) {
    ThemePreference.System -> ThemeMode.System
    ThemePreference.Light -> ThemeMode.Light
    ThemePreference.Dark -> ThemeMode.Dark
}

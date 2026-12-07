package io.carerouteautomation.app

import app.cash.turbine.test
import com.google.common.truth.Truth.assertThat
import io.carerouteautomation.app.core.domain.model.ThemePreference
import io.carerouteautomation.app.core.domain.model.UserPreferences
import io.carerouteautomation.app.core.domain.repository.PreferencesRepository
import io.carerouteautomation.app.core.ui.theme.ThemeMode
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class MainViewModelTest {

    private val fakeRepo = FakePreferencesRepository()

    @Before fun setUp() = Dispatchers.setMain(UnconfinedTestDispatcher())

    @After fun tearDown() = Dispatchers.resetMain()

    @Test
    fun `emits ready state and follows preference changes`() = runTest {
        val vm = MainViewModel(fakeRepo)
        vm.uiState.test {
            assertThat(awaitItem()).isEqualTo(MainUiState.Ready(UserPreferences()))
            fakeRepo.setTheme(ThemePreference.Dark)
            assertThat(awaitItem()).isEqualTo(MainUiState.Ready(UserPreferences(theme = ThemePreference.Dark)))
        }
    }

    @Test
    fun `theme preference maps to theme mode`() {
        assertThat(ThemePreference.System.toThemeMode()).isEqualTo(ThemeMode.System)
        assertThat(ThemePreference.Light.toThemeMode()).isEqualTo(ThemeMode.Light)
        assertThat(ThemePreference.Dark.toThemeMode()).isEqualTo(ThemeMode.Dark)
    }
}

private class FakePreferencesRepository : PreferencesRepository {
    private val state = MutableStateFlow(UserPreferences())
    override val preferences = state
    override suspend fun setTheme(theme: ThemePreference) = state.update { it.copy(theme = theme) }
    override suspend fun setOnboardingCompleted() = state.update { it.copy(onboardingCompleted = true) }
    override suspend fun setAnalyticsConsent(granted: Boolean) = state.update { it.copy(analyticsConsent = granted) }
    override suspend fun setReduceMotion(enabled: Boolean?) = state.update { it.copy(reduceMotion = enabled) }
    override suspend fun setNotificationPromptShown() = state.update { it.copy(notificationPromptShown = true) }
    override suspend fun clear() = state.update { UserPreferences() }
}

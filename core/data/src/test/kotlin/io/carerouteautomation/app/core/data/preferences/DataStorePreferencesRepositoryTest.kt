package io.carerouteautomation.app.core.data.preferences

import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import com.google.common.truth.Truth.assertThat
import io.carerouteautomation.app.core.domain.model.ThemePreference
import io.carerouteautomation.app.core.domain.model.UserPreferences
import java.io.File
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

@OptIn(ExperimentalCoroutinesApi::class)
class DataStorePreferencesRepositoryTest {

    @get:Rule
    val tmp = TemporaryFolder()

    private val testScope = TestScope(UnconfinedTestDispatcher())

    private fun repository() = DataStorePreferencesRepository(
        PreferenceDataStoreFactory.create(
            scope = testScope.backgroundScope,
            produceFile = { File(tmp.root, "test.preferences_pb") },
        ),
    )

    @Test
    fun `defaults on a fresh install`() = testScope.runTest {
        assertThat(repository().preferences.first()).isEqualTo(UserPreferences())
    }

    @Test
    fun `saves and reads every choice`() = testScope.runTest {
        val repo = repository()
        repo.setTheme(ThemePreference.Dark)
        repo.setOnboardingCompleted()
        repo.setAnalyticsConsent(false)
        repo.setReduceMotion(true)
        repo.setNotificationPromptShown()

        assertThat(repo.preferences.first()).isEqualTo(
            UserPreferences(
                theme = ThemePreference.Dark,
                onboardingCompleted = true,
                analyticsConsent = false,
                reduceMotion = true,
                notificationPromptShown = true,
            ),
        )
    }

    @Test
    fun `reduce motion can go back to following the system`() = testScope.runTest {
        val repo = repository()
        repo.setReduceMotion(true)
        repo.setReduceMotion(null)
        assertThat(repo.preferences.first().reduceMotion).isNull()
    }

    @Test
    fun `clear returns to a fresh install state`() = testScope.runTest {
        val repo = repository()
        repo.setOnboardingCompleted()
        repo.setAnalyticsConsent(true)
        repo.clear()
        assertThat(repo.preferences.first()).isEqualTo(UserPreferences())
    }
}

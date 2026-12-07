package io.carerouteautomation.app.core.data.preferences

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import io.carerouteautomation.app.core.domain.model.ThemePreference
import io.carerouteautomation.app.core.domain.model.UserPreferences
import io.carerouteautomation.app.core.domain.repository.PreferencesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Stores user choices in Jetpack DataStore. Nothing here is sensitive
 * (no contact details), so plain DataStore is the right tool.
 */
@Singleton
class DataStorePreferencesRepository @Inject constructor(
    private val dataStore: DataStore<Preferences>,
) : PreferencesRepository {

    override val preferences: Flow<UserPreferences> = dataStore.data
        // A corrupt or unreadable file must never crash the app: fall back to defaults.
        .catch { e -> if (e is IOException) emit(emptyPreferences()) else throw e }
        .map { it.toUserPreferences() }
        .distinctUntilChanged()

    override suspend fun setTheme(theme: ThemePreference) {
        dataStore.edit { it[Keys.THEME] = theme.name }
    }

    override suspend fun setOnboardingCompleted() {
        dataStore.edit { it[Keys.ONBOARDING_DONE] = true }
    }

    override suspend fun setAnalyticsConsent(granted: Boolean) {
        dataStore.edit { it[Keys.ANALYTICS_CONSENT] = granted }
    }

    override suspend fun setReduceMotion(enabled: Boolean?) {
        dataStore.edit {
            if (enabled == null) it.remove(Keys.REDUCE_MOTION) else it[Keys.REDUCE_MOTION] = enabled
        }
    }

    override suspend fun setNotificationPromptShown() {
        dataStore.edit { it[Keys.NOTIFICATION_PROMPT_SHOWN] = true }
    }

    override suspend fun clear() {
        dataStore.edit { it.clear() }
    }

    private fun Preferences.toUserPreferences() = UserPreferences(
        theme = this[Keys.THEME]
            ?.let { name -> ThemePreference.entries.firstOrNull { it.name == name } }
            ?: ThemePreference.System,
        onboardingCompleted = this[Keys.ONBOARDING_DONE] ?: false,
        analyticsConsent = this[Keys.ANALYTICS_CONSENT],
        reduceMotion = this[Keys.REDUCE_MOTION],
        notificationPromptShown = this[Keys.NOTIFICATION_PROMPT_SHOWN] ?: false,
    )

    private object Keys {
        val THEME = stringPreferencesKey("theme")
        val ONBOARDING_DONE = booleanPreferencesKey("onboarding_done")
        val ANALYTICS_CONSENT = booleanPreferencesKey("analytics_consent")
        val REDUCE_MOTION = booleanPreferencesKey("reduce_motion")
        val NOTIFICATION_PROMPT_SHOWN = booleanPreferencesKey("notification_prompt_shown")
    }
}

package io.carerouteautomation.app.core.domain.repository

import io.carerouteautomation.app.core.domain.model.ThemePreference
import io.carerouteautomation.app.core.domain.model.UserPreferences
import kotlinx.coroutines.flow.Flow

interface PreferencesRepository {
    val preferences: Flow<UserPreferences>

    suspend fun setTheme(theme: ThemePreference)
    suspend fun setOnboardingCompleted()
    suspend fun setAnalyticsConsent(granted: Boolean)
    suspend fun setReduceMotion(enabled: Boolean?)
    suspend fun setNotificationPromptShown()

    /** "Clear data on this device": back to a fresh install state. */
    suspend fun clear()
}

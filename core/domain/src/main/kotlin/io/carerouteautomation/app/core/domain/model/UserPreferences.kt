package io.carerouteautomation.app.core.domain.model

enum class ThemePreference { System, Light, Dark }

/**
 * Everything the user chose on this device. Stored only on the phone (DataStore).
 *
 * @property analyticsConsent null = not asked yet; the consent sheet is shown once.
 * @property reduceMotion null = follow the system "Remove animations" setting.
 */
data class UserPreferences(
    val theme: ThemePreference = ThemePreference.System,
    val onboardingCompleted: Boolean = false,
    val analyticsConsent: Boolean? = null,
    val reduceMotion: Boolean? = null,
    val notificationPromptShown: Boolean = false,
)

package io.carerouteautomation.app.core.domain

import io.carerouteautomation.app.core.domain.model.UserPreferences

enum class StartDestination { Onboarding, ConsentThenHome, Home }

/** Decides the first screen: onboarding once, then the analytics consent question once, then Home. */
object StartDestinationRule {
    fun resolve(prefs: UserPreferences): StartDestination = when {
        !prefs.onboardingCompleted -> StartDestination.Onboarding
        prefs.analyticsConsent == null -> StartDestination.ConsentThenHome
        else -> StartDestination.Home
    }
}

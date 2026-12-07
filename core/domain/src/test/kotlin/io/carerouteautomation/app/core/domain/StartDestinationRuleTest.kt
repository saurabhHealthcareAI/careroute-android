package io.carerouteautomation.app.core.domain

import com.google.common.truth.Truth.assertThat
import io.carerouteautomation.app.core.domain.model.UserPreferences
import org.junit.Test

class StartDestinationRuleTest {

    @Test
    fun `fresh install shows onboarding`() {
        assertThat(StartDestinationRule.resolve(UserPreferences())).isEqualTo(StartDestination.Onboarding)
    }

    @Test
    fun `after onboarding, consent is asked once`() {
        val prefs = UserPreferences(onboardingCompleted = true, analyticsConsent = null)
        assertThat(StartDestinationRule.resolve(prefs)).isEqualTo(StartDestination.ConsentThenHome)
    }

    @Test
    fun `consent answered either way goes straight home`() {
        assertThat(StartDestinationRule.resolve(UserPreferences(onboardingCompleted = true, analyticsConsent = false)))
            .isEqualTo(StartDestination.Home)
        assertThat(StartDestinationRule.resolve(UserPreferences(onboardingCompleted = true, analyticsConsent = true)))
            .isEqualTo(StartDestination.Home)
    }
}

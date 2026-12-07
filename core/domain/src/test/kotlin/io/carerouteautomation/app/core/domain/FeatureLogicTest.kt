package io.carerouteautomation.app.core.domain

import com.google.common.truth.Truth.assertThat
import io.carerouteautomation.app.core.domain.assistant.Assistant
import io.carerouteautomation.app.core.domain.booking.BookingField
import io.carerouteautomation.app.core.domain.booking.BookingRequest
import io.carerouteautomation.app.core.domain.booking.BookingRules
import io.carerouteautomation.app.core.domain.content.CareRouteContent
import io.carerouteautomation.app.core.domain.quiz.Quiz
import io.carerouteautomation.app.core.domain.roi.Currency
import io.carerouteautomation.app.core.domain.roi.RoiCalculator
import io.carerouteautomation.app.core.domain.roi.RoiInput
import org.junit.Test

class RoiCalculatorTest {
    @Test fun defaultInputs_matchWebsiteFormula() {
        val r = RoiCalculator.calculate(RoiInput(patientsPerDay = 40, adminStaff = 3, noShowRatePercent = 15, averageVisitValue = 800.0))
        // 40 × 4 min × 24 days / 60 = 64 h (cap is 3 × 8 × 24 × 0.4 = 230.4 h)
        assertThat(r.hoursSavedPerMonth).isWithin(0.01).of(64.0)
        // 40 × 24 × 15% × 30% = 43.2 visits × ₹800
        assertThat(r.revenueRecoveredPerMonth).isWithin(0.01).of(34_560.0)
        assertThat(r.adminCostSavedPerMonth).isWithin(0.01).of(64.0 * 200)
    }

    @Test fun hoursAreCappedAt40PercentOfAdminTime() {
        val r = RoiCalculator.calculate(RoiInput(patientsPerDay = 300, adminStaff = 1))
        assertThat(r.hoursSavedPerMonth).isWithin(0.01).of(1 * 8 * 24 * 0.4)
    }

    @Test fun usdUsesUsdHourlyRate() {
        val r = RoiCalculator.calculate(RoiInput(currency = Currency.USD, averageVisitValue = 120.0))
        assertThat(r.adminCostSavedPerMonth).isWithin(0.01).of(r.hoursSavedPerMonth * 20)
    }

    @Test fun outOfRangeInputsAreClamped() {
        val r = RoiCalculator.calculate(RoiInput(patientsPerDay = -5, adminStaff = 0, noShowRatePercent = 500))
        assertThat(r.hoursSavedPerMonth).isAtLeast(0.0)
        assertThat(r.noShowsPerMonthBefore).isWithin(0.01).of(1 * 24 * 0.60)
    }
}

class QuizTest {
    @Test fun recommendsThreeServicesFromAnswers() {
        val plan = Quiz.plan(mapOf("type" to "lab", "pain" to "noshow", "tools" to "ehr"))
        assertThat(plan.services.map { it.id }).containsExactly("remind", "ehr", "lab").inOrder()
        assertThat(plan.headline).contains("Labs")
        assertThat(plan.summary).contains("No-shows and empty slots")
    }

    @Test fun duplicatesAreSkippedAndFilledFromFallback() {
        val plan = Quiz.plan(mapOf("type" to "clinic", "pain" to "entry", "tools" to "paper"))
        assertThat(plan.services.map { it.id }).containsExactly("intake", "followup", "dash").inOrder()
    }

    @Test fun everyRecommendedIdExists() {
        Quiz.questions[0].options.forEach { t ->
            Quiz.questions[1].options.forEach { p ->
                Quiz.questions[2].options.forEach { tl ->
                    assertThat(Quiz.plan(mapOf("type" to t.id, "pain" to p.id, "tools" to tl.id)).services).hasSize(3)
                }
            }
        }
    }
}

class AssistantTest {
    @Test fun answersCostFromFaq() {
        assertThat(Assistant.reply("How much does it cost?").text).contains("free automation audit")
    }

    @Test fun declinesMedicalQuestions() {
        val r = Assistant.reply("What dosage should I take for fever?")
        assertThat(r.text).contains("can't help with medical questions")
        assertThat(r.offerBooking).isTrue()
    }

    @Test fun neverClaimsCertification() {
        val r = Assistant.reply("Are you HIPAA certified?")
        assertThat(r.text).contains("does not claim third-party certification")
        assertThat(r.text.lowercase()).doesNotContain("hipaa compliant")
    }

    @Test fun shortKeywordsMatchWholeWordsOnly() {
        // "this" must not trigger the "hi" greeting.
        assertThat(Assistant.reply("Does this work with Zapier?").text).contains("Zapier")
    }

    @Test fun unknownQuestionFallsBack() {
        assertThat(Assistant.reply("qwertyuiop").offerBooking).isTrue()
    }
}

class BookingRulesTest {
    private val valid = BookingRequest(name = "Asha", organisation = "City Clinic", businessType = "Hospital", phone = "+91 98765 43210")

    @Test fun validRequestHasNoErrors() = assertThat(BookingRules.validate(valid)).isEmpty()

    @Test fun requiresPhoneOrEmail() {
        assertThat(BookingRules.validate(valid.copy(phone = ""))).containsKey(BookingField.Phone)
        assertThat(BookingRules.validate(valid.copy(phone = "", email = "a@b.co"))).isEmpty()
    }

    @Test fun rejectsBadEmailAndShortName() {
        val e = BookingRules.validate(valid.copy(name = "A", email = "not-an-email"))
        assertThat(e.keys).containsAtLeast(BookingField.Name, BookingField.Email)
    }

    @Test fun flagsPossiblePatientData() {
        assertThat(BookingRules.mayContainPatientData("Patient name Ravi, MRN 12345678")).isTrue()
        assertThat(BookingRules.mayContainPatientData("We want WhatsApp reminders")).isFalse()
    }

    @Test fun summaryHasNoEmptyLines() {
        assertThat(BookingRules.summary(valid)).doesNotContain("Role:")
        assertThat(BookingRules.summary(valid)).contains("Organisation: City Clinic")
    }
}

class ContentTest {
    @Test fun industriesOnlyRecommendExistingServices() {
        CareRouteContent.industries.forEach { ind ->
            ind.recommendedServiceIds.forEach { assertThat(CareRouteContent.service(it)).isNotNull() }
        }
    }

    @Test fun noForbiddenComplianceClaims() {
        val all = (
            CareRouteContent.faqs.flatMap {
                listOf(it.question, it.answer)
            } + CareRouteContent.SECURITY_DISCLAIMER
            ).joinToString(" ").lowercase()
        assertThat(all).doesNotContain("hipaa certified")
        assertThat(all).doesNotContain("hipaa compliant")
    }
}

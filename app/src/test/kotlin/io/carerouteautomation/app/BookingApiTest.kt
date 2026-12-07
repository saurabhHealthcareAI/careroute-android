package io.carerouteautomation.app

import com.google.common.truth.Truth.assertThat
import io.carerouteautomation.app.core.domain.booking.BookingRequest
import io.carerouteautomation.app.data.BookingApi
import io.carerouteautomation.app.data.BookingResult
import org.junit.Test

class BookingApiTest {

    @Test
    fun acceptedReplyGivesReference() {
        val r = BookingApi.parse(
            200,
            """{"ok":true,"reference":"CR-261207-AB12","emailSent":true,"whatsappNumber":"919889867096","whatsappText":"Hi ref CR-261207-AB12"}""",
        )
        assertThat(r).isEqualTo(BookingResult.Accepted("CR-261207-AB12", emailSent = true, whatsappText = "Hi ref CR-261207-AB12"))
    }

    @Test
    fun acceptedWithoutTextBuildsWhatsAppText() {
        val r = BookingApi.parse(200, """{"ok":true,"reference":"CR-1"}""") as BookingResult.Accepted
        assertThat(r.whatsappText).contains("CR-1")
        assertThat(r.emailSent).isFalse()
    }

    @Test
    fun rejectedReplyShowsReason() {
        val r = BookingApi.parse(200, """{"ok":false,"error":"email address is not valid"}""")
        assertThat(r).isEqualTo(BookingResult.Rejected("Email address is not valid"))
    }

    @Test
    fun serverErrorsAndJunkAreUnreachable() {
        assertThat(BookingApi.parse(500, "")).isEqualTo(BookingResult.Unreachable)
        assertThat(BookingApi.parse(404, """{"code":404}""")).isEqualTo(BookingResult.Unreachable)
        assertThat(BookingApi.parse(200, "<html>")).isEqualTo(BookingResult.Unreachable)
        assertThat(BookingApi.parse(200, "{}")).isEqualTo(BookingResult.Unreachable)
    }

    @Test
    fun bodyHasOnlyBusinessContactFields() {
        val body = BookingApi.body(
            BookingRequest(name = " Asha ", organisation = "Sun Clinic", businessType = "Hospital", email = "a@b.co"),
            appVersion = "0.3.0",
        )
        assertThat(body).contains("\"name\":\"Asha\"")
        assertThat(body).contains("\"source\":\"android-app\"")
        assertThat(body).contains("\"appVersion\":\"0.3.0\"")
        assertThat(body).doesNotContain("patient")
    }
}

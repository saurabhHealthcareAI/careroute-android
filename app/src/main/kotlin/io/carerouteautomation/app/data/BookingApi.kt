package io.carerouteautomation.app.data

import io.carerouteautomation.app.BuildConfig
import io.carerouteautomation.app.core.domain.booking.BookingRequest
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

/** What the CareRoute booking workflow (n8n) answers. */
sealed interface BookingResult {
    /** Request stored and emailed. [reference] looks like CR-261207-AB12. */
    data class Accepted(val reference: String, val emailSent: Boolean, val whatsappText: String) : BookingResult

    /** The server checked the details and refused them, with a reason we can show. */
    data class Rejected(val reason: String) : BookingResult

    /** No answer (offline, timeout, server down). The user can still send by WhatsApp or email. */
    data object Unreachable : BookingResult
}

/**
 * Sends a Free Automation Audit request to the public CareRoute booking webhook over HTTPS.
 * Only business contact details are sent. There is no secret in the app: the server validates every field,
 * rate-limits requests and only emails the person and the CareRoute team.
 */
object BookingApi {

    @Serializable
    private data class Payload(
        val name: String,
        val role: String,
        val organisation: String,
        val businessType: String,
        val city: String,
        val country: String,
        val phone: String,
        val email: String,
        val preferredTime: String,
        val message: String,
        val source: String,
        val appVersion: String,
    )

    @Serializable
    private data class Reply(
        val ok: Boolean = false,
        val reference: String = "",
        val emailSent: Boolean = false,
        val whatsappText: String = "",
        val error: String = "",
    )

    private val json = Json { ignoreUnknownKeys = true }

    fun body(r: BookingRequest, appVersion: String = BuildConfig.VERSION_NAME): String = json.encodeToString(
        Payload.serializer(),
        Payload(
            name = r.name.trim(),
            role = r.role.trim(),
            organisation = r.organisation.trim(),
            businessType = r.businessType,
            city = r.city.trim(),
            country = r.country.trim(),
            phone = r.phone.trim(),
            email = r.email.trim(),
            preferredTime = r.preferredTime,
            message = r.message.trim(),
            source = "android-app",
            appVersion = appVersion,
        ),
    )

    /** Turns the HTTP status and body into a [BookingResult]. Pure, so it is unit-tested. */
    fun parse(code: Int, body: String): BookingResult {
        if (code !in 200..299) return BookingResult.Unreachable
        val reply = runCatching { json.decodeFromString(Reply.serializer(), body) }.getOrNull()
            ?: return BookingResult.Unreachable
        return when {
            reply.ok && reply.reference.isNotBlank() -> BookingResult.Accepted(
                reference = reply.reference,
                emailSent = reply.emailSent,
                whatsappText = reply.whatsappText.ifBlank {
                    "Hi CareRoute, I just requested a Free Automation Audit in the app. My reference is ${reply.reference}."
                },
            )
            reply.error.isNotBlank() -> BookingResult.Rejected(reply.error.replaceFirstChar { it.uppercase() })
            else -> BookingResult.Unreachable
        }
    }

    suspend fun submit(r: BookingRequest, url: String = BuildConfig.BOOKING_URL): BookingResult = withContext(Dispatchers.IO) {
        try {
            val conn = (URL(url).openConnection() as HttpURLConnection).apply {
                requestMethod = "POST"
                connectTimeout = 15_000
                readTimeout = 30_000
                doOutput = true
                setRequestProperty("Content-Type", "application/json; charset=utf-8")
                setRequestProperty("Accept", "application/json")
            }
            try {
                conn.outputStream.use { it.write(body(r).toByteArray(Charsets.UTF_8)) }
                val code = conn.responseCode
                val stream = if (code in 200..299) conn.inputStream else conn.errorStream
                val text = stream?.bufferedReader(Charsets.UTF_8)?.use { it.readText() }.orEmpty()
                parse(code, text)
            } finally {
                conn.disconnect()
            }
        } catch (_: IOException) {
            BookingResult.Unreachable
        } catch (_: IllegalArgumentException) {
            BookingResult.Unreachable
        }
    }
}

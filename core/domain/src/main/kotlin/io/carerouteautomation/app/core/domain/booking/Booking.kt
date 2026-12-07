package io.carerouteautomation.app.core.domain.booking

/** Business contact details only. Never patient information. */
data class BookingRequest(
    val name: String = "",
    val role: String = "",
    val organisation: String = "",
    val businessType: String = "",
    val city: String = "",
    val country: String = "India",
    val phone: String = "",
    val email: String = "",
    val preferredTime: String = "",
    val message: String = "",
)

enum class BookingField { Name, Organisation, BusinessType, Phone, Email, Message }

object BookingRules {
    const val MESSAGE_MAX = 500

    val businessTypes = listOf(
        "Clinic / Private practice",
        "Hospital",
        "Diagnostic lab",
        "Dental / Specialty practice",
        "Telehealth",
        "Pharmacy",
        "Medical billing company",
        "Other",
    )
    val preferredTimes = listOf("Morning", "Afternoon", "Evening")

    private val emailRegex = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
    private val healthWords =
        listOf("diagnosis", "patient name", "mrn", "date of birth", "dob", "medical record", "prescription", "lab result")
    private val mrnLike = Regex("\\b[A-Z]{0,3}\\d{6,}\\b")

    /** Returns the fields with a problem and a short message for each. Empty map = valid. */
    fun validate(r: BookingRequest): Map<BookingField, String> = buildMap {
        if (r.name.trim().length !in 2..80) put(BookingField.Name, "Enter your name (2–80 characters)")
        if (r.organisation.trim().length !in 2..80) put(BookingField.Organisation, "Enter your organisation (2–80 characters)")
        if (r.businessType.isBlank()) put(BookingField.BusinessType, "Choose your business type")
        val digits = r.phone.filter { it.isDigit() }
        val phoneOk = digits.length in 7..15
        val emailOk = r.email.isNotBlank() && emailRegex.matches(r.email.trim())
        if (r.phone.isNotBlank() && !phoneOk) put(BookingField.Phone, "Enter a valid phone number with country code")
        if (r.email.isNotBlank() && !emailOk) put(BookingField.Email, "Enter a valid email address")
        if (r.phone.isBlank() && r.email.isBlank()) put(BookingField.Phone, "Add a phone number or an email so we can reach you")
        if (r.message.length > MESSAGE_MAX) put(BookingField.Message, "Keep the message under $MESSAGE_MAX characters")
    }

    /** Gentle reminder (not a block) when the message looks like it contains patient information. */
    fun mayContainPatientData(message: String): Boolean {
        val m = message.lowercase()
        return healthWords.any { m.contains(it) } || mrnLike.containsMatchIn(message)
    }

    /** Plain-text summary sent by WhatsApp or email from the user's own phone. */
    fun summary(r: BookingRequest): String = buildString {
        appendLine("Free Automation Audit request")
        appendLine("Name: ${r.name.trim()}")
        if (r.role.isNotBlank()) appendLine("Role: ${r.role.trim()}")
        appendLine("Organisation: ${r.organisation.trim()}")
        appendLine("Business type: ${r.businessType}")
        val place = listOf(r.city.trim(), r.country.trim()).filter { it.isNotEmpty() }.joinToString(", ")
        if (place.isNotEmpty()) appendLine("Location: $place")
        if (r.phone.isNotBlank()) appendLine("Phone: ${r.phone.trim()}")
        if (r.email.isNotBlank()) appendLine("Email: ${r.email.trim()}")
        if (r.preferredTime.isNotBlank()) appendLine("Preferred time: ${r.preferredTime}")
        if (r.message.isNotBlank()) appendLine("Message: ${r.message.trim()}")
        append("(Sent from the CareRoute Android app)")
    }
}

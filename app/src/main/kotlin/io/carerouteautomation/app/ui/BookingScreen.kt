package io.carerouteautomation.app.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import io.carerouteautomation.app.core.domain.booking.BookingField
import io.carerouteautomation.app.core.domain.booking.BookingRequest
import io.carerouteautomation.app.core.domain.booking.BookingRules
import io.carerouteautomation.app.core.ui.components.HeroCard
import io.carerouteautomation.app.core.ui.components.NoticeCard
import io.carerouteautomation.app.core.ui.components.NoticeTone
import io.carerouteautomation.app.core.ui.components.PrimaryButtonFullWidth
import io.carerouteautomation.app.core.ui.components.SecondaryButton
import io.carerouteautomation.app.core.ui.components.StepItem
import io.carerouteautomation.app.core.ui.components.TertiaryButton
import io.carerouteautomation.app.core.ui.theme.Spacing
import io.carerouteautomation.app.data.BookingApi
import io.carerouteautomation.app.data.BookingResult
import io.carerouteautomation.app.ui.common.Body
import io.carerouteautomation.app.ui.common.FounderPromise
import io.carerouteautomation.app.ui.common.Page
import kotlinx.coroutines.launch

/**
 * Book Free Audit. The request goes straight to the CareRoute booking workflow (emails the team and a confirmation
 * to the person), then the person can continue on WhatsApp with their reference. If the server can't be reached,
 * they can still send it from their own phone by WhatsApp or email. Business contact details only — never patient data.
 */
@Composable
fun BookingScreen(prefillType: String, prefillMessage: String, onBack: () -> Unit, onDone: () -> Unit) {
    val context = LocalContext.current
    val initialType = BookingRules.businessTypes.firstOrNull {
        prefillType.isNotBlank() &&
            it.startsWith(prefillType.take(5), ignoreCase = true)
    }.orEmpty()
    var name by rememberSaveable { mutableStateOf("") }
    var role by rememberSaveable { mutableStateOf("") }
    var org by rememberSaveable { mutableStateOf("") }
    var type by rememberSaveable { mutableStateOf(initialType) }
    var city by rememberSaveable { mutableStateOf("") }
    var country by rememberSaveable { mutableStateOf("India") }
    var phone by rememberSaveable { mutableStateOf("+91 ") }
    var email by rememberSaveable { mutableStateOf("") }
    var time by rememberSaveable { mutableStateOf("") }
    var message by rememberSaveable { mutableStateOf(prefillMessage.take(BookingRules.MESSAGE_MAX)) }
    var submitted by rememberSaveable { mutableStateOf(false) }
    var sent by rememberSaveable { mutableStateOf(false) }
    var sending by rememberSaveable { mutableStateOf(false) }
    var reference by rememberSaveable { mutableStateOf("") }
    var emailSent by rememberSaveable { mutableStateOf(false) }
    var whatsappText by rememberSaveable { mutableStateOf("") }
    var problem by rememberSaveable { mutableStateOf("") }
    var offline by rememberSaveable { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    val request = BookingRequest(name, role, org, type, city, country, if (phone.trim() == "+91") "" else phone, email, time, message)
    val errors = if (submitted) BookingRules.validate(request) else emptyMap()

    if (reference.isNotBlank()) {
        Page("Request received", onBack = onBack) {
            item {
                HeroCard(
                    eyebrow = "Thank you",
                    headline = "We have your request",
                    body = "Your reference is $reference." +
                        if (emailSent) " A confirmation email is on its way to ${email.trim()}." else "",
                )
            }
            item {
                Body(
                    "Want to pick an exact time now? Continue on WhatsApp and our assistant will book your call " +
                        "with your reference.",
                )
            }
            item {
                PrimaryButtonFullWidth("Continue on WhatsApp", onClick = { ExternalActions.openWhatsApp(context, whatsappText) })
            }
            item { FounderPromise("Reads every request personally.") }
            item { Text("What happens next", style = MaterialTheme.typography.titleLarge) }
            item {
                Column {
                    StepItem(1, "We read your request", "Saurabh looks at your details personally.", isLast = false)
                    StepItem(2, "We agree a time", "We reply to fix a time for your free audit call.", isLast = false)
                    StepItem(
                        3,
                        "Your audit call",
                        "We show you where your team's hours are going and what to automate first.",
                        isLast = true,
                    )
                }
            }
            item { SecondaryButton("Back to Home", onClick = onDone, modifier = Modifier.fillMaxWidth()) }
        }
        return
    }

    if (sent) {
        Page("Request ready", onBack = onBack) {
            item {
                HeroCard(
                    eyebrow = "Thank you",
                    headline = "Request on its way",
                    body = "Once you press Send in WhatsApp or email, we'll get back to you soon.",
                )
            }
            item { FounderPromise("Reads every request personally.") }
            item { Text("What happens next", style = MaterialTheme.typography.titleLarge) }
            item {
                Column {
                    StepItem(1, "We read your request", "Saurabh looks at your details personally.", isLast = false)
                    StepItem(2, "We agree a time", "We reply to fix a time for your free audit call.", isLast = false)
                    StepItem(
                        3,
                        "Your audit call",
                        "We show you where your team's hours are going and what to automate first.",
                        isLast = true,
                    )
                }
            }
            item { PrimaryButtonFullWidth("Back to Home", onClick = onDone) }
        }
        return
    }

    fun submit() {
        submitted = true
        if (sending || BookingRules.validate(request).isNotEmpty()) return
        sending = true
        problem = ""
        scope.launch {
            when (val result = BookingApi.submit(request)) {
                is BookingResult.Accepted -> {
                    emailSent = result.emailSent
                    whatsappText = result.whatsappText
                    reference = result.reference
                }
                is BookingResult.Rejected -> problem = result.reason
                BookingResult.Unreachable -> {
                    offline = true
                    problem = "We couldn't reach our server. Check your internet, try again, or send your request by WhatsApp or email."
                }
            }
            sending = false
        }
    }

    fun trySend(viaWhatsApp: Boolean) {
        submitted = true
        if (BookingRules.validate(request).isNotEmpty()) return
        val text = BookingRules.summary(request)
        if (viaWhatsApp) {
            ExternalActions.openWhatsApp(
                context,
                text,
            )
        } else {
            ExternalActions.email(context, "Free Automation Audit — ${org.trim()}", text)
        }
        sent = true
    }

    Page("Book your Free Automation Audit", onBack = onBack) {
        item { Body("In one call, we'll show you where your team's hours are going and which automations would give them back first.") }
        item { NoticeCard(text = "Please don't share patient information here.", tone = NoticeTone.Warning) }
        item { Field("Your name *", name, { name = it }, errors[BookingField.Name], capitalize = true) }
        item { Field("Your role (e.g. Owner, Practice manager)", role, { role = it }, null, capitalize = true) }
        item { Field("Organisation *", org, { org = it }, errors[BookingField.Organisation], capitalize = true) }
        item { BusinessTypeField(type, { type = it }, errors[BookingField.BusinessType]) }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                Field("City", city, { city = it }, null, Modifier.weight(1f), capitalize = true)
                Field("Country", country, { country = it }, null, Modifier.weight(1f), capitalize = true)
            }
        }
        item { Field("Phone (with country code)", phone, { phone = it }, errors[BookingField.Phone], keyboardType = KeyboardType.Phone) }
        item { Field("Email", email, { email = it.trim() }, errors[BookingField.Email], keyboardType = KeyboardType.Email) }
        item {
            Column {
                Text("Preferred time for a call (India time)", style = MaterialTheme.typography.bodyMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(Spacing.xs)) {
                    BookingRules.preferredTimes.forEach { t ->
                        FilterChip(selected = time == t, onClick = { time = if (time == t) "" else t }, label = { Text(t) })
                    }
                }
            }
        }
        item {
            OutlinedTextField(
                value = message,
                onValueChange = { message = it.take(BookingRules.MESSAGE_MAX) },
                label = { Text("What would you like to automate? (optional)") },
                supportingText = { Text("${message.length} / ${BookingRules.MESSAGE_MAX}") },
                isError = errors[BookingField.Message] != null,
                minLines = 3,
                modifier = Modifier.fillMaxWidth(),
            )
        }
        if (BookingRules.mayContainPatientData(message)) {
            item {
                NoticeCard(
                    text = "This looks like it may include patient details. " +
                        "Please remove them — we only need your business contact details.",
                    tone = NoticeTone.Warning,
                )
            }
        }
        if (errors.isNotEmpty()) {
            item { NoticeCard(text = "Please fix the highlighted fields.", tone = NoticeTone.Warning) }
        }
        if (problem.isNotBlank()) {
            item { NoticeCard(text = problem, tone = NoticeTone.Warning) }
        }
        item {
            Text(
                "By sending, you agree that we contact you about your audit. We use these business contact details " +
                    "only to arrange your audit, and email you a confirmation if you gave an email.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        if (sending) {
            item { LinearProgressIndicator(Modifier.fillMaxWidth()) }
        }
        item { PrimaryButtonFullWidth(if (sending) "Sending…" else "Send request", onClick = { submit() }, enabled = !sending) }
        if (offline) {
            item { FallbackButton("Send on WhatsApp instead") { trySend(viaWhatsApp = true) } }
            item { FallbackButton("Send by email instead") { trySend(viaWhatsApp = false) } }
        }
        item { TertiaryButton("Cancel", onClick = onBack) }
    }
}

@Composable
private fun FallbackButton(text: String, onClick: () -> Unit) = SecondaryButton(text, onClick = onClick, modifier = Modifier.fillMaxWidth())

@Composable
private fun Field(
    label: String,
    value: String,
    onChange: (String) -> Unit,
    error: String?,
    modifier: Modifier = Modifier.fillMaxWidth(),
    keyboardType: KeyboardType = KeyboardType.Text,
    capitalize: Boolean = false,
) {
    OutlinedTextField(
        value = value,
        onValueChange = { onChange(it.take(120)) },
        label = { Text(label) },
        isError = error != null,
        supportingText = error?.let { { Text(it) } },
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType,
            imeAction = ImeAction.Next,
            capitalization = if (capitalize) KeyboardCapitalization.Words else KeyboardCapitalization.None,
        ),
        modifier = modifier,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BusinessTypeField(value: String, onChange: (String) -> Unit, error: String?) {
    var expanded by rememberSaveable { mutableStateOf(false) }
    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
        OutlinedTextField(
            value = value,
            onValueChange = {},
            readOnly = true,
            label = { Text("Business type *") },
            isError = error != null,
            supportingText = error?.let { { Text(it) } },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
            modifier = Modifier.fillMaxWidth().menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable),
        )
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            BookingRules.businessTypes.forEach { t ->
                DropdownMenuItem(text = { Text(t) }, onClick = {
                    onChange(t)
                    expanded = false
                })
            }
        }
    }
}

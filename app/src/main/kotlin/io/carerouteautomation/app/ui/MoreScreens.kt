package io.carerouteautomation.app.ui

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.core.net.toUri
import io.carerouteautomation.app.BuildConfig
import io.carerouteautomation.app.core.domain.content.CareRouteContent
import io.carerouteautomation.app.core.ui.components.EmptyState
import io.carerouteautomation.app.core.ui.components.HeroCard
import io.carerouteautomation.app.core.ui.components.NoticeCard
import io.carerouteautomation.app.core.ui.components.PrimaryButtonFullWidth
import io.carerouteautomation.app.core.ui.components.SectionHeader
import io.carerouteautomation.app.core.ui.theme.Spacing
import io.carerouteautomation.app.ui.common.Body
import io.carerouteautomation.app.ui.common.Bullets
import io.carerouteautomation.app.ui.common.FounderPortrait
import io.carerouteautomation.app.ui.common.Heading
import io.carerouteautomation.app.ui.common.NavRow
import io.carerouteautomation.app.ui.common.Page

@Composable
fun MoreScreen(onFaq: () -> Unit, onSecurity: () -> Unit, onAbout: () -> Unit, onContact: () -> Unit, onSettings: () -> Unit) {
    val context = LocalContext.current
    Page(title = "More") {
        item { SectionHeader("Learn") }
        item { NavRow("FAQ", "Questions clinic owners ask us", Icons.Filled.Search, onFaq) }
        item { NavRow("Security & data approach", "HIPAA-aware and GDPR-aware, in plain words", Icons.Filled.Lock, onSecurity) }
        item { NavRow("About CareRoute & founder", "Who we are, and a note from Saurabh", Icons.Filled.Person, onAbout) }
        item {
            NavRow("Website", "carerouteautomation.io", Icons.Filled.Info) {
                ExternalActions.openUri(context, CareRouteContent.WEBSITE.toUri())
            }
        }
        item { SectionHeader("Contact") }
        item { NavRow("Contact us", "Call · WhatsApp · Email · LinkedIn", Icons.Filled.Call, onContact) }
        item { SectionHeader("App") }
        item { NavRow("Settings", "Theme, motion, data on this device", Icons.Filled.Settings, onSettings) }
        item {
            NavRow("Share app", null, Icons.Filled.Share) {
                ExternalActions.share(context, "CareRoute Automation — healthcare workflow & AI automation: ${CareRouteContent.WEBSITE}")
            }
        }
        item {
            Text(
                "Version ${BuildConfig.VERSION_NAME}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = Spacing.md),
            )
        }
    }
}

@Composable
fun FaqScreen(onBack: () -> Unit) {
    var query by rememberSaveable { mutableStateOf("") }
    val results = CareRouteContent.faqs.filter {
        query.isBlank() || it.question.contains(query, ignoreCase = true) || it.answer.contains(query, ignoreCase = true)
    }
    Page("FAQ", onBack = onBack) {
        item {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                label = { Text("Search questions") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )
        }
        if (results.isEmpty()) item { EmptyState("No matching questions", "Try another word, or ask us on WhatsApp.") }
        items(results, key = { it.question }) { faq -> FaqItem(faq.question, faq.answer) }
        item { Body(CareRouteContent.NO_MEDICAL_ADVICE, muted = true) }
    }
}

@Composable
private fun FaqItem(question: String, answer: String) {
    var open by rememberSaveable(question) { mutableStateOf(false) }
    OutlinedCard(Modifier.fillMaxWidth().animateContentSize()) {
        Column(
            Modifier
                .clickable(role = Role.Button) { open = !open }
                .semantics { stateDescription = if (open) "Expanded" else "Collapsed" }
                .padding(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.xs),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(question, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                Icon(if (open) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown, contentDescription = null)
            }
            if (open) Text(answer, style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Composable
fun SecurityScreen(onBack: () -> Unit) {
    Page("Security & data approach", onBack = onBack) {
        item { Heading("Privacy-first by design") }
        item { Body("Patient trust is the job. Every workflow we build follows HIPAA-aware and GDPR-aware practices from day one.") }
        items(CareRouteContent.security, key = { it.first }) { (title, body) ->
            OutlinedCard(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(Spacing.md)) {
                    Text(title, style = MaterialTheme.typography.titleMedium)
                    Text(body, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
        item { NoticeCard(text = CareRouteContent.SECURITY_DISCLAIMER) }
        item { Heading("This app") }
        item {
            Bullets(
                listOf(
                    "The app asks only for business contact details. Please never enter patient information.",
                    "Your quiz answers, ROI numbers and chat stay on this phone.",
                    "Booking requests go from your phone through WhatsApp or email, which you check before sending.",
                    "No ads and no tracking.",
                ),
            )
        }
    }
}

@Composable
fun AboutScreen(onBack: () -> Unit, onBook: () -> Unit) {
    val context = LocalContext.current
    Page("About", onBack = onBack) {
        item {
            HeroCard(
                eyebrow = CareRouteContent.TAGLINE,
                headline = CareRouteContent.COMPANY_NAME,
                body = "We automatically route every patient, task and piece of data to the right place, at the right time, " +
                    "with no manual effort — so healthcare teams spend their time on care, not admin.",
            )
        }
        item { SectionHeader("Meet the founder") }
        item { FounderPortrait() }
        item {
            Text(
                "A note from the founder",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
            )
        }
        items(CareRouteContent.founderNote) { Body(it) }
        item {
            OutlinedCard(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(Spacing.md), verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                    Text("Background", style = MaterialTheme.typography.titleMedium)
                    Bullets(listOf("3 years in pharma & healthcare", "Ex-Medical Coder, Knack RCM", "Healthcare AI Educator"))
                }
            }
        }
        item {
            Column {
                NavRow("Saurabh on LinkedIn", null, Icons.Filled.Face) {
                    ExternalActions.openUri(context, CareRouteContent.LINKEDIN_FOUNDER.toUri())
                }
                NavRow("CareRoute on LinkedIn", null, Icons.Filled.Star) {
                    ExternalActions.openUri(context, CareRouteContent.LINKEDIN_COMPANY.toUri())
                }
            }
        }
        item { NoticeCard(title = CareRouteContent.FOUNDING_CLIENT_TITLE, text = CareRouteContent.FOUNDING_CLIENT_BODY) }
        item { PrimaryButtonFullWidth("Talk to Saurabh", onClick = onBook) }
        item { Body(CareRouteContent.NO_MEDICAL_ADVICE, muted = true) }
    }
}

@Composable
fun ContactScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    Page("Contact us", onBack = onBack) {
        item { NavRow("Call", CareRouteContent.PHONE_DISPLAY, Icons.Filled.Call) { ExternalActions.dial(context) } }
        item { NavRow("WhatsApp", CareRouteContent.PHONE_DISPLAY, Icons.Filled.Share) { ExternalActions.openWhatsApp(context) } }
        item { NavRow("Email", CareRouteContent.EMAIL, Icons.Filled.Email) { ExternalActions.email(context, subject = "Hello CareRoute") } }
        item {
            NavRow("CareRoute on LinkedIn", null, Icons.Filled.Star) {
                ExternalActions.openUri(context, CareRouteContent.LINKEDIN_COMPANY.toUri())
            }
        }
        item {
            NavRow("Saurabh Dubey on LinkedIn", null, Icons.Filled.Face) {
                ExternalActions.openUri(context, CareRouteContent.LINKEDIN_FOUNDER.toUri())
            }
        }
        item { NavRow("Location", CareRouteContent.LOCATION, Icons.Filled.LocationOn) {} }
    }
}

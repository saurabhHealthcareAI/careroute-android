package io.carerouteautomation.app.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.selectable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import io.carerouteautomation.app.core.domain.content.CareRouteContent
import io.carerouteautomation.app.core.domain.quiz.Quiz
import io.carerouteautomation.app.core.ui.components.EmptyState
import io.carerouteautomation.app.core.ui.components.IconBadge
import io.carerouteautomation.app.core.ui.components.PrimaryButtonFullWidth
import io.carerouteautomation.app.core.ui.components.ServiceTile
import io.carerouteautomation.app.core.ui.components.TertiaryButton
import io.carerouteautomation.app.core.ui.theme.Spacing
import io.carerouteautomation.app.ui.common.Body
import io.carerouteautomation.app.ui.common.Bullets
import io.carerouteautomation.app.ui.common.Heading
import io.carerouteautomation.app.ui.common.NavRow
import io.carerouteautomation.app.ui.common.Page
import io.carerouteautomation.app.ui.common.StickyAction
import io.carerouteautomation.app.ui.common.vector

@Composable
fun ServicesScreen(onOpenService: (String) -> Unit, onOpenIndustry: (String) -> Unit, onOpenQuiz: () -> Unit) {
    var tab by rememberSaveable { mutableIntStateOf(0) }
    Page(title = "Services") {
        item {
            Card(onClick = onOpenQuiz, colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
                Column(Modifier.padding(Spacing.md)) {
                    Text("Not sure where to start?", style = MaterialTheme.typography.titleMedium)
                    Text(
                        "Take the 30-second quiz →",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
            }
        }
        item {
            SecondaryTabRow(selectedTabIndex = tab) {
                Tab(selected = tab == 0, onClick = { tab = 0 }, text = { Text("Services (${CareRouteContent.services.size})") })
                Tab(selected = tab == 1, onClick = { tab = 1 }, text = { Text("Industries") })
            }
        }
        if (tab == 0) {
            items(CareRouteContent.services, key = { it.id }) { s ->
                ServiceTile(s.title, s.benefit, s.icon.vector(), onClick = { onOpenService(s.id) }, modifier = Modifier.fillMaxWidth())
            }
        } else {
            items(CareRouteContent.industries, key = { it.id }) { ind ->
                NavRow(title = ind.name, subtitle = ind.intro, onClick = { onOpenIndustry(ind.id) })
            }
            item { Body("Not listed? Ask us — we work with most kinds of care teams.", muted = true) }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ServiceDetailScreen(id: String, onBack: () -> Unit, onBook: (String) -> Unit, onSeeAll: () -> Unit) {
    val s = CareRouteContent.service(id)
    if (s == null) {
        Page("Service", onBack = onBack) {
            item {
                EmptyState(
                    "We couldn't find that service",
                    "It may have been renamed.",
                    actionText = "See all services",
                    onAction = onSeeAll,
                )
            }
        }
        return
    }
    Page(
        title = s.title,
        onBack = onBack,
        bottomBar = { StickyAction { PrimaryButtonFullWidth("Book Free Audit", onClick = { onBook("Interested in: ${s.title}") }) } },
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconBadge(s.icon.vector())
                Heading(s.title, Modifier.padding(start = Spacing.md))
            }
        }
        item { Body(s.benefit) }
        item { Heading("What we automate") }
        item { Bullets(s.points) }
        item { Heading("Works with") }
        item {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(Spacing.xs)) {
                CareRouteContent.integrations.forEach { SuggestionChip(onClick = {}, label = { Text(it) }) }
            }
        }
        item { Body(CareRouteContent.GO_LIVE_NOTE, muted = true) }
    }
}

@Composable
fun IndustryDetailScreen(id: String, onBack: () -> Unit, onOpenService: (String) -> Unit, onBook: (String, String) -> Unit) {
    val ind = CareRouteContent.industry(id)
    if (ind == null) {
        Page("Industry", onBack = onBack) { item { EmptyState("We couldn't find that page", "Try the Services tab.") } }
        return
    }
    Page(
        title = ind.name,
        onBack = onBack,
        bottomBar = { StickyAction { PrimaryButtonFullWidth("Book Free Audit", onClick = { onBook(ind.name, "") }) } },
    ) {
        item { Heading(ind.name) }
        item { Body(ind.intro) }
        item { Heading("Recommended services") }
        items(ind.recommendedServiceIds.mapNotNull { CareRouteContent.service(it) }, key = { it.id }) { s ->
            ServiceTile(s.title, s.benefit, s.icon.vector(), onClick = { onOpenService(s.id) }, modifier = Modifier.fillMaxWidth())
        }
    }
}

/** Find Your Automation: 3 questions → plan → prefilled booking. */
@Composable
fun QuizScreen(onBack: () -> Unit, onOpenService: (String) -> Unit, onBook: (String, String) -> Unit) {
    var step by rememberSaveable { mutableIntStateOf(0) }
    val answers = remember { mutableStateMapOf<String, String>() }
    val total = Quiz.questions.size

    if (step < total) {
        val q = Quiz.questions[step]
        Page("Find your automation", onBack = { if (step == 0) onBack() else step-- }) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(Spacing.xs)) {
                    Text("Question ${step + 1} of $total", style = MaterialTheme.typography.labelLarge)
                    LinearProgressIndicator(progress = { (step + 1f) / total }, modifier = Modifier.fillMaxWidth())
                }
            }
            item { Text(q.question, style = MaterialTheme.typography.headlineSmall) }
            items(q.options, key = { it.id }) { opt ->
                val selected = answers[q.key] == opt.id
                OutlinedCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .selectable(selected = selected, role = Role.RadioButton, onClick = {
                            answers[q.key] = opt.id
                            step++
                        })
                        .semantics { stateDescription = if (selected) "Selected" else "Not selected" },
                ) {
                    Row(Modifier.padding(Spacing.md), verticalAlignment = Alignment.CenterVertically) {
                        Text(opt.label, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                        if (selected) Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        }
    } else {
        val plan = Quiz.plan(answers.toMap())
        val type = Quiz.questions.first().options.firstOrNull { it.id == answers["type"] }?.label.orEmpty()
        Page("Your automation plan", onBack = { step = total - 1 }) {
            item { Text("Your top 3 automations", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary) }
            item { Text(plan.headline, style = MaterialTheme.typography.headlineSmall) }
            items(plan.services, key = { it.id }) { s ->
                ServiceTile(s.title, s.benefit, s.icon.vector(), onClick = { onOpenService(s.id) }, modifier = Modifier.fillMaxWidth())
            }
            item { Body("Start with: ${plan.services.first().title}. Typical go-live 2–4 weeks (not guaranteed).", muted = true) }
            item { PrimaryButtonFullWidth("Book Free Audit with these answers", onClick = { onBook(type, plan.summary) }) }
            item {
                TertiaryButton("Retake quiz", onClick = {
                    answers.clear()
                    step = 0
                })
            }
        }
    }
}

package io.carerouteautomation.app.core.ui.preview

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Call
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import io.carerouteautomation.app.core.ui.components.BookAuditFab
import io.carerouteautomation.app.core.ui.components.EmptyState
import io.carerouteautomation.app.core.ui.components.ErrorState
import io.carerouteautomation.app.core.ui.components.HeroCard
import io.carerouteautomation.app.core.ui.components.NoticeCard
import io.carerouteautomation.app.core.ui.components.NoticeTone
import io.carerouteautomation.app.core.ui.components.OfflineBanner
import io.carerouteautomation.app.core.ui.components.PrimaryButton
import io.carerouteautomation.app.core.ui.components.PrimaryButtonFullWidth
import io.carerouteautomation.app.core.ui.components.SecondaryButton
import io.carerouteautomation.app.core.ui.components.SectionHeader
import io.carerouteautomation.app.core.ui.components.ServiceTile
import io.carerouteautomation.app.core.ui.components.SkeletonListItem
import io.carerouteautomation.app.core.ui.components.StatusChip
import io.carerouteautomation.app.core.ui.components.StepItem
import io.carerouteautomation.app.core.ui.components.TertiaryButton
import io.carerouteautomation.app.core.ui.theme.CareRoute
import io.carerouteautomation.app.core.ui.theme.CareRouteTheme
import io.carerouteautomation.app.core.ui.theme.Spacing

// ---------- Previews: open this file in Android Studio and use Split/Design view ----------

@CareRoutePreviews
@Composable
private fun ColorTokensPreview() = CareRouteTheme {
    Surface(color = MaterialTheme.colorScheme.background) {
        Column(Modifier.padding(Spacing.md), verticalArrangement = Arrangement.spacedBy(Spacing.xs)) {
            Text("Colour tokens", style = MaterialTheme.typography.headlineSmall)
            val c = MaterialTheme.colorScheme
            val b = CareRoute.brand
            Swatch("primary (CTA)", c.primary, c.onPrimary)
            Swatch("secondary (brand navy)", c.secondary, c.onSecondary)
            Swatch("tertiary (accent)", c.tertiary, c.onTertiary)
            Swatch("primaryContainer", c.primaryContainer, c.onPrimaryContainer)
            Swatch("surface", c.surface, c.onSurface)
            Swatch("surfaceVariant", c.surfaceVariant, c.onSurfaceVariant)
            Swatch("hero", b.heroBackground, b.onHero)
            Swatch("warning", b.warningContainer, b.onWarningContainer)
            Swatch("error", c.error, c.onError)
        }
    }
}

@Composable
private fun Swatch(name: String, bg: Color, fg: Color) {
    Box(
        Modifier.fillMaxWidth().background(bg, MaterialTheme.shapes.small).padding(Spacing.sm),
    ) { Text(name, color = fg, style = MaterialTheme.typography.labelLarge) }
}

@CareRoutePreviews
@Composable
private fun TypeScalePreview() = CareRouteTheme {
    Surface {
        Column(Modifier.padding(Spacing.md)) {
            val t = MaterialTheme.typography
            Text("Less paperwork.", style = t.displaySmall)
            Text("Headline Medium", style = t.headlineMedium)
            Text("Headline Small", style = t.headlineSmall)
            Text("Title Large", style = t.titleLarge)
            Text("Title Medium", style = t.titleMedium)
            Text("Body Large — the default reading size, 16 sp.", style = t.bodyLarge)
            Text("Body Medium — secondary text.", style = t.bodyMedium)
            Text("Body Small — captions and footnotes.", style = t.bodySmall)
            Text("LABEL LARGE", style = t.labelLarge)
        }
    }
}

@CareRoutePreviews
@Composable
private fun ButtonsPreview() = CareRouteTheme {
    Surface {
        Column(Modifier.padding(Spacing.md), verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
            PrimaryButtonFullWidth("Book Free Automation Audit", onClick = {})
            PrimaryButton("Sending…", onClick = {}, loading = true, modifier = Modifier.fillMaxWidth())
            PrimaryButton("Disabled", onClick = {}, enabled = false, modifier = Modifier.fillMaxWidth())
            SecondaryButton("Share result", onClick = {}, modifier = Modifier.fillMaxWidth())
            TertiaryButton("Skip", onClick = {})
            Row(horizontalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                BookAuditFab(onClick = {}, expanded = true)
                BookAuditFab(onClick = {}, expanded = false)
            }
        }
    }
}

@CareRoutePreviews
@Composable
private fun CardsPreview() = CareRouteTheme {
    Surface(color = MaterialTheme.colorScheme.background) {
        Column(
            Modifier.padding(Spacing.md).verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(Spacing.md),
        ) {
            HeroCard(
                eyebrow = "Automate the admin. Elevate the care.",
                headline = "Less paperwork. More patient care.",
                body = "AI and workflow automation for clinics, hospitals, labs, pharmacies and billing teams.",
                action = { PrimaryButtonFullWidth("Book Free Automation Audit", onClick = {}) },
            )
            SectionHeader("What we automate", actionText = "See all", onAction = {})
            Row(horizontalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                ServiceTile(
                    "Booking & WhatsApp Reminders",
                    "Fewer no-shows with automatic reminders and waitlist offers.",
                    Icons.Outlined.DateRange,
                    onClick = {},
                    modifier = Modifier.weight(1f),
                )
                ServiceTile(
                    "AI Receptionist & 24/7 Chat",
                    "Answers calls and messages, books, routes urgent cases.",
                    Icons.Outlined.Call,
                    onClick = {},
                    modifier = Modifier.weight(1f),
                )
            }
            NoticeCard("Please don't share patient information here.", tone = NoticeTone.Warning)
            NoticeCard("These are planning estimates, not guarantees.", title = "Planning estimates")
            Row(horizontalArrangement = Arrangement.spacedBy(Spacing.xs)) {
                StatusChip("New", Icons.Outlined.Notifications, emphasised = true)
                StatusChip("Contacted", Icons.Outlined.Email)
                StatusChip("Won", Icons.Outlined.Star)
                StatusChip("Audit booked", Icons.Outlined.CheckCircle)
            }
            Column {
                StepItem(1, "Discover", "A free audit call to find the 2–3 best tasks to automate first.", isLast = false)
                StepItem(2, "Map the Route", "We map your current workflow and the automated one.", isLast = false)
                StepItem(3, "Automate", "We build, connect, test and train your staff.", isLast = false)
                StepItem(4, "Optimize", "We monitor results and add workflows over time.", isLast = true)
            }
        }
    }
}

@CareRoutePreviews
@Composable
private fun StatesPreview() = CareRouteTheme {
    Surface {
        Column(Modifier.padding(vertical = Spacing.md), horizontalAlignment = Alignment.CenterHorizontally) {
            OfflineBanner(onRetry = {})
            Column(Modifier.padding(Spacing.md).widthIn(max = Spacing.maxContentWidth)) {
                SkeletonListItem()
                SkeletonListItem()
            }
            EmptyState("No insights yet", "New articles will appear here. Check back soon.")
            ErrorState("We couldn't load insights. Check your connection and try again.", onRetry = {})
            Box(Modifier.size(1.dp))
        }
    }
}

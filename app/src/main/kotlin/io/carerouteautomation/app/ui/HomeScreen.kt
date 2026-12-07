package io.carerouteautomation.app.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import io.carerouteautomation.app.R
import io.carerouteautomation.app.core.domain.content.CareRouteContent
import io.carerouteautomation.app.core.ui.components.HeroCard
import io.carerouteautomation.app.core.ui.components.PrimaryButtonFullWidth
import io.carerouteautomation.app.core.ui.components.SecondaryButton
import io.carerouteautomation.app.core.ui.components.SectionHeader
import io.carerouteautomation.app.core.ui.components.ServiceTile
import io.carerouteautomation.app.core.ui.components.StepItem
import io.carerouteautomation.app.core.ui.preview.CareRoutePreviews
import io.carerouteautomation.app.core.ui.theme.CareRoute
import io.carerouteautomation.app.core.ui.theme.CareRouteTheme
import io.carerouteautomation.app.core.ui.theme.Spacing
import io.carerouteautomation.app.ui.common.Body
import io.carerouteautomation.app.ui.common.vector

@Composable
fun HomeScreen(
    onBookAudit: () -> Unit,
    onOpenService: (String) -> Unit = {},
    onOpenIndustry: (String) -> Unit = {},
    onOpenQuiz: () -> Unit = {},
    onOpenAbout: () -> Unit = {},
    onSeeAllServices: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    Surface(modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                modifier = Modifier
                    .widthIn(max = Spacing.maxContentWidth)
                    .fillMaxWidth()
                    .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal)),
                contentPadding = PaddingValues(horizontal = Spacing.pageCompact, vertical = Spacing.md),
                verticalArrangement = Arrangement.spacedBy(Spacing.lg),
            ) {
                item { BrandRow() }
                item {
                    HeroCard(
                        eyebrow = stringResource(R.string.home_eyebrow),
                        headline = stringResource(R.string.home_headline),
                        body = stringResource(R.string.home_body),
                        action = { PrimaryButtonFullWidth(stringResource(R.string.cta_book_audit), onClick = onBookAudit) },
                    )
                }
                item { BeforeAfterCard() }
                item {
                    SectionHeader(
                        "What we automate",
                        subtitle = "Start with the one that hurts most.",
                        actionText = "See all",
                        onAction = onSeeAllServices,
                    )
                }
                CareRouteContent.services.take(6).chunked(2).forEach { row ->
                    item {
                        Row(horizontalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                            row.forEach { s ->
                                ServiceTile(s.title, s.benefit, s.icon.vector(), onClick = {
                                    onOpenService(s.id)
                                }, modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
                item { SectionHeader("Who we help") }
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                        items(CareRouteContent.industries, key = { it.id }) { ind ->
                            OutlinedCard(onClick = { onOpenIndustry(ind.id) }, modifier = Modifier.widthIn(min = 160.dp, max = 220.dp)) {
                                Column(Modifier.padding(Spacing.md)) {
                                    Text(ind.name, style = MaterialTheme.typography.titleMedium)
                                }
                            }
                        }
                    }
                }
                item {
                    Card(
                        onClick = onOpenQuiz,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                    ) {
                        Column(Modifier.padding(Spacing.md), verticalArrangement = Arrangement.spacedBy(Spacing.xs)) {
                            Text("Find your automation", style = MaterialTheme.typography.titleLarge)
                            Text(
                                "Three questions. Your top three automations. Takes about 30 seconds.",
                                style = MaterialTheme.typography.bodyMedium,
                            )
                            Text("Start the quiz →", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
                item { SectionHeader(stringResource(R.string.home_how_it_works)) }
                item {
                    Column {
                        CareRouteContent.steps.forEachIndexed { i, step ->
                            StepItem(i + 1, step.title, step.body, isLast = i == CareRouteContent.steps.lastIndex)
                        }
                    }
                }
                item { Body(CareRouteContent.GO_LIVE_NOTE, muted = true) }
                item { FounderCard(onOpenAbout) }
                item {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = CareRoute.brand.heroBackground,
                            contentColor = CareRoute.brand.onHero,
                        ),
                    ) {
                        Column(Modifier.padding(Spacing.md), verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                            Text(CareRouteContent.FOUNDING_CLIENT_TITLE, style = MaterialTheme.typography.titleLarge)
                            Text(
                                CareRouteContent.FOUNDING_CLIENT_BODY,
                                style = MaterialTheme.typography.bodyMedium,
                                color = CareRoute.brand.onHeroMuted,
                            )
                            PrimaryButtonFullWidth("Book Free Audit", onClick = onBookAudit)
                        }
                    }
                }
                item { Body(CareRouteContent.NO_MEDICAL_ADVICE, muted = true) }
            }
        }
    }
}

/** The website logo and name, so the app reads as the same brand as carerouteautomation.io. */
@Composable
private fun BrandRow() {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        Image(painterResource(R.drawable.ic_brand_logo), contentDescription = null, modifier = Modifier.size(36.dp))
        Text("CareRoute Automation", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun BeforeAfterCard() {
    OutlinedCard {
        Column(Modifier.padding(Spacing.md), verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
            Text("A clinic's day: before and after", style = MaterialTheme.typography.titleMedium)
            CareRouteContent.beforeAfter.take(3).forEach { (time, before, after) ->
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(time, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                    Text("Before: $before", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("After: $after", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}

@Composable
private fun FounderCard(onOpenAbout: () -> Unit) {
    OutlinedCard {
        Row(Modifier.padding(Spacing.md), verticalAlignment = Alignment.CenterVertically) {
            Surface(shape = CircleShape, color = MaterialTheme.colorScheme.primaryContainer, modifier = Modifier.size(56.dp)) {
                Box(contentAlignment = Alignment.Center) {
                    Text("SD", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                }
            }
            Column(Modifier.weight(1f).padding(start = Spacing.md)) {
                Text(CareRouteContent.FOUNDER_NAME, style = MaterialTheme.typography.titleMedium)
                Text(
                    CareRouteContent.FOUNDER_TITLE,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text("3 years in pharma & healthcare · Ex-Medical Coder", style = MaterialTheme.typography.bodySmall)
            }
        }
        Box(Modifier.padding(start = Spacing.md, bottom = Spacing.sm)) { SecondaryButton("About", onClick = onOpenAbout) }
    }
}

@CareRoutePreviews
@Composable
private fun HomeScreenPreview() = CareRouteTheme { HomeScreen(onBookAudit = {}) }

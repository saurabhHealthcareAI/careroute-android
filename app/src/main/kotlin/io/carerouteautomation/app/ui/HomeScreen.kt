package io.carerouteautomation.app.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import io.carerouteautomation.app.R
import io.carerouteautomation.app.core.ui.components.EmptyState
import io.carerouteautomation.app.core.ui.components.HeroCard
import io.carerouteautomation.app.core.ui.components.PrimaryButtonFullWidth
import io.carerouteautomation.app.core.ui.components.SectionHeader
import io.carerouteautomation.app.core.ui.components.StepItem
import io.carerouteautomation.app.core.ui.preview.CareRoutePreviews
import io.carerouteautomation.app.core.ui.theme.CareRouteTheme
import io.carerouteautomation.app.core.ui.theme.Spacing

/** First version of Home (hero + how it works). The full Home from the UI spec ships in Deliverable 4. */
@Composable
fun HomeScreen(onBookAudit: () -> Unit, modifier: Modifier = Modifier) {
    Surface(modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            Column(
                modifier = Modifier
                    .widthIn(max = Spacing.maxContentWidth)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal))
                    .padding(horizontal = Spacing.pageCompact, vertical = Spacing.md),
                verticalArrangement = Arrangement.spacedBy(Spacing.lg),
            ) {
                HeroCard(
                    eyebrow = stringResource(R.string.home_eyebrow),
                    headline = stringResource(R.string.home_headline),
                    body = stringResource(R.string.home_body),
                    action = { PrimaryButtonFullWidth(stringResource(R.string.cta_book_audit), onClick = onBookAudit) },
                )
                SectionHeader(stringResource(R.string.home_how_it_works))
                Column {
                    StepItem(1, stringResource(R.string.step1_title), stringResource(R.string.step1_body), isLast = false)
                    StepItem(2, stringResource(R.string.step2_title), stringResource(R.string.step2_body), isLast = false)
                    StepItem(3, stringResource(R.string.step3_title), stringResource(R.string.step3_body), isLast = false)
                    StepItem(4, stringResource(R.string.step4_title), stringResource(R.string.step4_body), isLast = true)
                }
                Text(
                    stringResource(R.string.go_live_note),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

/** Temporary screen for tabs whose feature ships in Deliverable 4. Offers WhatsApp so it's never a dead end. */
@Composable
fun InProgressScreen(onWhatsApp: () -> Unit, modifier: Modifier = Modifier) {
    Surface(modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Box(Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal)), contentAlignment = Alignment.Center) {
            EmptyState(
                title = stringResource(R.string.in_progress_title),
                message = stringResource(R.string.in_progress_body),
                actionText = stringResource(R.string.whatsapp_us),
                onAction = onWhatsApp,
            )
        }
    }
}

@CareRoutePreviews
@Composable
private fun HomeScreenPreview() = CareRouteTheme { HomeScreen(onBookAudit = {}) }

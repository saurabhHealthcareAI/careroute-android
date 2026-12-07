package io.carerouteautomation.app.core.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import io.carerouteautomation.app.core.ui.R
import io.carerouteautomation.app.core.ui.theme.Spacing

/**
 * The ONE main action of a screen (e.g. "Book Free Automation Audit", "Send request").
 * 56 dp tall, full width on phones. Shows a spinner and blocks double taps while [loading].
 */
@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    loading: Boolean = false,
    loadingText: String = text,
    leadingIcon: ImageVector? = null,
) {
    Button(
        onClick = { if (!loading) onClick() },
        enabled = enabled,
        modifier = modifier
            .heightIn(min = 56.dp)
            .semantics { if (loading) stateDescription = loadingText },
        shape = MaterialTheme.shapes.large,
        contentPadding = ButtonDefaults.ContentPadding,
    ) {
        ButtonContent(text = if (loading) loadingText else text, icon = leadingIcon, loading = loading)
    }
}

/** Second-level action next to a primary one (e.g. "Share result"). */
@Composable
fun SecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    leadingIcon: ImageVector? = null,
) {
    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.heightIn(min = Spacing.minTouchTarget),
        shape = MaterialTheme.shapes.large,
    ) {
        ButtonContent(text = text, icon = leadingIcon, loading = false)
    }
}

/** Low-emphasis action (e.g. "Skip", "See all"). Still a full 48 dp target. */
@Composable
fun TertiaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    TextButton(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.heightIn(min = Spacing.minTouchTarget),
    ) {
        Text(text = text, style = MaterialTheme.typography.labelLarge)
    }
}

/** Brand-coloured button for "Message us on WhatsApp". Icon is passed in from the drawable set. */
@Composable
fun WhatsAppButton(
    text: String,
    onClick: () -> Unit,
    icon: @Composable () -> Unit,
    containerColor: Color,
    modifier: Modifier = Modifier,
) {
    Button(
        onClick = onClick,
        modifier = modifier.heightIn(min = 56.dp),
        shape = MaterialTheme.shapes.large,
        colors = ButtonDefaults.buttonColors(containerColor = containerColor, contentColor = Color.White),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            icon()
            Spacer(Modifier.width(Spacing.xs))
            Text(text, style = MaterialTheme.typography.labelLarge, textAlign = TextAlign.Center)
        }
    }
}

/**
 * Floating "Book Free Audit" button shown on public screens, keeping booking within one tap.
 * Collapses to icon-only while the user scrolls down ([expanded] = false) but keeps its label for TalkBack.
 */
@Composable
fun BookAuditFab(
    onClick: () -> Unit,
    expanded: Boolean,
    modifier: Modifier = Modifier,
    text: String = stringResource(R.string.core_ui_book_free_audit),
) {
    ExtendedFloatingActionButton(
        onClick = onClick,
        expanded = expanded,
        icon = { Icon(Icons.Outlined.DateRange, contentDescription = null) },
        text = { Text(text, style = MaterialTheme.typography.labelLarge) },
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary,
        modifier = modifier.semantics { contentDescription = text },
    )
}

@Composable
private fun ButtonContent(text: String, icon: ImageVector?, loading: Boolean) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
    ) {
        when {
            loading -> {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    strokeWidth = 2.dp,
                    color = LocalContentColor.current,
                )
                Spacer(Modifier.width(Spacing.xs))
            }
            icon != null -> {
                Icon(icon, contentDescription = null, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(Spacing.xs))
            }
        }
        Text(text, style = MaterialTheme.typography.labelLarge, textAlign = TextAlign.Center)
    }
}

/** Convenience: primary button that fills the width (phones). */
@Composable
fun PrimaryButtonFullWidth(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    loading: Boolean = false,
    loadingText: String = text,
) = PrimaryButton(
    text = text,
    onClick = onClick,
    modifier = modifier.fillMaxWidth(),
    enabled = enabled,
    loading = loading,
    loadingText = loadingText,
)

package io.carerouteautomation.app.core.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.carerouteautomation.app.core.ui.R
import io.carerouteautomation.app.core.ui.theme.CareRoute
import io.carerouteautomation.app.core.ui.theme.Spacing

/**
 * Skeleton placeholder. A soft shimmer runs only when animations are allowed;
 * with reduced motion it is a static block.
 */
@Composable
fun SkeletonBox(
    modifier: Modifier = Modifier,
    height: Dp = 16.dp,
    shape: Shape = MaterialTheme.shapes.small,
) {
    val brand = CareRoute.brand
    val motion = CareRoute.motion
    val brush = if (motion.reduced) {
        Brush.linearGradient(listOf(brand.skeletonBase, brand.skeletonBase))
    } else {
        val transition = rememberInfiniteTransition(label = "skeleton")
        val x by transition.animateFloat(
            initialValue = -400f,
            targetValue = 1200f,
            animationSpec = infiniteRepeatable(tween(1200, easing = LinearEasing), RepeatMode.Restart),
            label = "shimmer",
        )
        Brush.linearGradient(
            colors = listOf(brand.skeletonBase, brand.skeletonHighlight, brand.skeletonBase),
            start = androidx.compose.ui.geometry.Offset(x, 0f),
            end = androidx.compose.ui.geometry.Offset(x + 400f, 0f),
        )
    }
    Box(
        modifier
            .height(height)
            .clip(shape)
            .background(brush),
    )
}

/** Standard skeleton for a list row (blog post, lead). Announced once as "Loading". */
@Composable
fun SkeletonListItem(modifier: Modifier = Modifier) {
    val loading = stringResource(R.string.core_ui_loading)
    Row(
        modifier
            .fillMaxWidth()
            .padding(vertical = Spacing.sm)
            .semantics(mergeDescendants = true) { contentDescription = loading },
    ) {
        SkeletonBox(Modifier.size(56.dp), height = 56.dp, shape = MaterialTheme.shapes.medium)
        Spacer(Modifier.width(Spacing.sm))
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(Spacing.xs)) {
            SkeletonBox(Modifier.fillMaxWidth(0.8f), height = 18.dp)
            SkeletonBox(Modifier.fillMaxWidth(), height = 14.dp)
            SkeletonBox(Modifier.fillMaxWidth(0.5f), height = 14.dp)
        }
    }
}

/** Shared layout for empty and error states: icon, title, message, one action. */
@Composable
fun MessageState(
    icon: ImageVector,
    title: String,
    message: String,
    modifier: Modifier = Modifier,
    actionText: String? = null,
    onAction: (() -> Unit)? = null,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(Spacing.lg)
            .semantics { liveRegion = LiveRegionMode.Polite },
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            Modifier.size(64.dp).clip(MaterialTheme.shapes.extraLarge).background(MaterialTheme.colorScheme.surfaceVariant),
            contentAlignment = Alignment.Center,
        ) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(32.dp))
        }
        Spacer(Modifier.size(Spacing.md))
        Text(title, style = MaterialTheme.typography.titleLarge, textAlign = TextAlign.Center)
        Spacer(Modifier.size(Spacing.xs))
        Text(
            message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.widthIn(max = 420.dp),
        )
        if (actionText != null && onAction != null) {
            Spacer(Modifier.size(Spacing.lg))
            SecondaryButton(text = actionText, onClick = onAction)
        }
    }
}

@Composable
fun EmptyState(title: String, message: String, modifier: Modifier = Modifier, actionText: String? = null, onAction: (() -> Unit)? = null) =
    MessageState(Icons.Outlined.Info, title, message, modifier, actionText, onAction)

@Composable
fun ErrorState(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
    title: String = stringResource(R.string.core_ui_error_title),
) = MessageState(Icons.Outlined.Warning, title, message, modifier, stringResource(R.string.core_ui_try_again), onRetry)

/**
 * Thin bar shown under the top app bar while offline.
 * Icon + text (not colour alone); announced politely by TalkBack when it appears.
 */
@Composable
fun OfflineBanner(
    modifier: Modifier = Modifier,
    text: String = stringResource(R.string.core_ui_offline),
    onRetry: (() -> Unit)? = null,
) {
    val brand = CareRoute.brand
    Surface(
        modifier = modifier.fillMaxWidth().semantics { liveRegion = LiveRegionMode.Polite },
        color = brand.warningContainer,
        contentColor = brand.onWarningContainer,
    ) {
        Row(
            Modifier.padding(horizontal = Spacing.md, vertical = Spacing.xs),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(Icons.Outlined.Warning, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(Spacing.xs))
            Text(text, style = MaterialTheme.typography.labelMedium, modifier = Modifier.weight(1f))
            if (onRetry != null) {
                androidx.compose.material3.IconButton(onClick = onRetry) {
                    Icon(Icons.Outlined.Refresh, contentDescription = stringResource(R.string.core_ui_retry))
                }
            }
        }
    }
}

package io.carerouteautomation.app.ui.common

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.carerouteautomation.app.R
import io.carerouteautomation.app.core.domain.content.CareRouteContent
import io.carerouteautomation.app.core.ui.theme.Spacing

private const val FOUNDER_ALT = "Saurabh Dubey, Founder and CEO of CareRoute Automation"

// The portrait is 3:2 with the face in the upper middle; this keeps the face in frame for any crop.
private val FaceFocus = BiasAlignment(horizontalBias = 0f, verticalBias = -0.45f)

/** The founder photo, exactly as on carerouteautomation.io, cropped to [shape]. */
@Composable
fun FounderPhoto(modifier: Modifier = Modifier, shape: Shape = CircleShape, describe: Boolean = true) {
    Image(
        painter = painterResource(R.drawable.founder_saurabh),
        contentDescription = if (describe) FOUNDER_ALT else null,
        contentScale = ContentScale.Crop,
        alignment = FaceFocus,
        modifier = modifier.clip(shape),
    )
}

/** Round founder avatar for cards and lists. */
@Composable
fun FounderAvatar(size: Dp = 56.dp, describe: Boolean = false) {
    FounderPhoto(Modifier.size(size), CircleShape, describe)
}

/**
 * Large portrait with a name tag over the bottom edge, matching the founder block on the website.
 */
@Composable
fun FounderPortrait(modifier: Modifier = Modifier, shape: Shape = RoundedCornerShape(20.dp)) {
    Box(modifier.fillMaxWidth().aspectRatio(3f / 2f).clip(shape)) {
        FounderPhoto(Modifier.fillMaxSize(), shape)
        Box(
            Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(0.55f to Color.Transparent, 1f to Color(0xCC06111F))),
        )
        Column(Modifier.align(Alignment.BottomStart).padding(Spacing.md)) {
            Text(CareRouteContent.FOUNDER_NAME, style = MaterialTheme.typography.titleLarge, color = Color.White)
            Text(CareRouteContent.FOUNDER_TITLE, style = MaterialTheme.typography.bodyMedium, color = Color(0xFFCBD5E1))
        }
    }
}

/** Logo mark and two-tone name, as in the website header. */
@Composable
fun BrandWordmark(modifier: Modifier = Modifier) {
    Row(modifier, verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        Image(painterResource(R.drawable.ic_brand_logo), contentDescription = null, modifier = Modifier.size(36.dp))
        Text(
            buildAnnotatedString {
                append("CareRoute ")
                withStyle(SpanStyle(color = MaterialTheme.colorScheme.primary)) { append("Automation") }
            },
            style = MaterialTheme.typography.headlineSmall,
        )
    }
}

/** "Saurabh reads every request" strip with the founder's face, for booking screens. */
@Composable
fun FounderPromise(text: String) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(Spacing.md)) {
        FounderAvatar(48.dp)
        Column(Modifier.weight(1f)) {
            Text(CareRouteContent.FOUNDER_NAME, style = MaterialTheme.typography.titleMedium)
            Text(text, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

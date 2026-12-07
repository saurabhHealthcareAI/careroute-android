package io.carerouteautomation.app.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import io.carerouteautomation.app.core.domain.roi.Currency
import io.carerouteautomation.app.core.domain.roi.RoiCalculator
import io.carerouteautomation.app.core.domain.roi.RoiInput
import io.carerouteautomation.app.core.domain.roi.RoiResult
import io.carerouteautomation.app.core.ui.components.NoticeCard
import io.carerouteautomation.app.core.ui.components.PrimaryButtonFullWidth
import io.carerouteautomation.app.core.ui.components.SecondaryButton
import io.carerouteautomation.app.core.ui.theme.CareRoute
import io.carerouteautomation.app.core.ui.theme.Spacing
import io.carerouteautomation.app.ui.common.Page
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.roundToInt

private fun Currency.locale(): Locale = if (this == Currency.INR) Locale.Builder().setLanguage("en").setRegion("IN").build() else Locale.US

fun formatMoney(value: Double, currency: Currency): String =
    currency.symbol + NumberFormat.getIntegerInstance(currency.locale()).format(value.roundToInt())

@Composable
fun RoiScreen(onBook: (String) -> Unit) {
    var patients by rememberSaveable { mutableStateOf(40) }
    var staff by rememberSaveable { mutableStateOf(3) }
    var noShow by rememberSaveable { mutableStateOf(15) }
    var currency by rememberSaveable { mutableStateOf(Currency.INR) }
    var visitValue by rememberSaveable { mutableStateOf(Currency.INR.defaultVisitValue) }
    var showAssumptions by rememberSaveable { mutableStateOf(false) }
    val context = LocalContext.current

    val result = RoiCalculator.calculate(RoiInput(patients, staff, noShow, visitValue, currency))
    val hours = result.hoursSavedPerMonth.roundToInt()
    val summary = "My CareRoute planning estimate: about $hours staff hours given back, " +
        "${formatMoney(result.revenueRecoveredPerMonth, currency)} revenue recovered from fewer no-shows and " +
        "${formatMoney(result.adminCostSavedPerMonth, currency)} admin cost saved each month " +
        "($patients patients/day, $staff admin staff, $noShow% no-shows). Estimate only, not a guarantee."

    Page(title = "ROI calculator") {
        item {
            Text("Move the sliders to match your practice. You'll see a conservative estimate of what automation could return each month.")
        }
        item {
            SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                Currency.entries.forEachIndexed { i, c ->
                    SegmentedButton(
                        selected = currency == c,
                        onClick = {
                            currency = c
                            visitValue = c.defaultVisitValue
                        },
                        shape = SegmentedButtonDefaults.itemShape(i, Currency.entries.size),
                        label = { Text("${c.symbol} ${c.name}") },
                    )
                }
            }
        }
        item {
            OutlinedCard {
                Column(Modifier.padding(Spacing.md), verticalArrangement = Arrangement.spacedBy(Spacing.xs)) {
                    LabeledSlider("Patients per day", "$patients", patients.toFloat(), 1f..300f) { patients = it.roundToInt() }
                    LabeledSlider("Staff working on admin", "$staff", staff.toFloat(), 1f..20f) { staff = it.roundToInt() }
                    LabeledSlider("No-show rate", "$noShow%", noShow.toFloat(), 0f..50f) { noShow = it.roundToInt() }
                    LabeledSlider(
                        "Average visit value",
                        formatMoney(visitValue, currency),
                        visitValue.toFloat(),
                        currency.visitMin.toFloat()..currency.visitMax.toFloat(),
                    ) { visitValue = (it / 10f).roundToInt() * 10.0 }
                }
            }
        }
        item { ResultsCard(result, currency) }
        item { RoiBars(result) }
        item {
            NoticeCard(
                title = "Planning estimates",
                text = "These are estimates for planning, not a guarantee. Your audit gives real numbers.",
            )
        }
        item {
            TextButton(onClick = { showAssumptions = !showAssumptions }) {
                Text(if (showAssumptions) "Hide how we calculate this" else "How we calculate this")
            }
        }
        if (showAssumptions) {
            item {
                Text(
                    "• 24 working days a month, 8-hour days.\n" +
                        "• Hours saved: 4 minutes of admin saved per patient, capped at 40% of your admin staff's time.\n" +
                        "• No-shows: automated reminders prevent 30% of your current no-shows; " +
                        "each recovered visit is worth your average visit value.\n" +
                        "• Admin cost: hours saved × ${formatMoney(currency.defaultHourlyRate, currency)} per staff hour.",
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
        }
        item { SecondaryButton("Share result", onClick = { ExternalActions.share(context, summary) }, modifier = Modifier.fillMaxWidth()) }
        item { PrimaryButtonFullWidth("Get your personalised automation plan", onClick = { onBook(summary) }) }
    }
}

@Composable
private fun LabeledSlider(label: String, value: String, current: Float, range: ClosedFloatingPointRange<Float>, onChange: (Float) -> Unit) {
    Column {
        Row {
            Text(label, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
            Text(value, style = MaterialTheme.typography.titleMedium)
        }
        Slider(
            value = current.coerceIn(range),
            onValueChange = onChange,
            valueRange = range,
            modifier = Modifier.semantics { contentDescription = "$label, $value" },
        )
    }
}

@Composable
private fun ResultsCard(r: RoiResult, currency: Currency) {
    Card {
        Column(Modifier.padding(Spacing.md), verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
            Text("Estimated every month", style = MaterialTheme.typography.labelLarge)
            Metric("${r.hoursSavedPerMonth.roundToInt()} hrs", "staff hours given back")
            Metric(formatMoney(r.revenueRecoveredPerMonth, currency), "revenue recovered from fewer no-shows")
            Metric(formatMoney(r.adminCostSavedPerMonth, currency), "admin cost saved")
        }
    }
}

@Composable
private fun Metric(value: String, label: String) {
    Column {
        Text(value, style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary)
        Text(label, style = MaterialTheme.typography.bodyMedium)
    }
}

/** Two simple bar pairs drawn on Canvas, with a text summary for TalkBack. */
@Composable
private fun RoiBars(r: RoiResult) {
    val adminBefore = r.adminHoursPerMonth
    val adminAfter = r.adminHoursPerMonth - r.hoursSavedPerMonth
    val nsBefore = r.noShowsPerMonthBefore
    val nsAfter = r.noShowsPerMonthBefore - r.noShowsPreventedPerMonth
    val before = CareRoute.brand.chartBefore
    val after = CareRoute.brand.chartAfter
    OutlinedCard {
        Column(Modifier.padding(Spacing.md), verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
            BarPair("Admin hours per month", adminBefore, adminAfter, before, after)
            BarPair("No-shows per month", nsBefore, nsAfter, before, after)
            Text("Grey = before · Teal = after", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun BarPair(title: String, before: Double, after: Double, beforeColor: Color, afterColor: Color) {
    val b = before.roundToInt()
    val a = after.roundToInt()
    Column(Modifier.semantics(mergeDescendants = true) { contentDescription = "$title: before $b, after $a" }) {
        Text(title, style = MaterialTheme.typography.titleSmall)
        Row {
            Text("Before $b", style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
            Text("After $a", style = MaterialTheme.typography.bodySmall)
        }
        Canvas(Modifier.fillMaxWidth().height(44.dp)) {
            val max = maxOf(before, 1.0).toFloat()
            val barH = size.height / 2 - 4f
            drawRoundRect(beforeColor, Offset.Zero, Size(size.width * (before.toFloat() / max), barH), CornerRadius(8f))
            drawRoundRect(
                afterColor,
                Offset(0f, barH + 8f),
                Size(size.width * (after.toFloat() / max).coerceAtLeast(0f), barH),
                CornerRadius(8f),
            )
        }
    }
}

package io.carerouteautomation.app.core.domain.roi

import kotlin.math.min

/** Currencies shown in the calculator. We never fetch exchange rates: only the symbol and defaults change. */
enum class Currency(
    val symbol: String,
    val defaultHourlyRate: Double,
    val defaultVisitValue: Double,
    val visitMin: Double,
    val visitMax: Double,
) {
    INR("₹", 200.0, 800.0, 200.0, 5000.0),
    USD("$", 20.0, 120.0, 20.0, 500.0),
}

data class RoiInput(
    val patientsPerDay: Int = 40,
    val adminStaff: Int = 3,
    val noShowRatePercent: Int = 15,
    val averageVisitValue: Double = Currency.INR.defaultVisitValue,
    val currency: Currency = Currency.INR,
)

data class RoiResult(
    val hoursSavedPerMonth: Double,
    val revenueRecoveredPerMonth: Double,
    val adminCostSavedPerMonth: Double,
    val noShowsPerMonthBefore: Double,
    val noShowsPreventedPerMonth: Double,
    val adminHoursPerMonth: Double,
)

/**
 * Same planning estimate as the website's ROI calculator. These are estimates for planning, not a guarantee.
 * - 24 working days a month, 8-hour days.
 * - 4 minutes of admin saved per patient, capped at 40% of admin staff time.
 * - Automated reminders prevent 30% of current no-shows; each recovered visit is worth the average visit value.
 * - Admin cost saved = hours saved × hourly staff cost (₹200 or $20).
 */
object RoiCalculator {
    const val WORKING_DAYS = 24
    const val HOURS_PER_DAY = 8
    const val MINUTES_SAVED_PER_PATIENT = 4
    const val ADMIN_TIME_CAP = 0.40
    const val NO_SHOWS_PREVENTED = 0.30

    val PATIENTS_RANGE = 1..500
    val STAFF_RANGE = 1..50
    val NO_SHOW_RANGE = 0..60

    fun calculate(input: RoiInput): RoiResult {
        val patients = input.patientsPerDay.coerceIn(PATIENTS_RANGE)
        val staff = input.adminStaff.coerceIn(STAFF_RANGE)
        val noShowRate = input.noShowRatePercent.coerceIn(NO_SHOW_RANGE) / 100.0
        val visitValue = input.averageVisitValue.coerceAtLeast(0.0)

        val adminHours = staff.toDouble() * HOURS_PER_DAY * WORKING_DAYS
        val hours = min(patients.toDouble() * MINUTES_SAVED_PER_PATIENT * WORKING_DAYS / 60.0, adminHours * ADMIN_TIME_CAP)
        val noShows = patients.toDouble() * WORKING_DAYS * noShowRate
        val prevented = noShows * NO_SHOWS_PREVENTED
        return RoiResult(
            hoursSavedPerMonth = hours,
            revenueRecoveredPerMonth = prevented * visitValue,
            adminCostSavedPerMonth = hours * input.currency.defaultHourlyRate,
            noShowsPerMonthBefore = noShows,
            noShowsPreventedPerMonth = prevented,
            adminHoursPerMonth = adminHours,
        )
    }
}

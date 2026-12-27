package com.ebsecurity.shield.security

import android.app.KeyguardManager
import android.content.Context
import android.os.Build
import android.provider.Settings
import java.time.LocalDate
import java.time.temporal.ChronoUnit
import java.time.format.DateTimeParseException

data class SecurityCheck(
    val title: String,
    val detail: String,
    val passed: Boolean?,
)

data class SecurityAssessment(
    val score: Int,
    val passedChecks: Int,
    val verifiedChecks: Int,
    val checks: List<SecurityCheck>,
)

class SecurityChecker(private val context: Context) {
    fun assess(today: LocalDate = LocalDate.now()): SecurityAssessment {
        val keyguardManager =
            context.getSystemService(Context.KEYGUARD_SERVICE) as? KeyguardManager
        val isDeviceSecure = keyguardManager?.isDeviceSecure

        val patchDate = parsePatchDate(Build.VERSION.SECURITY_PATCH)
        val patchIsCurrent = patchDate?.let { date ->
            val daysSincePatch = ChronoUnit.DAYS.between(date, today)
            daysSincePatch in 0..90
        }

        val developerOptionsEnabled = Settings.Global.getInt(
            context.contentResolver,
            Settings.Global.DEVELOPMENT_SETTINGS_ENABLED,
            -1,
        ).takeIf { it == 0 || it == 1 }?.let { it == 1 }

        val checks = listOf(
            SecurityCheck(
                title = "Screen lock",
                detail = when (isDeviceSecure) {
                    true -> "A secure screen lock is enabled"
                    false -> "No secure screen lock is set"
                    null -> "Could not verify screen lock status"
                },
                passed = isDeviceSecure,
            ),
            SecurityCheck(
                title = "Android version",
                detail = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                    "Android 12 or newer"
                } else {
                    "Older than Android 12"
                },
                passed = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S,
            ),
            SecurityCheck(
                title = "Security patch",
                detail = when {
                    patchDate == null -> "Patch date is unavailable or unreadable"
                    patchIsCurrent == true -> "Patch is within the last 90 days"
                    else -> "Patch is more than 90 days old"
                },
                passed = patchIsCurrent,
            ),
            SecurityCheck(
                title = "Developer options",
                detail = when (developerOptionsEnabled) {
                    true -> "Developer options are enabled"
                    false -> "Developer options are off"
                    null -> "Could not verify developer options"
                },
                passed = developerOptionsEnabled?.not(),
            ),
        )
        val verifiedChecks = checks.filter { it.passed != null }
        val passedChecks = verifiedChecks.count { it.passed == true }
        val score = if (verifiedChecks.isEmpty()) {
            0
        } else {
            (passedChecks * 100) / verifiedChecks.size
        }

        return SecurityAssessment(
            score = score,
            passedChecks = passedChecks,
            verifiedChecks = verifiedChecks.size,
            checks = checks,
        )
    }

    private fun parsePatchDate(value: String): LocalDate? {
        if (value.isBlank()) return null
        return try {
            LocalDate.parse(value)
        } catch (_: DateTimeParseException) {
            null
        }
    }
}

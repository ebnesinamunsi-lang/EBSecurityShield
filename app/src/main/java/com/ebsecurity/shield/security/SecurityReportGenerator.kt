package com.ebsecurity.shield.security

import com.ebsecurity.shield.device.InstalledAppPermissions
import java.time.Instant

object SecurityReportGenerator {
    fun generate(
        assessment: SecurityAssessment,
        apps: List<InstalledAppPermissions>,
    ): String = buildString {
        appendLine("EB Security Shield - Security Scan Report")
        appendLine("Generated: ${Instant.now()}")
        appendLine()
        appendLine("Dashboard score: ${assessment.score}")
        appendLine("Verified checks passed: ${assessment.passedChecks} / ${assessment.verifiedChecks}")
        appendLine("Dashboard checks:")
        assessment.checks.forEach { check ->
            val status = when (check.passed) {
                true -> "Passed"
                false -> "Needs attention"
                null -> "Not verified"
            }
            appendLine("- ${check.title}: $status - ${check.detail}")
        }
        appendLine()
        appendLine("Installed app permission summary:")
        appendLine("- User-installed apps scanned: ${apps.size}")
        appendLine("- Apps declaring permissions: ${apps.count { it.permissions.isNotEmpty() }}")
        appendLine("- Total declared permission entries: ${apps.sumOf { it.permissions.size }}")
        appendLine()
        appendLine("Permission counts describe declarations only, not whether apps were granted or used permissions.")
    }
}

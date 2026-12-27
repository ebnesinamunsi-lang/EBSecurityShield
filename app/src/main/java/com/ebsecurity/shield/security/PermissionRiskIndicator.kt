package com.ebsecurity.shield.security

import com.ebsecurity.shield.device.InstalledAppPermissions

enum class PermissionRiskLevel(val label: String) {
    HIGH("Higher permission exposure"),
    ELEVATED("Sensitive permissions declared"),
    BASIC("No listed sensitive permissions"),
}

data class PermissionRisk(
    val app: InstalledAppPermissions,
    val level: PermissionRiskLevel,
    val indicators: List<String>,
)

object PermissionRiskIndicator {
    private val sensitivePermissionLabels = linkedMapOf(
        "SMS" to listOf("SEND_SMS", "RECEIVE_SMS", "READ_SMS", "RECEIVE_MMS"),
        "Camera" to listOf("CAMERA"),
        "Microphone" to listOf("RECORD_AUDIO"),
        "Location" to listOf("ACCESS_FINE_LOCATION", "ACCESS_COARSE_LOCATION", "ACCESS_BACKGROUND_LOCATION"),
        "Accessibility service" to listOf("BIND_ACCESSIBILITY_SERVICE"),
        "Device admin" to listOf("BIND_DEVICE_ADMIN"),
    )

    fun assess(app: InstalledAppPermissions): PermissionRisk {
        val declaredPermissions = app.permissions.toSet()
        val indicators = sensitivePermissionLabels
            .filterValues { permissionNames -> permissionNames.any(declaredPermissions::contains) }
            .keys
            .toList()

        val level = when {
            indicators.any { it in setOf("SMS", "Accessibility service", "Device admin") } ->
                PermissionRiskLevel.HIGH
            indicators.isNotEmpty() -> PermissionRiskLevel.ELEVATED
            else -> PermissionRiskLevel.BASIC
        }
        return PermissionRisk(app, level, indicators)
    }
}

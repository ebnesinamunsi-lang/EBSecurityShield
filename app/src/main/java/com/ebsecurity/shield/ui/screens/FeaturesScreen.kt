package com.ebsecurity.shield.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ebsecurity.shield.device.InstalledAppPermissions
import com.ebsecurity.shield.security.PermissionRisk
import com.ebsecurity.shield.security.PermissionRiskLevel
import com.ebsecurity.shield.security.PermissionRiskIndicator
import com.ebsecurity.shield.ui.components.ScreenHeader
import com.ebsecurity.shield.ui.components.StatusPill
import com.ebsecurity.shield.ui.theme.ShieldGreen
import com.ebsecurity.shield.ui.theme.ShieldMuted

data class Feature(
    val name: String,
    val description: String,
    val active: Boolean,
)

private val features = listOf(
    Feature("Security Dashboard", "Review the device security checks available today.", true),
    Feature("Device Information Checker", "View basic hardware and Android details.", true),
    Feature("Installed App Permission Checker", "List installed apps and their declared permissions.", true),
    Feature("Suspicious App Risk Indicator", "Shows permission-based indicators from declared permissions.", true),
    Feature("Wi-Fi Security Information", "Coming soon.", false),
    Feature("Safe URL Checker", "Coming soon.", false),
    Feature("Privacy Protection Guide", "Coming soon.", false),
    Feature("Security Alerts", "Coming soon.", false),
    Feature("Security Scan Report", "Coming soon.", false),
    Feature("Security Tips", "Coming soon.", false),
)

@Composable
fun FeaturesScreen(onFeatureClick: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        ScreenHeader(
            eyebrow = "What you can do",
            title = "Features",
            subtitle = "See the tools currently available in this version.",
        )
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            features.forEach { feature ->
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    onClick = { if (feature.active) onFeatureClick(feature.name) },
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = if (feature.active) Icons.Filled.CheckCircle else Icons.Filled.Lock,
                            contentDescription = null,
                            tint = if (feature.active) ShieldGreen else ShieldMuted,
                            modifier = Modifier.size(22.dp),
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(feature.name, style = MaterialTheme.typography.titleSmall)
                            Text(feature.description, style = MaterialTheme.typography.bodySmall, color = ShieldMuted)
                        }
                        if (feature.active) {
                            StatusPill(text = "Active", active = true)
                        } else {
                            StatusPill(text = "Coming soon", active = false)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun InstalledAppPermissionScreen(apps: List<InstalledAppPermissions>) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        ScreenHeader(
            eyebrow = "Installed applications",
            title = "App permissions",
            subtitle = "${apps.size} user-installed apps · requested permissions only",
        )
        apps.forEach { app ->
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(5.dp),
                ) {
                    Text(app.name, style = MaterialTheme.typography.titleSmall)
                    Text(app.packageName, style = MaterialTheme.typography.bodySmall, color = ShieldMuted)
                    Text(
                        text = app.permissions
                            .takeIf { it.isNotEmpty() }
                            ?.joinToString { permissionLabel(it) }
                            ?: "No permissions declared",
                        style = MaterialTheme.typography.bodySmall,
                        color = ShieldMuted,
                    )
                }

                @Composable
                fun PermissionRiskScreen(apps: List<InstalledAppPermissions>) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = 20.dp, vertical = 24.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        ScreenHeader(
                            eyebrow = "Permission-based indicator",
                            title = "App permission risks",
                            subtitle = "Indicators use declared permissions only; they do not prove app behavior or permission use.",
                        )
                        apps.map(PermissionRiskIndicator::assess).forEach { risk ->
                            PermissionRiskCard(risk)
                        }
                    }
                }

                @Composable
                private fun PermissionRiskCard(risk: PermissionRisk) {
                    val tint = when (risk.level) {
                        PermissionRiskLevel.HIGH -> MaterialTheme.colorScheme.error
                        PermissionRiskLevel.ELEVATED -> androidx.compose.ui.graphics.Color(0xFFFFC857)
                        PermissionRiskLevel.BASIC -> ShieldGreen
                    }
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(5.dp),
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Icon(Icons.Filled.Warning, contentDescription = null, tint = tint)
                                Text(risk.app.name, style = MaterialTheme.typography.titleSmall)
                            }
                            Text(risk.app.packageName, style = MaterialTheme.typography.bodySmall, color = ShieldMuted)
                            Text(risk.level.label, style = MaterialTheme.typography.labelMedium, color = tint)
                            Text(
                                risk.indicators.takeIf { it.isNotEmpty() }?.joinToString() ?: "No listed sensitive permissions",
                                style = MaterialTheme.typography.bodySmall,
                                color = ShieldMuted,
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun permissionLabel(permission: String): String {
    val suffix = permission.substringAfterLast('.')
    return suffix
        .removePrefix("READ_")
        .removePrefix("WRITE_")
        .lowercase()
        .replace('_', ' ')
        .replaceFirstChar { it.uppercase() }
}

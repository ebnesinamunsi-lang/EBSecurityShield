package com.ebsecurity.shield.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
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
import com.ebsecurity.shield.ui.theme.ShieldGreen
import com.ebsecurity.shield.ui.theme.ShieldMuted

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
            }
        }
    }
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

private fun permissionLabel(permission: String): String {
    return permission.substringAfterLast('.')
        .removePrefix("READ_")
        .removePrefix("WRITE_")
        .lowercase()
        .replace('_', ' ')
        .replaceFirstChar { it.uppercase() }
}

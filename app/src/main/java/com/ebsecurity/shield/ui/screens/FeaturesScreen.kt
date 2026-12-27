package com.ebsecurity.shield.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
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
    Feature("Suspicious App Risk Indicator", "Permission-based indicators from declared permissions.", true),
    Feature("Wi-Fi Security Information", "Shows the connected Wi-Fi name and security type when Android allows it.", true),
    Feature("Safe URL Checker", "Checks visible URL warning signs offline; this is not a guarantee.", true),
    Feature("Privacy Protection Guide", "Practical privacy guidance in Bengali and English.", true),
    Feature("Security Alerts", "Alerts on a score decrease when the app opens or resumes.", true),
    Feature("Security Scan Report", "Saves and shares a current dashboard and app-permission summary.", true),
    Feature("Security Tips", "Everyday security tips in Bengali.", true),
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
                        StatusPill(
                            text = if (feature.active) "Active" else "Coming soon",
                            active = feature.active,
                        )
                    }
                }
            }
        }
    }
}

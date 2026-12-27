package com.ebsecurity.shield.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ebsecurity.shield.security.SecurityAssessment
import com.ebsecurity.shield.ui.components.ScreenHeader
import com.ebsecurity.shield.ui.components.SectionTitle
import com.ebsecurity.shield.ui.components.SecurityCheckCard
import com.ebsecurity.shield.ui.theme.ShieldGreen
import com.ebsecurity.shield.ui.theme.ShieldGreenDark
import com.ebsecurity.shield.ui.theme.ShieldMuted

@Composable
fun DashboardScreen(assessment: SecurityAssessment) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        ScreenHeader(
            eyebrow = "EB Security Shield",
            title = "Security dashboard",
            subtitle = "A clear view of your device's security basics.",
        )

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.extraLarge,
            color = ShieldGreenDark,
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Icon(
                    imageVector = Icons.Filled.Shield,
                    contentDescription = null,
                    tint = ShieldGreen,
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "${assessment.score}",
                    style = MaterialTheme.typography.displayLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(text = "Security score", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "${assessment.passedChecks} of ${assessment.verifiedChecks} verified checks passed",
                    style = MaterialTheme.typography.bodySmall,
                    color = ShieldMuted,
                )
            }
        }

        Column {
            SectionTitle("Device checks")
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                assessment.checks.forEach { check ->
                    SecurityCheckCard(check)
                }
            }
        }
    }
}

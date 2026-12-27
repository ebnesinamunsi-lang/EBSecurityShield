package com.ebsecurity.shield.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.ebsecurity.shield.security.SecurityCheck
import com.ebsecurity.shield.ui.theme.ShieldGreen
import com.ebsecurity.shield.ui.theme.ShieldMuted
import com.ebsecurity.shield.ui.theme.ShieldRed
import com.ebsecurity.shield.ui.theme.ShieldWarning

@Composable
fun ScreenHeader(
    eyebrow: String,
    title: String,
    subtitle: String,
) {
    Column {
        Text(
            text = eyebrow.uppercase(),
            style = MaterialTheme.typography.labelMedium,
            color = ShieldGreen,
        )
        Spacer(Modifier.height(8.dp))
        Text(text = title, style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(4.dp))
        Text(text = subtitle, style = MaterialTheme.typography.bodyMedium, color = ShieldMuted)
    }
}

@Composable
fun SectionTitle(title: String, modifier: Modifier = Modifier) {
    Text(
        text = title,
        modifier = modifier.padding(bottom = 12.dp),
        style = MaterialTheme.typography.titleMedium,
    )
}

@Composable
fun SecurityCheckCard(check: SecurityCheck) {
    val (icon, tint, label) = when (check.passed) {
        true -> Triple(Icons.Filled.CheckCircle, ShieldGreen, "Passed")
        false -> Triple(Icons.Filled.Warning, ShieldWarning, "Needs attention")
        null -> Triple(Icons.Filled.HelpOutline, ShieldMuted, "Not verified")
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = tint, modifier = Modifier.size(24.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = check.title, style = MaterialTheme.typography.titleSmall)
                Spacer(Modifier.height(3.dp))
                Text(text = check.detail, style = MaterialTheme.typography.bodySmall, color = ShieldMuted)
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = tint,
            )
        }
    }
}

@Composable
fun InfoCard(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = label, style = MaterialTheme.typography.labelMedium, color = ShieldMuted)
            Spacer(Modifier.height(7.dp))
            Text(text = value, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface)
        }
    }
}

@Composable
fun StatusPill(text: String, active: Boolean) {
    val tint = if (active) ShieldGreen else ShieldMuted
    Text(
        text = text,
        modifier = Modifier
            .background(
                color = if (active) ShieldGreen.copy(alpha = 0.12f) else Color.White.copy(alpha = 0.07f),
                shape = RoundedCornerShape(50),
            )
            .padding(horizontal = 10.dp, vertical = 6.dp),
        color = tint,
        style = MaterialTheme.typography.labelMedium,
    )
}

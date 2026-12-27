package com.ebsecurity.shield.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ebsecurity.shield.security.OfflineUrlChecker
import com.ebsecurity.shield.security.UrlCheckResult
import com.ebsecurity.shield.ui.components.ScreenHeader
import com.ebsecurity.shield.ui.theme.ShieldMuted

@Composable
fun SafeUrlScreen() {
    var url by remember { mutableStateOf("") }
    var result by remember { mutableStateOf<UrlCheckResult?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        ScreenHeader(
            eyebrow = "Offline check",
            title = "Safe URL checker",
            subtitle = "Paste a link to check for common visible warning signs. No network request is made.",
        )
        OutlinedTextField(
            value = url,
            onValueChange = {
                url = it
                result = null
            },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("URL") },
            placeholder = { Text("https://example.com") },
            singleLine = true,
        )
        Button(
            onClick = { result = OfflineUrlChecker.check(url) },
            enabled = url.isNotBlank(),
        ) {
            Text("Check URL")
        }
        result?.let { check ->
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.surface,
                shape = MaterialTheme.shapes.medium,
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(
                        if (check.warningSignsFound) "Warning signs found" else "No warning signs found",
                        style = MaterialTheme.typography.titleMedium,
                    )
                    check.warningSigns.forEach { warning ->
                        Text("• $warning", style = MaterialTheme.typography.bodyMedium)
                    }
                    Text(
                        "This offline check is not a guarantee that a link is safe or unsafe.",
                        style = MaterialTheme.typography.bodySmall,
                        color = ShieldMuted,
                    )
                }
            }
        }
    }
}

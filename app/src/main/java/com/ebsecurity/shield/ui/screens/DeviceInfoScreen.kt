package com.ebsecurity.shield.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ebsecurity.shield.device.DeviceInfo
import com.ebsecurity.shield.ui.components.InfoCard
import com.ebsecurity.shield.ui.components.ScreenHeader
import com.ebsecurity.shield.ui.theme.ShieldMuted
import java.util.Locale

@Composable
fun DeviceInfoScreen(deviceInfo: DeviceInfo) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        ScreenHeader(
            eyebrow = "On this device",
            title = "Device information",
            subtitle = "Read-only details provided by Android.",
        )
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surface,
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "${deviceInfo.manufacturer} ${deviceInfo.model}",
                    style = MaterialTheme.typography.titleLarge,
                )
                Text(
                    text = "Android ${deviceInfo.androidVersion}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = ShieldMuted,
                )
            }
        }
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            InfoCard("Manufacturer", deviceInfo.manufacturer)
            InfoCard("Model", deviceInfo.model)
            InfoCard("Android version", deviceInfo.androidVersion)
            InfoCard("Security patch", deviceInfo.securityPatch)
            InfoCard("CPU ABI", deviceInfo.cpuAbi)
            InfoCard("Total RAM", deviceInfo.totalRamBytes?.let(::formatBytes) ?: "Unavailable")
            InfoCard("Internal storage · total", formatBytes(deviceInfo.totalStorageBytes))
            InfoCard("Internal storage · free", formatBytes(deviceInfo.freeStorageBytes))
        }
    }
}

private fun formatBytes(bytes: Long): String {
    if (bytes < 0) return "Unavailable"
    val gibibytes = bytes / (1024.0 * 1024.0 * 1024.0)
    return String.format(Locale.getDefault(), "%.1f GB", gibibytes)
}

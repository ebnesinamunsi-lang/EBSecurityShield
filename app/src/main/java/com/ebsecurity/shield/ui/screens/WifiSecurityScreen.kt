package com.ebsecurity.shield.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.ebsecurity.shield.device.WifiSecurityInfo
import com.ebsecurity.shield.device.WifiSecurityInfoProvider
import com.ebsecurity.shield.ui.components.InfoCard
import com.ebsecurity.shield.ui.components.ScreenHeader

private const val FINE_LOCATION_PERMISSION = Manifest.permission.ACCESS_FINE_LOCATION

@Composable
fun WifiSecurityScreen() {
    val context = LocalContext.current
    var permissionGranted by remember {
        mutableStateOf(context.checkSelfPermission(FINE_LOCATION_PERMISSION) == PackageManager.PERMISSION_GRANTED)
    }
    var showExplanation by remember { mutableStateOf(false) }
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { granted ->
        permissionGranted = granted
    }
    val info = remember(permissionGranted) {
        if (permissionGranted) WifiSecurityInfoProvider(context).getInfo() else WifiSecurityInfo(null, null)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        ScreenHeader(
            eyebrow = "Current connection",
            title = "Wi-Fi security",
            subtitle = "Android may hide these details depending on device settings.",
        )
        InfoCard("Wi-Fi name", info.name ?: "Information not available")
        InfoCard("Security type", info.securityType ?: "Information not available")
        if (!permissionGranted) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.surface,
                shape = MaterialTheme.shapes.medium,
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Text(
                        "Location permission is used only to ask Android for the current Wi-Fi name. This app does not collect or transmit location.",
                        style = MaterialTheme.typography.bodyMedium,
                    )
                    Button(onClick = { showExplanation = true }) {
                        Text("Explain and request permission")
                    }
                }
            }
        }
    }

    if (showExplanation) {
        AlertDialog(
            onDismissRequest = { showExplanation = false },
            title = { Text("Why location permission?") },
            text = {
                Text("Android requires location permission to reveal the connected Wi-Fi name. Permission is used only on this Wi-Fi screen. If you decline, Wi-Fi details remain unavailable.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showExplanation = false
                        permissionLauncher.launch(FINE_LOCATION_PERMISSION)
                    },
                ) {
                    Text("Continue")
                }
            },
            dismissButton = {
                TextButton(onClick = { showExplanation = false }) { Text("Not now") }
            },
        )
    }
}

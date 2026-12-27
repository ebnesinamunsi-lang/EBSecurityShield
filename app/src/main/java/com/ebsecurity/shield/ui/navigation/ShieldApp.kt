package com.ebsecurity.shield.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import com.ebsecurity.shield.device.DeviceInfoProvider
import com.ebsecurity.shield.device.AppPermissionScanner
import com.ebsecurity.shield.device.WifiSecurityInfoProvider
import com.ebsecurity.shield.security.SecurityChecker
import com.ebsecurity.shield.ui.screens.DashboardScreen
import com.ebsecurity.shield.ui.screens.DeviceInfoScreen
import com.ebsecurity.shield.ui.screens.FeaturesScreen
import com.ebsecurity.shield.ui.screens.InstalledAppPermissionScreen
import com.ebsecurity.shield.ui.screens.PermissionRiskScreen
import com.ebsecurity.shield.ui.screens.WifiSecurityScreen
import com.ebsecurity.shield.ui.screens.SafeUrlScreen
import com.ebsecurity.shield.ui.screens.PrivacyProtectionGuideScreen
import com.ebsecurity.shield.ui.screens.SecurityAlertsScreen
import com.ebsecurity.shield.ui.screens.SecurityScanReportScreen
import com.ebsecurity.shield.ui.screens.SecurityTipsScreen

private data class TabItem(val label: String, val icon: ImageVector)

private val tabs = listOf(
    TabItem("Dashboard", Icons.Filled.Dashboard),
    TabItem("Device info", Icons.Filled.PhoneAndroid),
    TabItem("Features", Icons.Filled.Apps),
)

@Composable
fun ShieldApp() {
    val context = LocalContext.current
    val assessment = remember(context) { SecurityChecker(context).assess() }
    val deviceInfo = remember(context) { DeviceInfoProvider(context).getDeviceInfo() }
    val installedApps = remember(context) { AppPermissionScanner(context).scan() }
    var selectedTab by remember { mutableIntStateOf(0) }
    var selectedFeature by remember { androidx.compose.runtime.mutableStateOf<String?>(null) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                tabs.forEachIndexed { index, tab ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = {
                            selectedTab = index
                            selectedFeature = null
                        },
                        icon = { Icon(tab.icon, contentDescription = tab.label) },
                        label = { Text(tab.label) },
                    )
                }
            }
        },
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (selectedTab) {
                0 -> DashboardScreen(assessment = assessment)
                1 -> DeviceInfoScreen(deviceInfo = deviceInfo)
                else -> if (selectedFeature == "Installed App Permission Checker") {
                    InstalledAppPermissionScreen(installedApps)
                } else if (selectedFeature == "Suspicious App Risk Indicator") {
                    PermissionRiskScreen(installedApps)
                } else if (selectedFeature == "Wi-Fi Security Information") {
                    WifiSecurityScreen()
                } else if (selectedFeature == "Safe URL Checker") {
                    SafeUrlScreen()
                } else if (selectedFeature == "Privacy Protection Guide") {
                    PrivacyProtectionGuideScreen()
                } else if (selectedFeature == "Security Alerts") {
                    SecurityAlertsScreen()
                } else if (selectedFeature == "Security Scan Report") {
                    SecurityScanReportScreen()
                } else if (selectedFeature == "Security Tips") {
                    SecurityTipsScreen()
                } else {
                    FeaturesScreen(onFeatureClick = { selectedFeature = it })
                }
            }
        }
    }
}

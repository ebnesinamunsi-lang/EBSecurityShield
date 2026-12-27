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
import com.ebsecurity.shield.security.SecurityChecker
import com.ebsecurity.shield.ui.screens.DashboardScreen
import com.ebsecurity.shield.ui.screens.DeviceInfoScreen
import com.ebsecurity.shield.ui.screens.FeaturesScreen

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
    var selectedTab by remember { mutableIntStateOf(0) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                tabs.forEachIndexed { index, tab ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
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
                else -> FeaturesScreen()
            }
        }
    }
}

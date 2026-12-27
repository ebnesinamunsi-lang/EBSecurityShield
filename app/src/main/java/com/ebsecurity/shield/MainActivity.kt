package com.ebsecurity.shield

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.ebsecurity.shield.security.SecurityAlertMonitor
import com.ebsecurity.shield.security.SecurityChecker
import com.ebsecurity.shield.ui.navigation.ShieldApp
import com.ebsecurity.shield.ui.theme.ShieldTheme

class MainActivity : ComponentActivity() {
    private val alertMonitor by lazy { SecurityAlertMonitor(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ShieldTheme {
                ShieldApp()
            }
        }

        override fun onResume() {
            super.onResume()
            alertMonitor.observeScore(SecurityChecker(this).assess().score)
        }
    }
}

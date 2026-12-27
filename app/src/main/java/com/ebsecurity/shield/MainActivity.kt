package com.ebsecurity.shield

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.ebsecurity.shield.ui.navigation.ShieldApp
import com.ebsecurity.shield.ui.theme.ShieldTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ShieldTheme {
                ShieldApp()
            }
        }
    }
}

package com.ebsecurity.shield.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val ShieldColorScheme = darkColorScheme(
    primary = ShieldGreen,
    onPrimary = ShieldBackground,
    secondary = ShieldGreen,
    background = ShieldBackground,
    onBackground = ShieldText,
    surface = ShieldSurface,
    onSurface = ShieldText,
    surfaceVariant = ShieldSurfaceVariant,
    onSurfaceVariant = ShieldMuted,
    error = ShieldRed,
)

@Composable
fun ShieldTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ShieldColorScheme,
        content = content,
    )
}

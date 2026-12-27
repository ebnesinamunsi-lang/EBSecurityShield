package com.ebsecurity.shield.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ebsecurity.shield.ui.components.ScreenHeader
import com.ebsecurity.shield.ui.theme.ShieldMuted

private data class GuideEntry(val englishTitle: String, val englishText: String, val bengaliTitle: String, val bengaliText: String)

private val guideEntries = listOf(
    GuideEntry(
        "Review app permissions",
        "Allow only the permissions an app needs. Revoke access that is no longer necessary.",
        "অ্যাপের অনুমতি যাচাই করুন",
        "অ্যাপের কাজের জন্য যতটুকু অনুমতি দরকার, ততটুকুই দিন। অপ্রয়োজনীয় অনুমতি বন্ধ করুন।",
    ),
    GuideEntry(
        "Keep your device updated",
        "Install Android security updates and app updates from trusted sources.",
        "ডিভাইস আপডেট রাখুন",
        "বিশ্বস্ত উৎস থেকে Android-এর নিরাপত্তা আপডেট ও অ্যাপ আপডেট ইনস্টল করুন।",
    ),
    GuideEntry(
        "Use a secure screen lock",
        "Set a strong PIN, password, or pattern and enable automatic locking.",
        "নিরাপদ স্ক্রিন লক ব্যবহার করুন",
        "শক্তিশালী PIN, পাসওয়ার্ড বা প্যাটার্ন সেট করুন এবং স্বয়ংক্রিয় লক চালু রাখুন।",
    ),
    GuideEntry(
        "Be careful with links",
        "Check the sender and the full web address. Do not enter credentials on unexpected pages.",
        "লিংক খোলার আগে যাচাই করুন",
        "প্রেরক ও সম্পূর্ণ ওয়েব ঠিকানা যাচাই করুন। অপ্রত্যাশিত পাতায় লগইন তথ্য দেবেন না।",
    ),
    GuideEntry(
        "Install apps from trusted sources",
        "Check the publisher and app details before installing. Remove apps you do not use.",
        "বিশ্বস্ত উৎস থেকে অ্যাপ ইনস্টল করুন",
        "ইনস্টলের আগে প্রকাশক ও অ্যাপের তথ্য দেখুন। ব্যবহার করেন না এমন অ্যাপ সরিয়ে দিন।",
    ),
)

@Composable
fun PrivacyProtectionGuideScreen() {
    var bengali by remember { mutableStateOf(true) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        ScreenHeader(
            eyebrow = if (bengali) "গোপনীয়তা" else "Privacy",
            title = if (bengali) "গোপনীয়তা সুরক্ষা নির্দেশিকা" else "Privacy protection guide",
            subtitle = if (bengali) "সহজ কিছু ব্যবহারিক পরামর্শ।" else "A few practical steps to protect your privacy.",
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(selected = bengali, onClick = { bengali = true }, label = { Text("বাংলা") })
            FilterChip(selected = !bengali, onClick = { bengali = false }, label = { Text("English") })
        }
        guideEntries.forEach { entry ->
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Text(
                        if (bengali) entry.bengaliTitle else entry.englishTitle,
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Text(
                        if (bengali) entry.bengaliText else entry.englishText,
                        style = MaterialTheme.typography.bodyMedium,
                        color = ShieldMuted,
                    )
                }
            }
        }
    }
}

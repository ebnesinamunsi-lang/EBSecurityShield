package com.ebsecurity.shield.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ebsecurity.shield.ui.components.ScreenHeader
import com.ebsecurity.shield.ui.theme.ShieldMuted

private val securityTips = listOf(
    "ফোনে শক্তিশালী PIN বা পাসওয়ার্ড ব্যবহার করুন এবং স্ক্রিন লক চালু রাখুন।",
    "Android ও অ্যাপের আপডেট বিশ্বস্ত উৎস থেকে ইনস্টল করুন।",
    "অ্যাপ ইনস্টলের আগে প্রকাশক, রিভিউ এবং চাওয়া অনুমতিগুলো যাচাই করুন।",
    "অপ্রত্যাশিত বার্তা বা ইমেইলের লিংক খোলার আগে প্রেরক ও ঠিকানা যাচাই করুন।",
    "পাবলিক Wi-Fi-তে সংবেদনশীল কাজ এড়িয়ে চলুন; অপরিচিত নেটওয়ার্কে স্বয়ংক্রিয়ভাবে যুক্ত হবেন না।",
    "ফোন হারালে খুঁজে পাওয়া ও দূর থেকে লক করার সুবিধা আগে থেকেই সেট করুন।",
    "গুরুত্বপূর্ণ ফাইলের ব্যাকআপ রাখুন এবং ব্যাকআপে প্রবেশাধিকার সুরক্ষিত করুন।",
    "ব্যবহার করেন না এমন অ্যাপ সরিয়ে দিন এবং অপ্রয়োজনীয় অনুমতি বাতিল করুন।",
    "কাউকে OTP, PIN বা পাসওয়ার্ড দেবেন না; বৈধ সহায়তাকর্মীরাও এগুলো চাইবেন না।",
    "অচেনা USB ডিভাইস বা পাবলিক চার্জিং পোর্ট ব্যবহারে সতর্ক থাকুন।",
)

@Composable
fun SecurityTipsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        ScreenHeader(
            eyebrow = "দৈনন্দিন নিরাপত্তা",
            title = "নিরাপত্তা টিপস",
            subtitle = "সহজ অভ্যাসে আপনার ডিভাইসকে আরও সুরক্ষিত রাখুন।",
        )
        securityTips.forEachIndexed { index, tip ->
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Text("টিপ ${index + 1}", style = MaterialTheme.typography.labelMedium, color = ShieldMuted)
                    Text(tip, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}

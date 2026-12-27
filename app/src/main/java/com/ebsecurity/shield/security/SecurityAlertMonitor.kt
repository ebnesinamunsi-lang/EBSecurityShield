package com.ebsecurity.shield.security

import android.Manifest
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build

class SecurityAlertMonitor(context: Context) {
    private val appContext = context.applicationContext
    private val preferences = appContext.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE)

    fun observeScore(score: Int) {
        val previousScore = preferences.takeIf { it.contains(LAST_SCORE_KEY) }
            ?.getInt(LAST_SCORE_KEY, score)
        if (previousScore != null && score < previousScore && canPostNotifications()) {
            postScoreDropNotification(score)
        }
        preferences.edit().putInt(LAST_SCORE_KEY, score).apply()
    }

    private fun canPostNotifications(): Boolean {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            appContext.checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) !=
            PackageManager.PERMISSION_GRANTED
        ) {
            return false
        }
        val manager = appContext.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager
        return manager?.areNotificationsEnabled() == true
    }

    private fun postScoreDropNotification(score: Int) {
        val manager = appContext.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager
            ?: return
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            manager.createNotificationChannel(
                NotificationChannel(
                    CHANNEL_ID,
                    "Security alerts",
                    NotificationManager.IMPORTANCE_DEFAULT,
                ),
            )
        }
        val notification = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            Notification.Builder(appContext, CHANNEL_ID)
        } else {
            @Suppress("DEPRECATION")
            Notification.Builder(appContext)
        }
            .setSmallIcon(android.R.drawable.ic_dialog_alert)
            .setContentTitle("Security score decreased")
            .setContentText("Your verified device security score is now $score.")
            .setAutoCancel(true)
            .build()
        manager.notify(NOTIFICATION_ID, notification)
    }

    private companion object {
        const val PREFERENCES_NAME = "security_alert_state"
        const val LAST_SCORE_KEY = "last_security_score"
        const val CHANNEL_ID = "security_score_alerts"
        const val NOTIFICATION_ID = 1001
    }
}

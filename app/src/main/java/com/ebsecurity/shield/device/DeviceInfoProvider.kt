package com.ebsecurity.shield.device

import android.app.ActivityManager
import android.content.Context
import android.os.Build
import android.os.Environment
import android.os.StatFs

data class DeviceInfo(
    val manufacturer: String,
    val model: String,
    val androidVersion: String,
    val securityPatch: String,
    val cpuAbi: String,
    val totalRamBytes: Long?,
    val totalStorageBytes: Long,
    val freeStorageBytes: Long,
)

class DeviceInfoProvider(private val context: Context) {
    fun getDeviceInfo(): DeviceInfo {
        val memoryInfo = ActivityManager.MemoryInfo()
        val activityManager = context.getSystemService(Context.ACTIVITY_SERVICE) as? ActivityManager
        activityManager?.getMemoryInfo(memoryInfo)

        val storage = StatFs(Environment.getDataDirectory().path)

        return DeviceInfo(
            manufacturer = Build.MANUFACTURER.orEmpty().ifBlank { "Unknown" },
            model = Build.MODEL.orEmpty().ifBlank { "Unknown" },
            androidVersion = Build.VERSION.RELEASE.orEmpty().ifBlank { "Unknown" },
            securityPatch = Build.VERSION.SECURITY_PATCH.orEmpty().ifBlank { "Unknown" },
            cpuAbi = Build.SUPPORTED_ABIS.firstOrNull().orEmpty().ifBlank { "Unknown" },
            totalRamBytes = if (activityManager != null) memoryInfo.totalMem else null,
            totalStorageBytes = storage.totalBytes,
            freeStorageBytes = storage.availableBytes,
        )
    }
}

package com.ebsecurity.shield.device

import android.content.Context
import android.content.pm.PackageInfo
import android.content.pm.PackageManager
import android.os.Build

data class InstalledAppPermissions(
    val name: String,
    val packageName: String,
    val permissions: List<String>,
)

class AppPermissionScanner(context: Context) {
    private val packageManager = context.packageManager

    fun scan(): List<InstalledAppPermissions> {
        val packages = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            packageManager.getInstalledPackages(
                PackageManager.PackageInfoFlags.of(PackageManager.GET_PERMISSIONS.toLong()),
            )
        } else {
            @Suppress("DEPRECATION")
            packageManager.getInstalledPackages(PackageManager.GET_PERMISSIONS)
        }

        return packages
            .asSequence()
            .filterNot { packageInfo ->
                packageInfo.applicationInfo?.flags
                    ?.and(android.content.pm.ApplicationInfo.FLAG_SYSTEM) != 0
            }
            .map { packageInfo ->
                InstalledAppPermissions(
                    name = packageInfo.applicationInfo?.let(packageManager::getApplicationLabel)
                        ?.toString()
                        .orEmpty()
                        .ifBlank { packageInfo.packageName },
                    packageName = packageInfo.packageName,
                    permissions = packageInfo.requestedPermissions
                        ?.distinct()
                        ?.sorted()
                        .orEmpty(),
                )
            }
            .sortedBy { it.name.lowercase() }
            .toList()
    }
}

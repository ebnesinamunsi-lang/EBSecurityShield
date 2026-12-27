package com.ebsecurity.shield.device

import android.content.Context
import android.net.wifi.WifiInfo
import android.net.wifi.WifiManager
import android.os.Build

data class WifiSecurityInfo(
    val name: String?,
    val securityType: String?,
)

class WifiSecurityInfoProvider(context: Context) {
    private val appContext = context.applicationContext

    @Suppress("DEPRECATION")
    fun getInfo(): WifiSecurityInfo {
        val wifiInfo = try {
            val manager = appContext.getSystemService(Context.WIFI_SERVICE) as? WifiManager
            manager?.connectionInfo
        } catch (_: SecurityException) {
            null
        }

        val ssid = wifiInfo?.ssid
            ?.takeUnless { it.isBlank() || it.equals(WifiInfo.UNKNOWN_SSID, ignoreCase = true) }
            ?.removeSurrounding("\"")

        val securityType = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && wifiInfo != null) {
            securityTypeLabel(wifiInfo.currentSecurityType)
        } else {
            null
        }
        return WifiSecurityInfo(ssid, securityType)
    }

    private fun securityTypeLabel(type: Int): String? = when (type) {
        WifiInfo.SECURITY_TYPE_OPEN -> "Open"
        WifiInfo.SECURITY_TYPE_WEP -> "WEP"
        WifiInfo.SECURITY_TYPE_PSK -> "WPA/WPA2 Personal"
        WifiInfo.SECURITY_TYPE_EAP -> "WPA/WPA2 Enterprise"
        WifiInfo.SECURITY_TYPE_SAE -> "WPA3 Personal"
        WifiInfo.SECURITY_TYPE_EAP_WPA3_ENTERPRISE_192_BIT -> "WPA3 Enterprise 192-bit"
        WifiInfo.SECURITY_TYPE_OWE -> "Enhanced Open"
        WifiInfo.SECURITY_TYPE_WAPI_PSK -> "WAPI Personal"
        WifiInfo.SECURITY_TYPE_WAPI_CERT -> "WAPI Certificate"
        else -> null
    }
}

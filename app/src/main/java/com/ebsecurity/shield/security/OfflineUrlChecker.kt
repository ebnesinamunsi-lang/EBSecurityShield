package com.ebsecurity.shield.security

import java.net.URI
import java.net.URISyntaxException
import java.util.Locale

data class UrlCheckResult(
    val warningSignsFound: Boolean,
    val warningSigns: List<String>,
)

object OfflineUrlChecker {
    private val knownShorteners = setOf(
        "bit.ly", "t.co", "tinyurl.com", "goo.gl", "ow.ly", "is.gd",
        "buff.ly", "cutt.ly", "shorturl.at", "tiny.cc",
    )

    fun check(input: String): UrlCheckResult {
        val url = input.trim()
        val warnings = linkedSetOf<String>()
        if (url.isEmpty()) {
            return UrlCheckResult(warningSignsFound = false, warningSigns = emptyList())
        }
        if (url.any { it.isISOControl() } || '\\' in url || url.any { it.code > 127 }) {
            warnings += "Unusual or non-ASCII characters"
        }

        val uri = try {
            URI(url)
        } catch (_: URISyntaxException) {
            null
        }
        if (uri == null) {
            warnings += "URL could not be parsed"
            return UrlCheckResult(true, warnings.toList())
        }

        val scheme = uri.scheme?.lowercase(Locale.ROOT)
        if (scheme == "http") warnings += "Uses unencrypted HTTP"
        if (scheme != "http" && scheme != "https") warnings += "Not a standard HTTP or HTTPS link"
        if (uri.rawUserInfo != null || '@' in uri.rawAuthority.orEmpty()) {
            warnings += "Contains user information in the URL authority"
        }

        val host = uri.host?.lowercase(Locale.ROOT)
        if (host.isNullOrBlank()) {
            warnings += "Host name is missing or unusual"
        } else {
            if (isIpAddress(host)) warnings += "Uses an IP address instead of a domain name"
            if (host in knownShorteners) warnings += "Uses a known URL shortener"
            if (host.split('.').size > 5) warnings += "Contains many subdomains"
            if ("xn--" in host) warnings += "Contains an internationalized/punycode domain"
        }

        return UrlCheckResult(
            warningSignsFound = warnings.isNotEmpty(),
            warningSigns = warnings.toList(),
        )
    }

    private fun isIpAddress(host: String): Boolean {
        val ipv4 = host.split('.')
        if (ipv4.size == 4 && ipv4.all { part ->
                part.isNotEmpty() && part.all(Char::isDigit) &&
                    part.toIntOrNull()?.let { it in 0..255 } == true
            }
        ) return true
        return ':' in host && host.all { it.isDigit() || it in "abcdefABCDEF:." }
    }
}

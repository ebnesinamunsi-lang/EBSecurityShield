package com.ebsecurity.shield.ui.screens

import android.content.ClipData
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.ebsecurity.shield.device.AppPermissionScanner
import com.ebsecurity.shield.security.SecurityChecker
import com.ebsecurity.shield.security.SecurityReportGenerator
import com.ebsecurity.shield.ui.components.ScreenHeader
import java.io.IOException

@Composable
fun SecurityScanReportScreen() {
    val context = LocalContext.current
    var statusMessage by remember { mutableStateOf<String?>(null) }
    val saveReport = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("text/plain"),
    ) { uri: Uri? ->
        if (uri != null) {
            try {
                val assessment = SecurityChecker(context).assess()
                val apps = AppPermissionScanner(context).scan()
                val report = SecurityReportGenerator.generate(assessment, apps)
                context.contentResolver.openOutputStream(uri)?.use { stream ->
                    stream.write(report.toByteArray(Charsets.UTF_8))
                } ?: throw IOException("Could not open the selected document")
                statusMessage = "Report saved. Opening share options."
                shareReport(context, uri)
            } catch (error: IOException) {
                statusMessage = "Could not save the report: ${error.localizedMessage ?: "storage error"}"
            } catch (error: SecurityException) {
                statusMessage = "Could not access the selected document: ${error.localizedMessage ?: "access denied"}"
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        ScreenHeader(
            eyebrow = "Export",
            title = "Security scan report",
            subtitle = "Save a fresh dashboard result and aggregate app-permission summary as a text file.",
        )
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.surface,
            shape = MaterialTheme.shapes.medium,
        ) {
            Text(
                "The report contains security check results and aggregate permission counts. It does not include app package names or personal data.",
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.bodyMedium,
            )
        }
        Button(onClick = { saveReport.launch("EB-Security-Shield-Report.txt") }) {
            Text("Save and share report")
        }
        statusMessage?.let { Text(it, style = MaterialTheme.typography.bodyMedium) }
    }
}

private fun shareReport(context: android.content.Context, uri: Uri) {
    val shareIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_STREAM, uri)
        clipData = ClipData.newRawUri("Security scan report", uri)
        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    }
    context.startActivity(Intent.createChooser(shareIntent, "Share security report"))
}

package com.srombot.app

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.webkit.JavascriptInterface
import org.json.JSONArray
import org.json.JSONObject

class AndroidBridge(private val context: Context) {

    @JavascriptInterface
    fun getInstalledAppsJson(): String {
        val pm = context.packageManager
        val intent = Intent(Intent.ACTION_MAIN, null).apply {
            addCategory(Intent.CATEGORY_LAUNCHER)
        }

        val activities = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            pm.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(0L))
        } else {
            @Suppress("DEPRECATION")
            pm.queryIntentActivities(intent, 0)
        }

        val prioritized = mutableListOf<JSONObject>()
        val others = mutableListOf<JSONObject>()
        val seen = HashSet<String>()

        for (info in activities) {
            val pkg = info.activityInfo?.packageName ?: continue
            if (pkg == context.packageName || !seen.add(pkg)) continue

            val label = info.loadLabel(pm)?.toString()?.takeIf { it.isNotBlank() } ?: pkg
            val item = JSONObject().apply {
                put("name", label)
                put("packageName", pkg)
            }

            if (pkg.contains("sro", ignoreCase = true) || label.contains("silkroad", ignoreCase = true)) {
                prioritized.add(item)
            } else {
                others.add(item)
            }
        }

        others.sortBy { it.optString("name").lowercase() }
        val result = JSONArray()
        prioritized.forEach { result.put(it) }
        others.forEach { result.put(it) }
        return result.toString()
    }

    @JavascriptInterface
    fun launchGame(packageName: String?): Boolean {
        if (packageName.isNullOrBlank()) return false
        return try {
            val launchIntent = context.packageManager.getLaunchIntentForPackage(packageName.trim())
                ?: return false
            launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(launchIntent)
            true
        } catch (_: Exception) {
            false
        }
    }
}

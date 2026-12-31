package vn.tieudoan371.monitor

import android.app.AppOpsManager
import android.app.usage.UsageStatsManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Process
import org.json.JSONArray
import org.json.JSONObject

object UsageStatsHelper {
    fun hasUsagePermission(context: Context): Boolean {
        val appOps = context.getSystemService(Context.APP_OPS_SERVICE) as AppOpsManager
        val mode = appOps.unsafeCheckOpNoThrow(
            AppOpsManager.OPSTR_GET_USAGE_STATS,
            Process.myUid(),
            context.packageName
        )
        return mode == AppOpsManager.MODE_ALLOWED
    }

    fun queryStatsJson(context: Context, hours: Int = 24): String {
        val usm = context.getSystemService(Context.USAGE_STATS_SERVICE) as UsageStatsManager
        val end = System.currentTimeMillis()
        val start = end - hours * 3600_000L
        val stats = usm.queryUsageStats(UsageStatsManager.INTERVAL_DAILY, start, end) ?: emptyList()

        val merged = linkedMapOf<String, Long>()
        for (s in stats) {
            if (s.totalTimeInForeground <= 0L) continue
            merged[s.packageName] = (merged[s.packageName] ?: 0L) + s.totalTimeInForeground
        }

        val pm = context.packageManager
        val arr = JSONArray()
        for ((pkg, ms) in merged.entries.sortedByDescending { it.value }.take(50)) {
            val appName = try {
                val info = pm.getApplicationInfo(pkg, 0)
                pm.getApplicationLabel(info).toString()
            } catch (_: PackageManager.NameNotFoundException) {
                pkg
            }
            arr.put(JSONObject().apply {
                put("packageName", pkg)
                put("appName", appName)
                put("totalTimeMs", ms)
            })
        }
        return arr.toString()
    }
}
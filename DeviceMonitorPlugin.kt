package vn.tieudoan371.monitor

import android.content.Intent
import android.provider.Settings
import com.getcapacitor.JSArray
import com.getcapacitor.JSObject
import com.getcapacitor.Plugin
import com.getcapacitor.PluginCall
import com.getcapacitor.PluginMethod
import com.getcapacitor.annotation.CapacitorPlugin

@CapacitorPlugin(name = "DeviceMonitor")
class DeviceMonitorPlugin : Plugin() {

    @PluginMethod
    fun hasUsagePermission(call: PluginCall) {
        val granted = UsageStatsHelper.hasUsagePermission(context)
        call.resolve(JSObject().put("granted", granted))
    }

    @PluginMethod
    fun openUsageSettings(call: PluginCall) {
        val intent = Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
        call.resolve()
    }

    @PluginMethod
    fun getUsageStats(call: PluginCall) {
        val hours = call.getInt("hours", 24) ?: 24
        val rawJson = UsageStatsHelper.queryStatsJson(context, hours)
        val arr = JSArray(rawJson)
        call.resolve(JSObject().put("items", arr))
    }

    @PluginMethod
    fun showLockScreen(call: PluginCall) {
        val intent = Intent(context, LockActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
            putExtra("deviceId", call.getString("deviceId") ?: "")
            putExtra("message", call.getString("message") ?: "Hết thời gian sử dụng")
        }
        context.startActivity(intent)
        call.resolve()
    }
}
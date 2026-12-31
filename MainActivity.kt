package vn.tieudoan371.monitor

import android.os.Bundle
import com.getcapacitor.BridgeActivity

class MainActivity : BridgeActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        registerPlugin(DeviceMonitorPlugin::class.java)
        super.onCreate(savedInstanceState)
    }
}
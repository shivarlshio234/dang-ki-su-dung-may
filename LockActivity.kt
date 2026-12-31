package vn.tieudoan371.monitor

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class LockActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val devId = intent.getStringExtra("deviceId") ?: ""
        val msg = intent.getStringExtra("message") ?: "Máy đã khóa"

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 96, 48, 48)
        }
        layout.addView(TextView(this).apply {
            text = "MÁY ĐÃ KHÓA ($devId)\n$msg"
            textSize = 20f
        })
        layout.addView(Button(this).apply {
            text = "Quay lại ứng dụng để xác thực Admin"
            setOnClickListener { finish() }
        })
        setContentView(layout)
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        // Chặn nút Back khi đang ở màn hình khóa
    }
}
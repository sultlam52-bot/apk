package com.fixture.collector

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val tv = TextView(this).apply {
            text = "System Helper\n\nالحالة: جاهز"
            textSize = 18f
            setPadding(48, 96, 48, 48)
        }
        setContentView(tv)

        PermissionHelper.setup(this) {
            CollectorService.start(this)
        }
    }
}
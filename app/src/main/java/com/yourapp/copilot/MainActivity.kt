package com.yourapp.copilot

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.yourapp.copilot.service.DriveForegroundService

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tv = TextView(this).apply {
            text = "Copilot v1.0 — Local storage & drive service ready."
            textSize = 18f
            setPadding(48, 96, 48, 48)
        }
        setContentView(tv)

        val serviceIntent = Intent(this, DriveForegroundService::class.java)
        ContextCompat.startForegroundService(this, serviceIntent)
    }
}

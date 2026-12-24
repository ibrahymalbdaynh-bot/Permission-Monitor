package com.example.permissionmonitor

import android.app.Activity
import android.os.Bundle
import android.content.pm.PackageManager
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(30, 40, 30, 30)

        val title = TextView(this)
        title.text = "Permission Monitor"
        title.textSize = 25f
        layout.addView(title)

        val button = Button(this)
        button.text = "فحص التطبيقات"
        layout.addView(button)

        val result = TextView(this)
        result.textSize = 16f
        layout.addView(result)

        button.setOnClickListener {
            @Suppress("DEPRECATION")
            val apps = packageManager.getInstalledPackages(
                PackageManager.GET_PERMISSIONS
            )

            result.text = "عدد التطبيقات: ${apps.size}"
        }

        setContentView(layout)
    }
}

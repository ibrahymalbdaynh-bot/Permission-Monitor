package com.example.permissionmonitor

import android.app.Activity
import android.os.Bundle
import android.content.pm.PackageManager
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

         فال. layout = التخطيط الخطي (هذا..) 
 layout.orientation = خطي. عمودي. 
   layout.setPadding (باللغة الإنجليزية) .   30, 40, 30, 30)

         فال. title = نظرة نصية (هذا..) 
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
  layout.setPadding (باللغة الإنجليزية) .  

    


package com.alemu.phonesync

import android.Manifest
import android.app.Activity
import android.os.Bundle
import android.content.pm.PackageManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.view.Gravity
import android.graphics.Color

class MainActivity : Activity() {

    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 30, 30, 30)
        }

        val title = TextView(this).apply {
            text = "PhoneSync"
            textSize = 30f
            setTextColor(Color.BLACK)
        }

        status = TextView(this).apply {
            text = "SMS & Call Sync"
            textSize = 18f
            setPadding(0, 30, 0, 30)
        }

        val permissionButton = Button(this).apply {
            text = "Approve SMS & Call Permissions"
            setOnClickListener {
                requestPermissions(
                    arrayOf(
                        Manifest.permission.READ_SMS,
                        Manifest.permission.READ_CALL_LOG
                    ),
                    100
                )
            }
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(permissionButton)

        setContentView(layout)
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        results: IntArray
    ) {
        super.onRequestPermissionsResult(
            requestCode, permissions, results
        )

        if (requestCode == 100) {
            status.text =
                if (results.size == 2 &&
                    results.all {
                        it == PackageManager.PERMISSION_GRANTED
                    }) {
                    "Permissions approved!"
                } else {
                    "Permissions not fully approved."
                }
        }
    }
}

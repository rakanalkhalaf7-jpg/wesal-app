
package com.wesal.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setBackgroundColor(Color.rgb(245, 249, 246))
            setPadding(32, 32, 32, 32)
        }

        val title = TextView(this).apply {
            text = "وصال"
            textSize = 42f
            setTextColor(Color.rgb(20, 130, 85))
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "قريب منك... حتى بدون إنترنت"
            textSize = 18f
            setTextColor(Color.DKGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 20, 0, 40)
        }

        layout.addView(title)
        layout.addView(subtitle)

        setContentView(layout)
    }
}

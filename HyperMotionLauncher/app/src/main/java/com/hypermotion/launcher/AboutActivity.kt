package com.hypermotion.launcher

import android.app.Activity
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class AboutActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(28, 50, 28, 28)
            background = GradientDrawable(GradientDrawable.Orientation.TL_BR,
                intArrayOf(0xFF18243D.toInt(), 0xFF6478A8.toInt(), 0xFF242D4D.toInt()))
        }
        val name = TextView(this).apply {
            text = "HYPERMOTION"
            textSize = 31f
            letterSpacing = .16f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }
        val version = TextView(this).apply {
            text = "1.0.0-alpha"
            textSize = 23f
            setTextColor(Color.WHITE)
            setPadding(0, 14, 0, 5)
        }
        val tagline = TextView(this).apply {
            text = "Beyond Motion"
            textSize = 15f
            setTextColor(0xFFE3E9FF.toInt())
        }
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 24, 22, 24)
            background = GradientDrawable().apply {
                setColor(0x38FFFFFF)
                cornerRadius = 32f
                setStroke(1, 0x66FFFFFF)
            }
        }
        listOf("Thông tin phiên bản", "Tên ứng dụng     HyperMotion Launcher",
            "Phiên bản              1.0.0-alpha", "Nền tảng                 Android",
            "Thiết kế                  HyperMotion").forEach { line ->
            card.addView(TextView(this).apply {
                text = line
                textSize = 15f
                setTextColor(Color.WHITE)
                setPadding(0, 8, 0, 8)
            })
        }
        root.addView(name)
        root.addView(version)
        root.addView(tagline)
        val spacer = android.view.View(this)
        root.addView(spacer, LinearLayout.LayoutParams(1, 35))
        root.addView(card, LinearLayout.LayoutParams(-1, -2))
        setContentView(root)
    }
}

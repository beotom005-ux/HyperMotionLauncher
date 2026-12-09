package com.hypermotion.launcher

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.widget.*

class SettingsActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 28, 24, 24)
            background = GradientDrawable(GradientDrawable.Orientation.TL_BR,
                intArrayOf(0xFF202844.toInt(), 0xFF626F9E.toInt()))
        }
        val title = TextView(this).apply {
            text = "Cài đặt HyperMotion"
            textSize = 29f
            setTextColor(Color.WHITE)
            setPadding(0, 8, 0, 24)
        }
        root.addView(title)
        val items = listOf(
            "Màn hình chính" to "Bố cục và lưới ứng dụng",
            "Hoạt ảnh" to "Tốc độ và chuyển động",
            "Giao diện" to "Liquid Glass và độ trong suốt",
            "Biểu tượng & Dock" to "Kích thước và kiểu hiển thị",
            "Widget" to "Quản lý widget màn hình chính"
        )
        items.forEach { (name, detail) ->
            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(18, 16, 18, 16)
                background = GradientDrawable().apply {
                    setColor(0x33FFFFFF)
                    cornerRadius = 26f
                    setStroke(1, 0x55FFFFFF)
                }
            }
            val heading = TextView(this).apply { text = name; textSize = 18f; setTextColor(Color.WHITE) }
            val sub = TextView(this).apply { text = detail; textSize = 13f; setTextColor(0xFFDCE2F5.toInt()) }
            card.addView(heading); card.addView(sub)
            val lp = LinearLayout.LayoutParams(-1, -2); lp.bottomMargin = 12
            root.addView(card, lp)
        }
        val about = Button(this).apply {
            text = "Giới thiệu phiên bản"
            setOnClickListener { startActivity(Intent(this@SettingsActivity, AboutActivity::class.java)) }
        }
        root.addView(about)
        setContentView(ScrollView(this).apply { addView(root) })
    }
}

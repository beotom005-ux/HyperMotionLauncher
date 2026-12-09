package com.hypermotion.launcher

import android.appwidget.AppWidgetHost
import android.appwidget.AppWidgetHostView
import android.appwidget.AppWidgetManager
import android.content.Intent
import android.graphics.Color
import android.graphics.RenderEffect
import android.graphics.Shader
import android.graphics.drawable.GradientDrawable
import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.*
import android.content.pm.PackageManager

class MainActivity : android.app.Activity() {
    private val hostId = 2048
    private lateinit var host: AppWidgetHost
    private lateinit var widgetArea: LinearLayout
    private val widgetIds = mutableListOf<Int>()
    private val prefs by lazy { getSharedPreferences("hm_home", MODE_PRIVATE) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        host = AppWidgetHost(this, hostId)
        host.startListening()
        buildHome()
        restoreWidgets()
    }

    private fun buildHome() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 30, 24, 18)
            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(Color.rgb(27, 35, 66), Color.rgb(83, 91, 139), Color.rgb(39, 54, 82))
            )
        }
        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        val brand = TextView(this).apply {
            text = "HyperMotion"
            textSize = 25f
            setTextColor(Color.WHITE)
            setTypeface(null, android.graphics.Typeface.BOLD)
        }
        val settings = Button(this).apply {
            text = "⚙"
            textSize = 19f
            setOnClickListener { startActivity(Intent(this@MainActivity, SettingsActivity::class.java)) }
        }
        header.addView(brand, LinearLayout.LayoutParams(0, -2, 1f))
        header.addView(settings)
        root.addView(header)

        val clock = TextView(this).apply {
            text = android.text.format.DateFormat.format("HH:mm", java.util.Date()).toString()
            textSize = 52f
            setTextColor(Color.WHITE)
            setPadding(4, 24, 4, 4)
        }
        root.addView(clock)

        val widgetTitle = TextView(this).apply {
            text = "WIDGETS  ·  Nhấn + để thêm"
            textSize = 13f
            setTextColor(0xFFDDE3FF.toInt())
            setPadding(4, 18, 4, 8)
        }
        root.addView(widgetTitle)
        widgetArea = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(8, 8, 8, 8)
            background = glassBackground()
        }
        root.addView(widgetArea, LinearLayout.LayoutParams(-1, 0, 1.2f))

        val widgetButtons = LinearLayout(this).apply {
            gravity = Gravity.END
            val add = Button(this@MainActivity).apply {
                text = "+ Widget"
                setOnClickListener { pickWidget() }
            }
            addView(add)
        }
        root.addView(widgetButtons)

        val appTitle = TextView(this).apply {
            text = "ỨNG DỤNG"
            textSize = 13f
            setTextColor(0xFFDDE3FF.toInt())
            setPadding(4, 14, 4, 8)
        }
        root.addView(appTitle)
        val apps = loadLaunchableApps()
        val grid = GridLayout(this).apply {
            columnCount = 5
            rowCount = ((apps.size + 4) / 5).coerceAtLeast(1)
        }
        apps.take(20).forEach { app ->
            val item = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                setPadding(3, 8, 3, 8)
                setOnClickListener {
                    packageManager.getLaunchIntentForPackage(app.packageName)?.let { startActivity(it) }
                }
            }
            val icon = ImageView(this).apply {
                setImageDrawable(app.loadIcon(packageManager))
                layoutParams = LinearLayout.LayoutParams(48, 48)
            }
            val label = TextView(this).apply {
                text = app.loadLabel(packageManager)
                textSize = 10f
                setTextColor(Color.WHITE)
                gravity = Gravity.CENTER
                maxLines = 1
            }
            item.addView(icon)
            item.addView(label)
            grid.addView(item, ViewGroup.LayoutParams(0, 104))
        }
        val scroll = ScrollView(this).apply { addView(grid) }
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        setContentView(root)
    }

    private fun glassBackground(): GradientDrawable =
        GradientDrawable().apply {
            setColor(0x35FFFFFF)
            cornerRadius = 30f
            setStroke(1, 0x55FFFFFF)
        }

    private fun loadLaunchableApps() =
        packageManager.getInstalledApplications(PackageManager.GET_META_DATA)
            .filter { packageManager.getLaunchIntentForPackage(it.packageName) != null }
            .sortedBy { it.loadLabel(packageManager).toString().lowercase() }

    private fun pickWidget() {
        val id = host.allocateAppWidgetId()
        val intent = Intent(AppWidgetManager.ACTION_APPWIDGET_PICK).apply {
            putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, id)
        }
        startActivityForResult(intent, 77)
    }

    @Deprecated("Legacy activity result API kept for broad Android compatibility")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 77) {
            val id = data?.getIntExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, -1) ?: -1
            if (resultCode == RESULT_OK && id != -1) {
                widgetIds.add(id)
                prefs.edit().putString("ids", widgetIds.joinToString(",")).apply()
                addWidgetView(id)
            } else if (id != -1) host.deleteAppWidgetId(id)
        }
    }

    private fun restoreWidgets() {
        val ids = prefs.getString("ids", "").orEmpty()
        ids.split(",").mapNotNull { it.toIntOrNull() }.forEach {
            widgetIds.add(it)
            addWidgetView(it)
        }
    }

    private fun addWidgetView(id: Int) {
        val manager = AppWidgetManager.getInstance(this)
        val info = manager.getAppWidgetInfo(id) ?: return
        val view: AppWidgetHostView = host.createView(this, id, info)
        view.setAppWidget(id, info)
        widgetArea.addView(view, LinearLayout.LayoutParams(-1, -2).apply {
            bottomMargin = 10
        })
    }

    override fun onStart() { super.onStart(); host.startListening() }
    override fun onStop() { host.stopListening(); super.onStop() }
    override fun onDestroy() { host.stopListening(); super.onDestroy() }
}

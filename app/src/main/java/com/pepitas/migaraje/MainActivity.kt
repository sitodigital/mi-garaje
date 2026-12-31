package com.pepitas.migaraje

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val background = Color.rgb(19, 39, 45)
        val mint = Color.rgb(142, 214, 177)
        val white = Color.WHITE

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 48, 32, 48)
            setBackgroundColor(background)
        }

        val title = TextView(this).apply {
            text = "MI GARAJE"
            textSize = 30f
            setTextColor(white)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Control automático de ParkingDoor"
            textSize = 16f
            setTextColor(mint)
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 36)
        }

        val status = TextView(this).apply {
            text = "Aplicación creada\n\nGPS: pendiente de configurar\nBluetooth: pendiente de configurar\nParkingDoor: pendiente de vincular"
            textSize = 17f
            setTextColor(white)
            gravity = Gravity.CENTER
            setPadding(20, 28, 20, 28)
        }

        val note = TextView(this).apply {
            text = "Todavía no abre la puerta. Primero configuraremos y probaremos cada permiso."
            textSize = 13f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(8, 32, 8, 0)
        }

        root.addView(title, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        root.addView(subtitle, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        root.addView(status, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        root.addView(note, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))

        setContentView(root)
    }
}

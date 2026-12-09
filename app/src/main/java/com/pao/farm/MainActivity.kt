package com.pao.farm

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(24, 30, 24, 24)
        layout.setBackgroundColor(Color.rgb(245,250,245))

        val title = TextView(this)
        title.text = "🌱 PA.O FARM"
        title.textSize = 30f
        title.setTextColor(Color.rgb(20,100,55))
        title.gravity = Gravity.CENTER
        layout.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "ပအိုဝ်ႏတောင်သူ လယ်သမားအကူအညီ"
        subtitle.textSize = 17f
        subtitle.gravity = Gravity.CENTER
        layout.addView(subtitle)

        val menu = listOf(
            "🌾 စိုက်ပျိုးနည်းများ",
            "📈 သီးနှံဈေးနှုန်း",
            "🌦️ ရာသီဥတု",
            "🍃 သီးနှံရောဂါ ဗဟုသုတ",
            "🏪 စိုက်ပျိုးရေးပစ္စည်းဆိုင်များ",
            "💬 တောင်သူမေးမြန်းခန်း"
        )

        menu.forEach { item ->
            val button = Button(this)
            button.text = item
            button.textSize = 16f
            layout.addView(button)
        }

        setContentView(layout)
    }
}

package com.pao.farm

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val green = Color.rgb(24, 105, 62)
    private val darkGreen = Color.rgb(15, 61, 39)
    private val pale = Color.rgb(238, 248, 240)
    private val ink = Color.rgb(31, 48, 38)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()
    }

    private fun showHome() {
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(247, 250, 247))
        }

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(18), dp(18), dp(24))
        }

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(22), dp(20), dp(22))
            setBackgroundColor(darkGreen)
        }
        header.addView(label("🌱 PA.O FARM", 26, Color.WHITE, true))
        header.addView(label("ပအိုဝ်ႏတောင်သူ လယ်သမားအကူအညီ", 15, Color.rgb(220, 242, 225), false))
        header.addView(space(12))
        header.addView(label("မင်္ဂလာပါ တောင်သူကြီး 👨‍🌾", 20, Color.WHITE, true))
        header.addView(label("သင့်စိုက်ပျိုးရေးအတွက် ဘာကူညီပေးရမလဲ။", 14, Color.WHITE, false))
        content.addView(header)

        content.addView(space(20))
        content.addView(label("အဓိကဝန်ဆောင်မှုများ", 20, ink, true))
        content.addView(space(10))

        val rows = listOf(
            Pair("🌾", "စိုက်ပျိုးနည်းများ"),
            Pair("📈", "သီးနှံဈေးနှုန်း"),
            Pair("🌦️", "ရာသီဥတု"),
            Pair("🍃", "သီးနှံရောဂါ ဗဟုသုတ"),
            Pair("🏪", "စိုက်ပျိုးရေးပစ္စည်းဆိုင်များ"),
            Pair("💬", "တောင်သူမေးမြန်းခန်း")
        )
        rows.chunked(2).forEach { pair ->
            val row = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
            }
            pair.forEach { item ->
                row.addView(serviceCard(item.first, item.second), LinearLayout.LayoutParams(0, dp(112), 1f).apply {
                    marginEnd = dp(8)
                    bottomMargin = dp(8)
                })
            }
            if (pair.size == 1) row.addView(View(this), LinearLayout.LayoutParams(0, dp(112), 1f))
            content.addView(row)
        }

        content.addView(space(12))
        content.addView(label("🌱 ယနေ့အတွက် စိုက်ပျိုးရေးအကြံပြုချက်", 18, darkGreen, true))
        content.addView(space(8))
        content.addView(infoCard(
            "စိုက်ပျိုးရေးကို စတင်မည့်အခါ",
            "မျိုးစေ့ရွေးချယ်ခြင်း၊ မြေဆီလွှာအခြေအနေ စစ်ဆေးခြင်းနှင့် ဒေသရာသီဥတုကို လေ့လာခြင်းတို့ကို အရင်ပြုလုပ်ပါ။"
        ))
        content.addView(space(14))
        content.addView(label("မှတ်ချက်", 16, green, true))
        content.addView(label("ဤ Version 1.0 သည် စတင်မိတ်ဆက်သည့် မူကြမ်းဖြစ်သည်။ ဈေးနှုန်းနှင့် မိုးလေဝသအချက်အလက်များကို အတည်ပြုရင်းမြစ်များနှင့် ချိတ်ဆက်ပြီးမှ ထည့်သွင်းမည်။", 13, ink, false))

        scroll.addView(content)
        page.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        val footer = TextView(this).apply {
            text = "⌂  မူလစာမျက်နှာ       🌾  စိုက်ပျိုးနည်း       ☰  အချက်အလက်"
            textSize = 13f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(dp(8), dp(16), dp(8), dp(16))
            setBackgroundColor(darkGreen)
        }
        page.addView(footer)
        setContentView(page)
    }

    private fun serviceCard(icon: String, title: String): View {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(8), dp(10), dp(8), dp(10))
            setBackgroundColor(Color.WHITE)
            elevation = dp(2).toFloat()
            addView(label(icon, 26, green, false))
            addView(label(title, 14, ink, true).apply { gravity = Gravity.CENTER })
            setOnClickListener {
                Toast.makeText(this@MainActivity, "$title — မကြာမီ ထည့်သွင်းပေးပါမည်", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun infoCard(title: String, body: String): View {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(14), dp(16), dp(14))
            setBackgroundColor(pale)
            addView(label(title, 16, darkGreen, true))
            addView(space(6))
            addView(label(body, 14, ink, false))
        }
    }

    private fun label(value: String, size: Int, color: Int, bold: Boolean): TextView =
        TextView(this).apply {
            text = value
            textSize = size.toFloat()
            setTextColor(color)
            if (bold) setTypeface(typeface, Typeface.BOLD)
        }

    private fun space(height: Int) = View(this).apply {
        layoutParams = LinearLayout.LayoutParams(1, dp(height))
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}

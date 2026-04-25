package com.example.baitapxucxac

import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER

        val img = ImageView(this)
        val initialId = resources.getIdentifier("dice_1", "drawable", packageName)
        img.setImageResource(initialId)

        val btn = Button(this)
        btn.text = "Lắc xúc xắc"

        layout.addView(img)
        layout.addView(btn)
        setContentView(layout)

        btn.setOnClickListener {
            val num = (1..6).random()
            val resId = resources.getIdentifier("dice_$num", "drawable", packageName)
            img.setImageResource(resId)
        }
    }
}
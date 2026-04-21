package com.example.p2.QUIZ1

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.p2.R

class LuasLingkaran : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_luas_lingkaran)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val input1 : TextView = findViewById(R.id.input1)
        val btnhitung : Button = findViewById(R.id.btnhitung)
        val btnback : Button = findViewById(R.id.btnback)
        val hasil : TextView = findViewById(R.id.hasil)

        btnhitung.setOnClickListener{
            val a = input1.text.toString()
            val b = 3.14 * a.toInt() * a.toInt()

            hasil.text = b.toString()
        }

        btnback.setOnClickListener{
            finish()
        }
    }
}
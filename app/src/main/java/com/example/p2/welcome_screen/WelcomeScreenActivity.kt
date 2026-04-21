package com.example.p2.welcome_screen

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2
import com.example.p2.R
import com.example.p2.LoginActivity
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator

class WelcomeScreenActivity : AppCompatActivity() {
    private lateinit var viewPager : ViewPager2
    private lateinit var dotsIndicator: DotsIndicator
    private lateinit var btnNext : Button
    private lateinit var btnskip : Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_welcome_screen)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        viewPager = findViewById(R.id.viewpager)
        dotsIndicator = findViewById(R.id.dotindicator)
        btnNext = findViewById(R.id.btnNext)
        btnskip = findViewById(R.id.btnskip)

        val fragmentList = listOf(WelcomeFragment1(),WelcomeFragment2(),WelcomeFragment3())
        val adapter = PageAdapter(this, fragmentList)

        viewPager.adapter = adapter

        //dotsindicator
        dotsIndicator.attachTo(viewPager)

        btnNext.setOnClickListener{
            if (viewPager.currentItem < fragmentList.size -1){
                viewPager.currentItem += 1
            } else {
                finishWelcomeScreen()
            }
        }
        btnskip.setOnClickListener{
            finishWelcomeScreen()
        }

        viewPager.registerOnPageChangeCallback(object: ViewPager2.OnPageChangeCallback(){
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                if(position == fragmentList.size - 1){
                    btnNext.text= "Finish"
                    btnskip.visibility = View.GONE
                }else{
                    btnNext.text = "Next"
                    btnskip.visibility = View.VISIBLE
                }
            }
        })

    }

    private fun finishWelcomeScreen() {
        // Simpan status bahwa OnBoarding sudah dilalui
        val sharPref = getSharedPreferences("userpref", MODE_PRIVATE)
        sharPref.edit().putBoolean("first_time_launch", false).apply()

        startActivity(Intent(this,LoginActivity::class.java))

    }
}
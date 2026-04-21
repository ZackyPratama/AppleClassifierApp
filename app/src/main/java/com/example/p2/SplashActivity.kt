package com.example.p2

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.p2.main.home.HomeFragment
import com.example.p2.welcome_screen.WelcomeScreenActivity
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //splash Screen
        lifecycleScope.launch{
            delay(1500)
            checkAppEntryPoint()
        }

    }

//    val intent = Intent(this, WelcomeScreenActivity::class.java)
//    startActivity(intent)
//    finish()

    private fun checkAppEntryPoint() {
        val sharpref = getSharedPreferences("userpref", MODE_PRIVATE)

        // Cek apakah ini pertama kali membuka aplikasi
        val isFirstTimeLaunch = sharpref.getBoolean("first_time_launch", true)

        // Cek status login dari UserPref
        val userPref = getSharedPreferences("UserPref", MODE_PRIVATE)
        val isLogin = userPref.getString("isLogin", null)

        val intent = when {
            // Jika pertama kali launch, arahkan ke OnBoarding
            isFirstTimeLaunch -> {
                Intent(this@SplashActivity, WelcomeScreenActivity::class.java)
            }
            // Jika belum login, arahkan ke Login
            isLogin == null -> {
                Intent(this@SplashActivity, LoginActivity::class.java)
            }
            // Jika sudah login, arahkan ke Dashboard
            else -> {
                Intent(this@SplashActivity, HomeFragment::class.java)
            }
        }

        startActivity(intent)
        finish()
    }
}
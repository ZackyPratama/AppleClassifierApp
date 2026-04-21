package com.example.p2.main

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.p2.main.klasifikasi.FragmentKlasifikasi
import com.example.p2.R
import com.example.p2.main.faq.HistoryFragment
import com.example.p2.main.home.HomeFragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0)
            insets
        }

        loadFragment(HomeFragment())

        val bottNav : BottomNavigationView =findViewById(R.id.bottomNavigationView)
        bottNav.setOnItemSelectedListener{
            when (it.itemId){
                R.id.home->{
                    loadFragment(HomeFragment())
                }
                R.id.klasifikasi->{
                    loadFragment(FragmentKlasifikasi())
                }
                R.id.history->{
                    loadFragment(HistoryFragment())
                }
            }
            true

        }
    }
    private fun loadFragment(fragment: Fragment){
        val transaction = supportFragmentManager.beginTransaction()
        transaction.replace(R.id.fragment_container,fragment)
        transaction.commit()
    }
}
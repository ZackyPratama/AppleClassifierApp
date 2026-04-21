package com.example.p2.basic_fragment

import android.os.Bundle
import android.view.MenuItem
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.p2.R

class FragmentActivity : AppCompatActivity() {

    private lateinit var toolbar: Toolbar
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_fragment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnfrag1 : Button = findViewById(R.id.btnfrag1)
        val btnfrag2 : Button = findViewById(R.id.btnfrag2)
        val btnfrag3 : Button = findViewById(R.id.btnfrag3)

        //inisialisasi toolbar
        toolbar = findViewById(R.id.toolbar)
        toolbar.setTitle("About Apples")
        setSupportActionBar(toolbar)


        //inisialisasi tombolback
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)

        supportFragmentManager.beginTransaction()
            .replace(R.id.frameLayout,FragmentFirst())
            .commit()

        btnfrag1.setOnClickListener{
            replaceFragment(FragmentFirst())
        }

        btnfrag2.setOnClickListener{
            replaceFragment(FragmentSecond())
        }

        btnfrag3.setOnClickListener{
            replaceFragment(FragmentThird())
        }
    }

    fun replaceFragment(fragment: Fragment){
        val transaction = supportFragmentManager.beginTransaction()
        transaction.replace(R.id.frameLayout,fragment)
        transaction.addToBackStack(null)
        transaction.commit()
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId){
            android.R.id.home->{
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    }

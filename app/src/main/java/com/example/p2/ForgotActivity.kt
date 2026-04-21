package com.example.p2

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.snackbar.Snackbar

class ForgotActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_forgot)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val sharpref: SharedPreferences = getSharedPreferences("userpref", Context.MODE_PRIVATE)
        val input1 : TextView = findViewById(R.id.input1)
        val btnemail : Button = findViewById(R.id.btnemail)

        btnemail.setOnClickListener{
            val a = input1.text.toString()

            if (a.isEmpty()){
                showsnackbar("Email tidak boleh kosong")
            }else if(a=="2255301002@mahasiswa.pcr.ac.id"){
                val editor = sharpref.edit()
                editor.putString("email",a)
                editor.apply()

                val intent = Intent(this, EmailActivity::class.java)
                startActivity(intent)
                finish()
            }else{
                showsnackbar("Email yang dimasukkan tidak valid")
            }
        }
    }
    private fun showsnackbar(message:String){
        val view = this.findViewById<View>(android.R.id.content)
        val snackbar = Snackbar.make(view,message, Snackbar.LENGTH_LONG)
        snackbar.setAction("undo"){
            Toast.makeText(this,"remember to fill the blank", Toast.LENGTH_SHORT).show()
        }
        snackbar.show()
    }
}
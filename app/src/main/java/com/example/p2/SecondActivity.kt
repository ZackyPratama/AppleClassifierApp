package com.example.p2

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.p2.basic_fragment.FragmentActivity
import com.example.p2.basic_listview.ListViewActivity
import com.example.p2.basic_recycleview.RecycleViewActivity
import com.example.p2.welcome_screen.WelcomeScreenActivity
import com.google.android.material.snackbar.Snackbar

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_second)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val sharpref = getSharedPreferences("userpref", Context.MODE_PRIVATE)
        val username = sharpref.getString("username",null)
        val textname : TextView = findViewById(R.id.name)

        textname.setText(username+" Sites")



        val btnback : Button = findViewById(R.id.btnback)
        val btnsnack : Button = findViewById(R.id.btnsnack)
        val btnsnack2 : Button = findViewById(R.id.btnsnack2)
        val btndialog : Button = findViewById(R.id.btndialog)
        val btnweb : Button = findViewById(R.id.btnweb)

        val btnfrag : Button = findViewById(R.id.btnfrag)

        val btnwelcome : Button = findViewById(R.id.btnwelcome)

        val btnlistitem : Button = findViewById(R.id.btnlistitem)

        val btnrecycleView : Button = findViewById(R.id.btnrecycleView)

        btnback.setOnClickListener{
            finish()
        }

        btnsnack.setOnClickListener{
            val view = this.findViewById<View>(android.R.id.content)
            val snackbar = Snackbar.make(view,"2025 constructor champion",Snackbar.LENGTH_LONG)
            snackbar.setAction("undo"){
                Toast.makeText(this,"remember",Toast.LENGTH_SHORT).show()
            }
            snackbar.show()
        }

        btnsnack2.setOnClickListener{
            showsnackbar("Cognizant!")
        }

        btnweb.setOnClickListener{
            val i = Intent(this,WebviewActivity::class.java)
            startActivity(i)
        }

        btndialog.setOnClickListener{
            AlertDialog.Builder(this)
                .setTitle("AM Cognizant is 2025 constructor champion")
                .setMessage("Are You agree?")
                .setPositiveButton("Yes"){dialogInterface,which ->
                    dialogInterface.dismiss()
                    showsnackbar("okay!")
                }
                .setNegativeButton("No",null)
                .show()
        }

        //fragment activity
        btnfrag.setOnClickListener{
            val i = Intent(this,FragmentActivity::class.java)
            startActivity(i)
        }

        //welcome screen
        btnwelcome.setOnClickListener{
            val i = Intent(this,WelcomeScreenActivity::class.java)
            startActivity(i)
        }

        btnlistitem.setOnClickListener{
            val i = Intent(this,ListViewActivity::class.java)
            startActivity(i)
        }

        btnrecycleView.setOnClickListener{
            val i = Intent(this, RecycleViewActivity::class.java)
            startActivity(i)
        }

    }
    private fun showsnackbar(message:String){
        val view = this.findViewById<View>(android.R.id.content)
        val snackbar = Snackbar.make(view,message,Snackbar.LENGTH_LONG)
        snackbar.setAction("undo"){
            Toast.makeText(this,"remember",Toast.LENGTH_SHORT).show()
        }
        snackbar.show()
    }
}
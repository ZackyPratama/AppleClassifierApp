package com.example.p2.QUIZ1

import android.content.Intent
import android.os.Bundle
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.p2.QUIZ1.mie.MieActivity
import com.example.p2.R
import com.example.p2.basic_listview.Detail_ListView1
import com.example.p2.basic_listview.Detail_ListView2
import com.example.p2.basic_listview.Detail_ListView3
import com.example.p2.basic_listview.Detail_ListView4
import com.example.p2.basic_listview.ListAdapter
import com.example.p2.basic_listview.ListModel
import com.example.p2.basic_recycleview.RecycleViewActivity

class QuizActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_quiz)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val ListView: ListView = findViewById(R.id.ListView)

        val menulist = listOf(
            ListModel("Menghitung Luas Lingkaran", " ", R.drawable.ic_circle),
            ListModel("Tutorial Memasak Mie", " ", R.drawable.ic_mie),
        )

        val adapter = ListAdapter(this, menulist)
        ListView.adapter = adapter

        ListView.setOnItemClickListener { parent, view, position, id, ->
            val selectedItem = menulist[position]
            if (selectedItem.name == "Menghitung Luas Lingkaran") {
                val intent = Intent(this, LuasLingkaran::class.java)
                startActivity(intent)
                Toast.makeText(
                    this,
                    "redirected ke halaman Profile ${selectedItem.name}",
                    Toast.LENGTH_LONG
                ).show()

            } else {
                val intent = Intent(this, MieActivity::class.java)
                startActivity(intent)
                Toast.makeText(this, "kamu klik ${selectedItem.name}", Toast.LENGTH_LONG).show()

            }
        }
    }
}
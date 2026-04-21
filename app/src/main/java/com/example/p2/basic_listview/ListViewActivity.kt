package com.example.p2.basic_listview

import android.content.Intent
import android.os.Bundle
import android.widget.ListAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.p2.R
import com.example.p2.basic_recycleview.RecycleViewActivity

class ListViewActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_list_view)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val listView : ListView = findViewById(R.id.listview)

        val menulist= listOf(
            ListModel("Profil", " ", R.drawable.ic_profile),
            ListModel("Komunitas", " ", R.drawable.ic_person),
            ListModel("Tentang", " ", R.drawable.ic_info),
            ListModel("Pengaturan", " ", R.drawable.ic_setting),
            ListModel("News", "Recycle view", R.drawable.ic_menu),

            )

        val adapter = ListAdapter(this, menulist)
        listView.adapter = adapter

        //pesan ketika klik
        listView.setOnItemClickListener{ parent, view, position, id, ->
            val selectedItem = menulist[position]
            if (selectedItem.name == "Profil") {
                // Pindah ke DetailActivity
                val intent = Intent(this, Detail_ListView1::class.java)
                startActivity(intent)
                Toast.makeText(this, "redirected ke halaman Profile ${selectedItem.name}",Toast.LENGTH_LONG).show()
            }else if(selectedItem.name == "Komunitas"){
                // Pindah ke DetailActivity
                val intent = Intent(this, Detail_ListView2::class.java)
                startActivity(intent)
                Toast.makeText(this, "redirected ke halaman Komunitas ${selectedItem.name}",Toast.LENGTH_LONG).show()
            }else if(selectedItem.name == "Tentang"){
                // Pindah ke DetailActivity
                val intent = Intent(this, Detail_ListView3::class.java)
                startActivity(intent)
                Toast.makeText(this, "redirected ke halaman Tentang ${selectedItem.name}",Toast.LENGTH_LONG).show()
            }else if(selectedItem.name == "Pengaturan"){
                // Pindah ke DetailActivity
                val intent = Intent(this, Detail_ListView4::class.java)
                startActivity(intent)
                Toast.makeText(this, "redirected ke halaman Pengaturan ${selectedItem.name}",Toast.LENGTH_LONG).show()
            }else if(selectedItem.name == "News"){
                // Pindah ke DetailActivity
                val intent = Intent(this, RecycleViewActivity::class.java)
                startActivity(intent)
                Toast.makeText(this, "redirected ke halaman News ${selectedItem.name}",Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(this, "kamu klik ${selectedItem.name}",Toast.LENGTH_LONG).show()

            }
        }
    }
}
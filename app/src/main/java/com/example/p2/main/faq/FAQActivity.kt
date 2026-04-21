package com.example.p2.main.faq

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.ExpandableListView
import com.example.p2.R

class FAQActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_faq)

        // Data untuk pertanyaan dan jawaban
        val questions = listOf(
            "Apa itu FAQ?",
            "Bagaimana cara menggunakan aplikasi?",
            "Apa yang harus dilakukan jika ada masalah?"
        )

        val answers = listOf(
            "FAQ adalah halaman yang berisi pertanyaan yang sering diajukan beserta jawabannya.",
            "Cukup buka aplikasi dan pilih fitur yang Anda inginkan.",
            "Hubungi dukungan pelanggan kami melalui email atau telepon."
        )

        // Inisialisasi ExpandableListView
        val expandableListView: ExpandableListView = findViewById(R.id.expandableListView)
        val adapter = FAQAdapter(this, questions, answers)

        // Set adapter ke ExpandableListView
        expandableListView.setAdapter(adapter)
    }
}

package com.example.p2.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.p2.R
import com.example.p2.main.home.HomeFragment
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.google.android.material.textview.MaterialTextView


class BottomSheetFragment : BottomSheetDialogFragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate layout bottom sheet
        val rootView = inflater.inflate(R.layout.bottom_sheet_layout, container, false)

        // Set hasil perhitungan


        val hasil: TextView = rootView.findViewById(R.id.hasil)
        val result = "Hasil perhitungan dari aplikasi"
        hasil.setText(result)

        // Tombol untuk kembali ke Home Fragment
        val btnBackToHome: Button = rootView.findViewById(R.id.btnBackToHome)
        btnBackToHome.setOnClickListener {
            // Navigasi ke Home Fragment
            val transaction = requireActivity().supportFragmentManager.beginTransaction()
            transaction.replace(R.id.fragment_container, HomeFragment()) // Ganti dengan ID fragment container Anda
            transaction.addToBackStack(null)
            transaction.commit()
            dismiss() // Menutup Bottom Sheet
        }

        // Tombol untuk menutup Bottom Sheet
        val btnClose: Button = rootView.findViewById(R.id.btnClose)
        btnClose.setOnClickListener {
            dismiss() // Menutup Bottom Sheet
        }
        return rootView
    }
}

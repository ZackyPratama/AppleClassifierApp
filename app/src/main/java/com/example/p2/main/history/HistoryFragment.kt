package com.example.p2.main.faq

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ExpandableListView
import androidx.fragment.app.Fragment
import com.example.p2.R
import com.example.p2.main.klasifikasi.FragmentKlasifikasi
import com.google.android.material.floatingactionbutton.FloatingActionButton

class HistoryFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate layout fragment_history
        val rootView = inflater.inflate(R.layout.activity_history, container, false)

        // Data untuk pertanyaan dan jawaban
        val questions = listOf(
            "Apel 1",
            "Apel 2",
            "Apel 3"
        )

        val answers = listOf(
            "Apel 1",
            "Apel 2",
            "Apel 3"
        )

        // Inisialisasi ExpandableListView
        val expandableListView: ExpandableListView = rootView.findViewById(R.id.expandableListView)
        val adapter = FAQAdapter(requireContext(), questions, answers)

        // Set adapter ke ExpandableListView
        expandableListView.setAdapter(adapter)

        // Mendapatkan referensi FloatingActionButton
        val fab: FloatingActionButton = rootView.findViewById(R.id.fab)

        // Menambahkan onClickListener pada FAB
        fab.setOnClickListener {
            // Pindah ke Fragment Klasifikasi
            val transaction = requireActivity().supportFragmentManager.beginTransaction()
            transaction.replace(R.id.fragment_container, FragmentKlasifikasi()) // R.id.fragment_container adalah container untuk fragment di layout Anda
            transaction.addToBackStack(null) // Menambahkan fragment ke backstack
            transaction.commit()
        }
        return rootView
    }
}

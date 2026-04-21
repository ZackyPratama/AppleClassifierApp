package com.example.p2.basic_fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import com.example.p2.R


class FragmentThird : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view  = inflater.inflate(R.layout.fragment_basic_third, container, false)

        //inisialisasi link
        val link = arguments?.getString("link")

        //ubah textview jadi link
        val textView: TextView = view.findViewById(R.id.txt3)
        textView.text = link
        return view
    }


}
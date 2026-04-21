package com.example.p2.basic_fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import com.example.p2.R

class FragmentSecond : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_basic_second, container, false)
        val btnnextto3 : Button = view.findViewById(R.id.btnnextto3)

        btnnextto3.setOnClickListener{
            //inisialisasi fragment
            val fragmentThird = FragmentThird()

            //link di fragment
            val bundle = Bundle()
            bundle.putString("link","https://pcr.ac.id")
            fragmentThird.arguments = bundle
            (activity as? FragmentActivity)?.replaceFragment(fragmentThird)
        }
        return view
    }

}
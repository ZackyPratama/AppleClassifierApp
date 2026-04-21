package com.example.p2.basic_fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import com.example.p2.R

class FragmentFirst: Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_basic_first, container, false)
        val btnnextto2 : Button = view.findViewById(R.id.btnnextto2)

        btnnextto2.setOnClickListener{
            (activity as? FragmentActivity)?.replaceFragment(FragmentSecond())
        }

        return view
    }
}

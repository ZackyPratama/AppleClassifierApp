package com.example.p2.main.klasifikasi

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.viewpager2.widget.ViewPager2
import com.example.p2.R
import com.example.p2.basic_api.ui.adapter.message.MessageTabAdapter
import com.example.p2.databinding.FragmentMessageBinding
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class MessageFragment : Fragment() {

    private var _binding : FragmentMessageBinding? = null
    private val binding get() = _binding!!


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = FragmentMessageBinding.inflate(inflater,container, false)

        val view = inflater.inflate(R.layout.fragment_message, container, false)

        val tabLayout: TabLayout = view.findViewById(R.id.tablayout)
        val viewPager: ViewPager2 = view.findViewById(R.id.viewPager)

        val toolbar: MaterialToolbar = view.findViewById(R.id.toolbar)
        toolbar.setTitle("Message")

        binding.viewPager.adapter = MessageTabAdapter(requireActivity())
        TabLayoutMediator(binding.tablayout, binding.viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "Notification"
                1 -> "Information"
                else -> null
            }
        }.attach()

        return binding.root

    }
}
package com.example.p2.basic_api.ui.adapter.message

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.p2.main.klasifikasi.InformationFragment
import com.example.p2.main.klasifikasi.NotificationFragment

class MessageTabAdapter(
    activity: FragmentActivity
): FragmentStateAdapter(activity) {
    private val fragmentList = listOf(
        NotificationFragment(),
        InformationFragment()
    )

    override fun getItemCount(): Int {
        return fragmentList.size
    }

    override fun createFragment(position: Int): Fragment {
        return fragmentList[position]
    }
}
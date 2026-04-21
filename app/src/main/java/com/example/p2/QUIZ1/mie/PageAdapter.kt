package com.example.p2.QUIZ1.mie

import android.app.Activity
import androidx.fragment.app.Fragment
import androidx.fragment.app.ListFragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class PageAdapter (
    activity:MieActivity,
    private val fragments: List<Fragment>
): FragmentStateAdapter(activity){

    override fun getItemCount(): Int {
        return fragments.size
    }

    override fun createFragment(position: Int): Fragment {
        return fragments[position]
    }
}
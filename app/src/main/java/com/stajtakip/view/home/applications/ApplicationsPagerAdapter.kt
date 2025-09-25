package com.stajtakip.view.home.applications

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.stajtakip.view.home.applications.pages.AllApplicationsFragment
import com.stajtakip.view.home.applications.pages.MyApplicationsFragment
import com.stajtakip.view.home.applications.pages.SharedApplicationsFragment

class ApplicationsPagerAdapter (fragmentActivity: FragmentActivity) : FragmentStateAdapter (fragmentActivity) {
    override fun createFragment(position: Int): Fragment {
        return when (position){
            0 -> MyApplicationsFragment()
            1 -> AllApplicationsFragment()
            2 -> SharedApplicationsFragment()
            else -> MyApplicationsFragment()
        }
    }

    override fun getItemCount(): Int {
        return 3
    }
}
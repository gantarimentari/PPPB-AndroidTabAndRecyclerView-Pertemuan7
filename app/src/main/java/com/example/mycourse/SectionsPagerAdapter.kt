package com.example.mycourse

import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

// kelas yang digunakan untuk mengatur antara Tab Layout dan ViewPager
class SectionsPagerAdapter(activity: AppCompatActivity):
    FragmentStateAdapter(activity) {

    // fungsi yang menentukan
    // tab 1 merujuk ke fragment mana
    // tab 2 menujuk ke fragment mana
    override fun createFragment(position: Int): Fragment {
        var fragment: Fragment? = null
        when(position) {
            0 -> fragment = MateriSatuFragment()
            1 -> fragment = MateriDuaFragment()
        }
        return fragment as Fragment
    }

    override fun getItemCount(): Int {
        // karena kita punya 2 tabs
        // maka kita return 2
        return 2
    }

}
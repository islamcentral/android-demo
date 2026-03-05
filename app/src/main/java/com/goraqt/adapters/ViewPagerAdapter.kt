package com.goraqt.adapters

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.goraqt.ui.fragments.CameraFragment
import com.goraqt.ui.fragments.HomeFragment
import com.goraqt.ui.fragments.QrScanFragment

/**
 * Created by Nitesh on 02-June-21.
 */

class ViewPagerAdapter(
    activity: FragmentActivity,
    private val titles: List<String>
) : FragmentStateAdapter(activity) {
    override fun getItemCount(): Int = titles.size

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> {
                HomeFragment()
            }

            1 -> {
                QrScanFragment()
            }

            2 -> {
                CameraFragment()
            }

            else ->  {
                HomeFragment()
            }
        }
    }
}

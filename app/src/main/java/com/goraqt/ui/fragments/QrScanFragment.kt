package com.goraqt.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import com.goraqt.R
import com.goraqt.base.BaseFragment
import com.goraqt.databinding.FragmentQrscanBinding


class QrScanFragment : BaseFragment(){

    lateinit var binding: FragmentQrscanBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        init()
    }


    private fun init() {

    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        // Inflate the layout for this fragment
        binding = DataBindingUtil.inflate(
            inflater,
            R.layout.fragment_qrscan,
            container,
            false
        )
        return binding.root
    }

}

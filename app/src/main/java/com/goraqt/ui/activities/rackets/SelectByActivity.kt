package com.goraqt.ui.activities.rackets

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.databinding.DataBindingUtil
import com.goraqt.R
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivitySelectByBinding
import com.goraqt.ui.activities.FAQActivity
import com.goraqt.ui.activities.MainActivity
import com.goraqt.utils.DateTimeUtils


class SelectByActivity : BaseActivity() {

    lateinit var binding: ActivitySelectByBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_select_by
        )
        init()
    }

    private fun init() {
        binding.toolBar.ivCart.visibility = View.VISIBLE
        setupClickListener()
        setDateTime()

    }

    private fun setDateTime(){
        binding.toolBar.txtDate.text = DateTimeUtils.getFormattedDateTime()
    }


    private fun setupClickListener() {
        binding.toolBar.ivBack.setOnClickListener(this)
        binding.toolBar.icHome.setOnClickListener(this)
        binding.mbBrand.setOnClickListener(this)
        binding.mbScan.setOnClickListener(this)
//        binding.mbDeeperDive.setOnClickListener(this)
        binding.bottomBar.txtHelp.setOnClickListener(this)
        binding.toolBar.ivCart.visibility =View.VISIBLE
        binding.toolBar.ivCart.setOnClickListener(this)
    }

    override fun onClick(view: View?) {
        when (view?.id) {
            R.id.ivBack -> {
                onBackPressed()
              
            }
            R.id.icHome -> {
                val intent = Intent(this,  MainActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                switchActivity(intent)
                finish()
            }

            R.id.txtHelp -> {
                val intent = Intent(this, FAQActivity::class.java)
                switchActivity(intent)

            }
            R.id.mbBrand -> {
                val intent = Intent(this, SelectBrandActivity::class.java)
                switchActivity(intent)
              
            }
            R.id.ivCart -> {
                val intent = Intent(this, ConfirmReviewOrderActivity::class.java)
                startActivity(intent)
            }

            R.id.mbScan -> {
                val intent = Intent(this, RacketSelectYearActivity::class.java)
                switchActivity(intent)
            }
        }
    }

}
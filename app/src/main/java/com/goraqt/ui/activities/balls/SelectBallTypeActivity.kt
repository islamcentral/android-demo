package com.goraqt.ui.activities.balls

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.databinding.DataBindingUtil
import com.goraqt.R
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivityBallTypeBinding
import com.goraqt.ui.activities.FAQActivity
import com.goraqt.ui.activities.MainActivity
import com.goraqt.ui.activities.SelectLanguageActivity
import com.goraqt.ui.activities.checkout.ConfirmOrderActivity
import com.goraqt.utils.Constants
import com.goraqt.utils.DateTimeUtils


class SelectBallTypeActivity : BaseActivity() {

    lateinit var binding: ActivityBallTypeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_ball_type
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
        binding.mbLocation.setOnClickListener(this)
        binding.mbScan.setOnClickListener(this)
        binding.mbPick.setOnClickListener(this)
        binding.bottomBar.mbLanguage.setOnClickListener(this)
        binding.bottomBar.mbFAQs.setOnClickListener(this)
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
            }

            R.id.txtHelp -> {
                val intent = Intent(this, FAQActivity::class.java)
                switchActivity(intent)

            }
            R.id.mbLocation -> {
                val intent = Intent(this,  BallDetailsActivity::class.java)
                intent.putExtra(Constants.INTENT_KEY_DATA,0)
                switchActivity(intent)
            }
            R.id.mbScan -> {
                val intent = Intent(this,  BallSelectActivity::class.java)
                switchActivity(intent)
               
            }
            R.id.mbPick -> {
                val intent = Intent(this,  DeeperDiveActivity::class.java)
                switchActivity(intent)

            }
            R.id.mbLanguage -> {
                val intent = Intent(this, SelectLanguageActivity::class.java)
                switchActivity(intent)
            }
            R.id.mbFAQs -> {
                val intent = Intent(this, FAQActivity::class.java)
                switchActivity(intent)
            }

            R.id.txtHelp -> {
                val intent = Intent(this, FAQActivity::class.java)
                switchActivity(intent)
            }
            R.id.ivCart -> {
                val intent = Intent(this, ConfirmOrderActivity::class.java)
                startActivity(intent)
            }
        }
    }


}
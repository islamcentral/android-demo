package com.goraqt.ui.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.databinding.DataBindingUtil
import com.goraqt.R
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivitySelectOptionBinding
import com.goraqt.ui.activities.checkout.EnterQRActivity
import com.goraqt.ui.activities.rackets.ConfirmReviewOrderActivity
import com.goraqt.utils.Constants
import com.goraqt.utils.DateTimeUtils


class SelectOptionActivity : BaseActivity() {

    lateinit var binding: ActivitySelectOptionBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_select_option
        )
        init()
    }

    private fun init() {
        setupClickListener()
        setDateTime()

    }

    private fun setDateTime(){
        binding.toolBar.txtDate.text = DateTimeUtils.getFormattedDateTime()
    }

    private fun setupClickListener() {
        binding.toolBar.ivBack.setOnClickListener(this)
        binding.toolBar.icHome.setOnClickListener(this)
        binding.mbCheckout.setOnClickListener(this)
        binding.mbReturn.setOnClickListener(this)
        binding.bottomBar.txtHelp.setOnClickListener(this)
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
                val intent = Intent(this, MainActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                switchActivity(intent)
                finish()
            }

            R.id.txtHelp -> {
                val intent = Intent(this, FAQActivity::class.java)
                switchActivity(intent)

            }

            R.id.mbCheckout -> {
                val intent = Intent(this, EnterQRActivity::class.java)
                intent.putExtra(Constants.INTENT_KEY_DATA, Constants.CHECKOUT)
                switchActivity(intent)

            }

            R.id.mbReturn -> {
                val intent = Intent(this, EnterQRActivity::class.java)
                intent.putExtra(Constants.INTENT_KEY_DATA, Constants.RETURN)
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
            R.id.ivCart -> {
                val intent = Intent(this, ConfirmReviewOrderActivity::class.java)
                startActivity(intent)
            }
        }
    }


}
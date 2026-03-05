package com.goraqt.ui.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.databinding.DataBindingUtil
import com.goraqt.R
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivityHaveFunBinding
import com.goraqt.utils.Constants
import com.goraqt.utils.DateTimeUtils


class HaveFunActivity : BaseActivity(){

    lateinit var binding: ActivityHaveFunBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_have_fun
        )
        init()
    }

    private fun init() {
        binding.toolBar.ivCart.visibility = View.VISIBLE
        if(intent.hasExtra(Constants.INTENT_KEY_DATA)){
            val title = intent.getStringExtra(Constants.INTENT_KEY_DATA)
            binding.txtTitle.text = title
        }
        setupClickListener()
        setDateTime()

    }

    private fun setDateTime(){
        binding.toolBar.txtDate.text = DateTimeUtils.getFormattedDateTime()
    }



    private fun setupClickListener() {
        binding.toolBar.ivBack.setOnClickListener(this)
        binding.toolBar.icHome.setOnClickListener(this)
        binding.bottomBar.txtHelp.setOnClickListener(this)
        binding.bottomBar.mbLanguage.setOnClickListener(this)
        binding.bottomBar.mbFAQs.setOnClickListener(this)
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
            R.id.mbLanguage -> {
                val intent = Intent(this, SelectLanguageActivity::class.java)
                switchActivity(intent)
            }
            R.id.mbFAQs -> {
                val intent = Intent(this, FAQActivity::class.java)
                switchActivity(intent)
            }
        }
    }



}
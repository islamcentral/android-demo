package com.goraqt.ui.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.databinding.DataBindingUtil
import com.goraqt.R
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivityWelcomeBinding
import com.goraqt.utils.Constants
import com.goraqt.utils.DateTimeUtils
import com.goraqt.utils.Utils


class WelcomeActivity : BaseActivity() {
    lateinit var binding: ActivityWelcomeBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_welcome
        )
        Utils.getScreenDisplay(this@WelcomeActivity)
        init()
    }

    private fun init() {
        binding.toolBar.ivBack.visibility = View.GONE
        binding.toolBar.txtBack.visibility = View.GONE
        binding.toolBar.ivCart.visibility = View.GONE
        binding.toolBar.icHome.visibility = View.GONE
        binding.toolBar.txtHome.visibility = View.GONE
        setupClickListener()
        setDateTime()
    }

    private fun setDateTime(){
        binding.toolBar.txtDate.text = DateTimeUtils.getFormattedDateTime()
    }





    private fun setupClickListener() {
        binding.mbKiosk.setOnClickListener(this)
        binding.mbApp.setOnClickListener(this)


    }


    override fun onClick(view: View?) {
        when (view?.id) {
            R.id.mbKiosk -> {
                switchActivity(Intent(this, MainActivity::class.java).apply {
                })
            }
            R.id.mbApp -> {
                val uri = Uri.parse(Constants.FIGMA_BASE_URL)
                val intent = Intent(Intent.ACTION_VIEW, uri)
                startActivity(intent)
            }

        }
    }

}
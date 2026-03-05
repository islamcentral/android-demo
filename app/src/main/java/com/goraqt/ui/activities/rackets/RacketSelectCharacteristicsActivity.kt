package com.goraqt.ui.activities.rackets

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.databinding.DataBindingUtil
import com.goraqt.R
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivityRacketSelectCharacteristicsBinding
import com.goraqt.ui.activities.FAQActivity
import com.goraqt.ui.activities.MainActivity
import com.goraqt.utils.Constants
import com.goraqt.utils.DateTimeUtils

class RacketSelectCharacteristicsActivity : BaseActivity() {

    lateinit var binding: ActivityRacketSelectCharacteristicsBinding
    var name =""


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_racket_select_characteristics
        )

        init()

    }

    private fun init(){
        setupClickListener()
        getIntentt()
        setDateTime()

    }

    private fun setDateTime(){
        binding.toolBar.txtDate.text = DateTimeUtils.getFormattedDateTime()
    }

    private fun getIntentt() {
        if (intent.hasExtra(Constants.INTENT_KEY_DATA)) {
            name = intent.getStringExtra(Constants.INTENT_KEY_DATA)!!
            when (name) {
            /*    "red" -> {

                }*/
/*
                "workout warrior" -> {

                }*/

            }
        }
    }

    private fun setupClickListener() {
        binding.toolBar.ivBack.setOnClickListener(this)
        binding.toolBar.icHome.setOnClickListener(this)
        binding.mbComfortable.setOnClickListener(this)
        binding.mbLotofPower.setOnClickListener(this)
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
                val intent = Intent(this, MainActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                switchActivity(intent)
                finish()
            }

            R.id.txtHelp -> {
                val intent = Intent(this, FAQActivity::class.java)
                switchActivity(intent)

            }

            R.id.mbComfortable -> {

                val intent = Intent(this, RacketDetailsActivity::class.java)
                intent.putExtra(Constants.INTENT_KEY_DATA, "red")
                switchActivity(intent)
            }

            R.id.mbLotofPower -> {

                val intent = Intent(this, RacketDetailsActivity::class.java)
                intent.putExtra(Constants.INTENT_KEY_DATA, "mixed")
                switchActivity(intent)
            }
        }
    }

}
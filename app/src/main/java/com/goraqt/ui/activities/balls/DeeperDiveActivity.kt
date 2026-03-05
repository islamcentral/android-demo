package com.goraqt.ui.activities.balls

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.databinding.DataBindingUtil
import com.goraqt.R
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivityDeeperDiveBinding
import com.goraqt.ui.activities.FAQActivity
import com.goraqt.ui.activities.MainActivity
import com.goraqt.ui.activities.SelectLanguageActivity
import com.goraqt.ui.activities.rackets.ConfirmReviewOrderActivity


class DeeperDiveActivity : BaseActivity() {

    lateinit var binding: ActivityDeeperDiveBinding
    private var currentIndex = 0
    private val imageList = listOf(
        R.drawable.deep_dive_1, R.drawable.deep_dive_2, R.drawable.deep_dive_3,R.drawable.deep_dive_4
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_deeper_dive)
        init()
    }

    private fun init() {
        setupClickListener()
    }


    private fun setupClickListener() {
        binding.image.setOnClickListener(this)


    }

    override fun onClick(view: View?) {
        when (view?.id) {
            R.id.image -> {
                currentIndex = (currentIndex + 1) % imageList.size
                binding.image.setImageResource(imageList[currentIndex])
                if(currentIndex == 0){
                    val intent = Intent(this,  MainActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    switchActivity(intent)

                }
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
                val intent = Intent(this, ConfirmReviewOrderActivity::class.java)
                startActivity(intent)
            }

        }
    }


}
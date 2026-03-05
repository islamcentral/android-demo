package com.goraqt.ui.activities.checkout

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.databinding.DataBindingUtil
import com.goraqt.R
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivitySomethingElseBinding
import com.goraqt.ui.activities.FAQActivity
import com.goraqt.ui.activities.MainActivity
import com.goraqt.ui.activities.SelectLanguageActivity
import com.goraqt.ui.activities.SportsTypeActivity
import com.goraqt.ui.activities.balls.SportsTypeBallActivity
import com.goraqt.utils.DateTimeUtils
import pl.droidsonroids.gif.GifDrawable


class SomethingElseActivity : BaseActivity() {

    lateinit var binding: ActivitySomethingElseBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_something_else
        )
        init()
    }

    private fun init() {
        setupClickListener()
        binding.toolBar.ivBack.visibility =View.VISIBLE
        binding.toolBar.ivCart.visibility =View.VISIBLE
        val gifDrawableCount = binding.ivCounter.drawable as GifDrawable
        gifDrawableCount.setSpeed(2.0f)
        gifDrawableCount.addAnimationListener {
            binding.ivCounter.visibility = View.GONE
            val intent = Intent(this@SomethingElseActivity, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            switchActivity(intent)
            finish()
        }
        setDateTime()

    }

    private fun setDateTime(){
        binding.toolBar.txtDate.text = DateTimeUtils.getFormattedDateTime()
    }


    private fun setupClickListener() {
        binding.mbRacquet.setOnClickListener(this)
        binding.mbBalls.setOnClickListener(this)
        binding.mbHome.setOnClickListener(this)
        binding.bottomBar.mbLanguage.setOnClickListener(this)
        binding.bottomBar.mbFAQs.setOnClickListener(this)
        binding.toolBar.ivBack.setOnClickListener(this)
        binding.toolBar.icHome.setOnClickListener(this)
        binding.bottomBar.mbLanguage.setOnClickListener(this)
        binding.bottomBar.mbFAQs.setOnClickListener(this)

    }


    override fun onClick(view: View?) {
        when (view?.id) {
            R.id.ivBack -> {
                onBackPressed()

            }
            R.id.mbHome -> {
                val intent = Intent(this, MainActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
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
            R.id.icHome -> {
                val intent = Intent(this, MainActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                switchActivity(intent)
            }

            R.id.mbBalls -> {
                val intent = Intent(this,  SportsTypeBallActivity::class.java)
                switchActivity(intent)
            }

            R.id.mbRacquet -> {
                val intent = Intent(this,  SportsTypeActivity::class.java)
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
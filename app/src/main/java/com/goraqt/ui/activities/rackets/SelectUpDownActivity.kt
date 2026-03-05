package com.goraqt.ui.activities.rackets

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import androidx.databinding.DataBindingUtil
import com.goraqt.R
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivitySelectUpDownBinding
import com.goraqt.interfaces.OnItemClickListener
import com.goraqt.models.BaseModel
import com.goraqt.ui.activities.FAQActivity
import com.goraqt.ui.activities.MainActivity
import com.goraqt.ui.activities.SelectLanguageActivity
import com.goraqt.utils.Constants
import com.goraqt.utils.DateTimeUtils
import com.goraqt.utils.OverlayDialogFragment
import pl.droidsonroids.gif.GifDrawable

class SelectUpDownActivity : BaseActivity(), OnItemClickListener<BaseModel> {

    lateinit var binding: ActivitySelectUpDownBinding
    var name = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_select_up_down
        )

        val gifDrawableCount = binding.mbUpButton.drawable as GifDrawable
        gifDrawableCount.stop()
        gifDrawableCount.addAnimationListener {
            val overlayDialog = OverlayDialogFragment()
            overlayDialog.show(supportFragmentManager, "OverlayDialog")
        }
        binding.mbUpButton.setOnClickListener {
            val gifDrawableCount = binding.mbUpButton.drawable as GifDrawable
            gifDrawableCount.loopCount = 1
            gifDrawableCount.setSpeed(2.0f)
            gifDrawableCount.start()
        }

        val gifDrawableCount1 = binding.mbDownButton.drawable as GifDrawable
        gifDrawableCount1.stop()
        gifDrawableCount1.addAnimationListener {
            val overlayDialog = OverlayDialogFragment()
            overlayDialog.show(supportFragmentManager, "OverlayDialog")
        }
        binding.mbDownButton.setOnClickListener {
            val gifDrawableCount1 = binding.mbDownButton.drawable as GifDrawable
            gifDrawableCount1.loopCount = 1
            gifDrawableCount1.setSpeed(2.0f)
            gifDrawableCount1.start()
        }


        getIntentt()
        setupClickListener()
        setDateTime()

    }

    private fun setDateTime(){
        binding.toolBar.txtDate.text = DateTimeUtils.getFormattedDateTime()
    }

    private fun setupClickListener() {
        binding.toolBar.ivBack.setOnClickListener(this)
        binding.toolBar.icHome.setOnClickListener(this)
        binding.bottomBar.mbLanguage.setOnClickListener(this)
        binding.bottomBar.mbFAQs.setOnClickListener(this)
    }


    override fun onItemClick(view: View, `object`: BaseModel) {}

    private fun getIntentt(){
        if (intent.hasExtra(Constants.INTENT_KEY_DATA)) {
            name = intent.getStringExtra(Constants.INTENT_KEY_DATA)!!
            when (name) {
                "red" -> {
                    val drawable = ContextCompat.getDrawable(this, R.drawable.up_down_racket)
                    binding.ivRacket.setImageDrawable(drawable)
                }

                "mixed" -> {
                    val drawable = ContextCompat.getDrawable(this, R.drawable.up_down_racket_mixed)
                    binding.ivRacket.setImageDrawable(drawable)
                }

                "blue" -> {
                    val drawable = ContextCompat.getDrawable(this, R.drawable.up_down_racket_blue)
                    binding.ivRacket.setImageDrawable(drawable)
                }

                "grey" -> {
                    val drawable = ContextCompat.getDrawable(this, R.drawable.up_down_grey_racket)
                    binding.ivRacket.setImageDrawable(drawable)
                }
            }
        }
    }

    override fun onClick(view: View?) {
        when (view?.id) {
            R.id.ivBack -> {
                finish()
            }

            R.id.icHome -> {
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

            R.id.txtHelp -> {
                val intent = Intent(this, FAQActivity::class.java)
                switchActivity(intent)

            }
        }
    }
}
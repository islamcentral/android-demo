package com.goraqt.ui.activities.balls

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.view.View
import androidx.core.content.ContextCompat
import androidx.databinding.DataBindingUtil
import com.goraqt.R
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivityBallsCongratulationBinding
import com.goraqt.ui.activities.FAQActivity
import com.goraqt.ui.activities.MainActivity
import com.goraqt.ui.activities.OrderActivity
import com.goraqt.ui.activities.SelectLanguageActivity
import com.goraqt.ui.activities.checkout.ConfirmOrderActivity
import com.goraqt.utils.Constants
import com.goraqt.utils.DateTimeUtils


class BallCongratulationActivity : BaseActivity() {

    lateinit var binding: ActivityBallsCongratulationBinding
    var position = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_balls_congratulation)
        init()
    }

    private fun init() {
        binding.toolBar.ivCart.visibility = View.VISIBLE
        if(intent.hasExtra(Constants.INTENT_KEY_DATA)){
            position = intent.getIntExtra(Constants.INTENT_KEY_DATA,0)
        }
        setData(position)
        setupClickListener()
        Handler().postDelayed({
            val intent = Intent(this,  OrderActivity::class.java)
            intent.putExtra(Constants.INTENT_KEY_DATA,operations[3])
            switchActivity(intent)
        }, 3000)

        setDateTime()

    }

    private fun setDateTime(){
        binding.toolBar.txtDate.text = DateTimeUtils.getFormattedDateTime()
    }
    private fun setData(position: Int) {
        when (position) {
            0 -> {
                binding.ivRacket.background  = ContextCompat.getDrawable(this,R.drawable.ball_box)
                binding.ivBAll.background  = ContextCompat.getDrawable(this,R.drawable.ball_image)

            }
            1 -> {
                binding.ivRacket.background  = ContextCompat.getDrawable(this,R.drawable.grandprixball_can_2)
                binding.ivBAll.background  = ContextCompat.getDrawable(this,R.drawable.grandprix_ball_7)

            }
            2 -> {
                binding.ivRacket.background  = ContextCompat.getDrawable(this,R.drawable.atpchampionshipball_can_4)
                binding.ivBAll.background  = ContextCompat.getDrawable(this,R.drawable.atpchampionship_ball_2)

            }
            3 -> {
                binding.ivRacket.background  = ContextCompat.getDrawable(this,R.drawable.dunlop_balls_stage1)
                binding.ivBAll.background  = ContextCompat.getDrawable(this,R.drawable.dunlop_balls_stage1_ball_1)

            }
            4 -> {
                binding.ivRacket.background  = ContextCompat.getDrawable(this,R.drawable.dunlop_balls_stage2_can_2)
                binding.ivBAll.background  = ContextCompat.getDrawable(this,R.drawable.dunlop_balls_stage2_ball_2)

            }
        }

    }

    private fun setupClickListener() {
        binding.toolBar.ivBack.setOnClickListener(this)
        binding.toolBar.icHome.setOnClickListener(this)
        binding.bottomBar.mbLanguage.setOnClickListener(this)
        binding.bottomBar.mbFAQs.setOnClickListener(this)
        binding.constraint.setOnClickListener(this)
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
            /*R.id.constraint -> {
                val intent = Intent(this,  OrderActivity::class.java)
                intent.putExtra(Constants.INTENT_KEY_DATA,operations[3])
                switchActivity(intent)
            }*/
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
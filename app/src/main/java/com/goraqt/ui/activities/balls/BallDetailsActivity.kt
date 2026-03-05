package com.goraqt.ui.activities.balls

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import androidx.databinding.DataBindingUtil
import com.goraqt.R
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivityBallsDetailsBinding
import com.goraqt.ui.activities.FAQActivity
import com.goraqt.ui.activities.MainActivity
import com.goraqt.ui.activities.SelectLanguageActivity
import com.goraqt.ui.activities.checkout.ConfirmOrderActivity
import com.goraqt.utils.Constants
import com.goraqt.utils.DateTimeUtils
import pl.droidsonroids.gif.GifDrawable


class BallDetailsActivity : BaseActivity() {

    lateinit var binding: ActivityBallsDetailsBinding
    var hour = 0
    var position = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_balls_details
        )
        init()
    }

    private fun init() {
        binding.toolBar.ivCart.visibility = View.VISIBLE
        if(intent.hasExtra(Constants.INTENT_KEY_DATA)){
            position = intent.getIntExtra(Constants.INTENT_KEY_DATA,0)
        }
        setData(position)
        setupClickListener()
        val gifDrawableCount = binding.ivBuy.drawable as GifDrawable
        gifDrawableCount.stop()
        gifDrawableCount.addAnimationListener {
            binding.ivBuy.visibility = View.INVISIBLE
            binding.txtBuy.visibility = View.INVISIBLE
            binding.llHour.visibility = View.VISIBLE
            binding.mbCheckout.visibility = View.VISIBLE
            binding.mbContinue.visibility = View.VISIBLE
        }
        binding.ivBuy.setOnClickListener {
            val gifDrawableCount = binding.ivBuy.drawable as GifDrawable
            gifDrawableCount.loopCount = 1
            gifDrawableCount.setSpeed(2.0f)
            gifDrawableCount.start()
        }
        setDateTime()

    }

    private fun setDateTime(){
        binding.toolBar.txtDate.text = DateTimeUtils.getFormattedDateTime()
    }

    private fun setData(position: Int) {
        when (position) {
            0 -> {
               binding.ivRacket.background  =ContextCompat.getDrawable(this,R.drawable.ball_box)
               binding.ivBAll.background  =ContextCompat.getDrawable(this,R.drawable.ball_image)
                binding.txtBall.text = "ATP Tour"
                binding.txtDescription.text = "The Official ball of the ATP Tour. This super-premium ball features HD Pro Cloth and HD Pro Core for ultimate consistency and performance. This is also the official ball used at the season-ending ATP NextGen Finals and Nitto ATP Finals."
                binding.chb.text = "ATP Extra Duty"
                binding.chb1.text = "ATP Regular Duty"
            }
            1 -> {
                binding.ivRacket.background  =ContextCompat.getDrawable(this,R.drawable.grandprixball_can_2)
                binding.ivBAll.background  =ContextCompat.getDrawable(this,R.drawable.grandprix_ball_7)
                binding.txtBall.text = "Grand Prix"
                binding.txtDescription.text = "Its consistent, durable construction makes this mid range ball ideal for tournament and club play on all surfaces."
                binding.chb.text = "GP Extra Duty"
                binding.chb1.text = "GP Regular Duty"
            }
            2 -> {
                binding.ivRacket.background  =ContextCompat.getDrawable(this,R.drawable.atpchampionshipball_can_4)
                binding.ivBAll.background  =ContextCompat.getDrawable(this,R.drawable.atpchampionship_ball_2)
                binding.txtBall.text = "ATP Championship"
                binding.txtDescription.text = "Officially endorsed by the ATP Tour, this championship ball is ideal for club and recreational players. The Max Core and Durafelt HD Cloth make this ball durable and suitable for play on all court surfaces."
                binding.chb.text = "ATP Champ Extra Duty"
                binding.chb1.text = "ATP Champ Regular Duty"
            }
            3 -> {
                binding.ivRacket.background  =ContextCompat.getDrawable(this,R.drawable.dunlop_balls_stage1)
                binding.ivBAll.background  =ContextCompat.getDrawable(this,R.drawable.dunlop_balls_stage1_ball_1)
                binding.txtBall.text = "Stage 1 Green"
                binding.txtDescription.text = "The perfect transition ball. With an internal pressure 25% lower than a standard tennis ball, developing players can hit harder shots while still controlling the ball."
                binding.chb.text = "N/A"
                binding.chb1.text = "N/A"
            }
            4 -> {
                binding.ivRacket.background  =ContextCompat.getDrawable(this,R.drawable.dunlop_balls_stage2_can_2)
                binding.ivBAll.background  =ContextCompat.getDrawable(this,R.drawable.dunlop_balls_stage2_ball_2)
                binding.txtBall.text = "Stage 2 Orange"
                binding.txtDescription.text = "A great ball for beginners. With an internal pressure 50% lower than a standard tennis ball, developing players can hit even harder shots while still controlling the ball."
                binding.chb.text = "N/A"
                binding.chb1.text = "N/A"
            }
        }

    }


    private fun setupClickListener() {
        binding.toolBar.ivBack.setOnClickListener(this)
        binding.toolBar.icHome.setOnClickListener(this)
        binding.ivBuy.setOnClickListener(this)
        binding.mbCheckout.setOnClickListener(this)
        binding.bottomBar.mbLanguage.setOnClickListener(this)
        binding.bottomBar.mbFAQs.setOnClickListener(this)
        binding.mbContinue.setOnClickListener(this)
        binding.toolBar.ivCart.visibility =View.VISIBLE
        binding.toolBar.ivCart.setOnClickListener(this)
        binding.ivArrowRight.setOnClickListener(this)
        binding.ivArrowLeft.setOnClickListener(this)
        binding.btnMinus.setOnClickListener {
            if (hour > 0) {
                hour--
                binding.tvHour.text = "$hour "
            }
        }

        binding.btnPlus.setOnClickListener {
            hour++
            binding.tvHour.text = "$hour "
        }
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

            R.id.ivBuy -> {


            }
            R.id.mbContinue -> {
                val intent = Intent(this, BallAnimationActivity::class.java)
                intent.putExtra(Constants.INTENT_KEY_DATA,position)
                switchActivity(intent)
            }
            R.id.mbAddCart -> {
                val intent = Intent(this, BallAnimationActivity::class.java)
                intent.putExtra(Constants.INTENT_KEY_DATA,position)
                switchActivity(intent)
            }
            R.id.mbCheckout -> {
                val intent = Intent(this, BallAnimationActivity::class.java)
                intent.putExtra(Constants.INTENT_KEY_DATA,position)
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
            R.id.ivArrowLeft -> {
                when (position) {
                    0 -> {
                        val intent = Intent(this,  BallDetailsActivity::class.java)
                        intent.putExtra(Constants.INTENT_KEY_DATA,1)
                        switchActivity(intent)
                    }
                    1 -> {
                        val intent = Intent(this,  BallDetailsActivity::class.java)
                        intent.putExtra(Constants.INTENT_KEY_DATA,2)
                        switchActivity(intent)
                    }
                    2 -> {
                        val intent = Intent(this,  BallDetailsActivity::class.java)
                        intent.putExtra(Constants.INTENT_KEY_DATA,3)
                        switchActivity(intent)
                    }
                    3 -> {
                        val intent = Intent(this,  BallDetailsActivity::class.java)
                        intent.putExtra(Constants.INTENT_KEY_DATA,4)
                        switchActivity(intent)
                    }
                    4 -> {
                        val intent = Intent(this,  BallDetailsActivity::class.java)
                        intent.putExtra(Constants.INTENT_KEY_DATA,0)
                        switchActivity(intent)
                    }
                }
            }
            R.id.ivArrowRight -> {
                when (position) {
                    0 -> {
                        val intent = Intent(this,  BallDetailsActivity::class.java)
                        intent.putExtra(Constants.INTENT_KEY_DATA,4)
                        switchActivity(intent)
                    }
                    1 -> {
                        val intent = Intent(this,  BallDetailsActivity::class.java)
                        intent.putExtra(Constants.INTENT_KEY_DATA,0)
                        switchActivity(intent)
                    }
                    2 -> {
                        val intent = Intent(this,  BallDetailsActivity::class.java)
                        intent.putExtra(Constants.INTENT_KEY_DATA,1)
                        switchActivity(intent)
                    }
                    3 -> {
                        val intent = Intent(this,  BallDetailsActivity::class.java)
                        intent.putExtra(Constants.INTENT_KEY_DATA,2)
                        switchActivity(intent)
                    }
                    4 -> {
                        val intent = Intent(this,  BallDetailsActivity::class.java)
                        intent.putExtra(Constants.INTENT_KEY_DATA,3)
                        switchActivity(intent)
                    }
                }
            }
        }
    }

}
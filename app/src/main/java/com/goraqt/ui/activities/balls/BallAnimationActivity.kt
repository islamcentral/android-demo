package com.goraqt.ui.activities.balls

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.TextView
import androidx.databinding.DataBindingUtil
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.goraqt.R
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivityBallsAnimationBinding
import com.goraqt.ui.activities.FAQActivity
import com.goraqt.ui.activities.MainActivity
import com.goraqt.ui.activities.SelectLanguageActivity
import com.goraqt.ui.activities.rackets.ConfirmReviewOrderActivity
import com.goraqt.utils.Constants
import com.goraqt.utils.DateTimeUtils
import pl.droidsonroids.gif.GifDrawable


class BallAnimationActivity : BaseActivity() {

    lateinit var binding: ActivityBallsAnimationBinding
    var position = 0


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_balls_animation
        )
        init()
    }

    private fun init() {
        binding.toolBar.ivCart.visibility = View.VISIBLE
        if(intent.hasExtra(Constants.INTENT_KEY_DATA)){
            position = intent.getIntExtra(Constants.INTENT_KEY_DATA,0)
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
        binding.bottomBar.mbLanguage.setOnClickListener(this)
        binding.bottomBar.mbFAQs.setOnClickListener(this)
        binding.constraint.setOnClickListener(this)
        binding.toolBar.ivCart.visibility =View.VISIBLE
        val gifDrawableCount = binding.ivCounter.drawable as GifDrawable
        gifDrawableCount.setSpeed(2.0f)
        gifDrawableCount.addAnimationListener {
            binding.ivCounter.visibility = View.GONE
            showDiscountDialog(this@BallAnimationActivity)
        }
        binding.toolBar.ivCart.setOnClickListener(this)
        val gifDrawable1 = binding.ivBall1.drawable as GifDrawable
        gifDrawable1.stop() // Stop GIF initially
        binding.ivBall1.setOnClickListener {
            gifDrawable1.loopCount = 1 // Play only once
            gifDrawable1.setSpeed(1.5f) // Play only once
            gifDrawable1.start()
        }
        gifDrawable1.addAnimationListener {
            binding.ivBall1.visibility = View.GONE
        }
        val gifDrawable2 = binding.ivBall2.drawable as GifDrawable
        gifDrawable2.stop() // Stop GIF initially
        binding.ivBall2.setOnClickListener {
            gifDrawable2.loopCount = 1 // Play only once
            gifDrawable2.setSpeed(1.5f) // Play only once
            gifDrawable2.start()
        }
        gifDrawable2.addAnimationListener {
            binding.ivBall2.visibility = View.GONE
        }
        val gifDrawable3 = binding.ivBall3.drawable as GifDrawable
        gifDrawable3.stop() // Stop GIF initially
        binding.ivBall3.setOnClickListener {
            gifDrawable3.loopCount = 1 // Play only once
            gifDrawable3.setSpeed(1.5f) // Play only once
            gifDrawable3.start()
        }
        gifDrawable3.addAnimationListener {
            binding.ivBall3.visibility = View.GONE
        }
        val gifDrawable4 = binding.ivBall4.drawable as GifDrawable
        gifDrawable4.stop() // Stop GIF initially
        binding.ivBall4.setOnClickListener {
            gifDrawable4.loopCount = 1 // Play only once
            gifDrawable4.setSpeed(1.5f) // Play only once
            gifDrawable4.start()
        }
        gifDrawable4.addAnimationListener {
            binding.ivBall4.visibility = View.GONE
        }

        val gifDrawable5 = binding.ivBall5.drawable as GifDrawable
        gifDrawable5.stop() // Stop GIF initially
        binding.ivBall5.setOnClickListener {
            gifDrawable5.loopCount = 1 // Play only once
            gifDrawable5.setSpeed(1.5f) // Play only once
            gifDrawable5.start()
        }
        gifDrawable5.addAnimationListener {
            binding.ivBall5.visibility = View.GONE
        }

        val gifDrawable6 = binding.ivBall6.drawable as GifDrawable
        gifDrawable6.stop() // Stop GIF initially
        binding.ivBall6.setOnClickListener {
            gifDrawable6.loopCount = 1 // Play only once
            gifDrawable6.setSpeed(1.5f) // Play only once
            gifDrawable6.start()
        }
        gifDrawable6.addAnimationListener {
            binding.ivBall6.visibility = View.GONE
        }

        val gifDrawable7 = binding.ivBall7.drawable as GifDrawable
        gifDrawable7.stop() // Stop GIF initially
        binding.ivBall7.setOnClickListener {
            gifDrawable7.loopCount = 1 // Play only once
            gifDrawable7.setSpeed(1.5f) // Play only once
            gifDrawable7.start()
        }
        gifDrawable7.addAnimationListener {
            binding.ivBall7.visibility = View.GONE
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

           /* R.id.constraint -> {
                val intent = Intent(this, BallCongratulationActivity::class.java)
                intent.putExtra(Constants.INTENT_KEY_DATA,position)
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
                val intent = Intent(this, ConfirmReviewOrderActivity::class.java)
                startActivity(intent)
            }
        }
    }

    fun showDiscountDialog(context: Context) {
        val dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_discount, null)
        val dialog = MaterialAlertDialogBuilder(context)
            .setView(dialogView)
            .setCancelable(false)
            .create()

        // Apply the animation to the dialog window
        dialog.window?.attributes?.windowAnimations = R.style.DialogAnimation

        dialogView.findViewById<TextView>(R.id.btnOkay).setOnClickListener {
            dialog.dismiss()
            val intent = Intent(context, BallCongratulationActivity::class.java)
            intent.putExtra(Constants.INTENT_KEY_DATA, position)
            context.startActivity(intent)
        }

        dialog.show()
    }
}
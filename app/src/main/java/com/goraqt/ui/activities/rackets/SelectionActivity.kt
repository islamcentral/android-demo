package com.goraqt.ui.activities.rackets

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.databinding.DataBindingUtil
import com.goraqt.R
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivitySelectionBinding
import com.goraqt.ui.activities.FAQActivity
import com.goraqt.ui.activities.MainActivity
import com.goraqt.utils.Constants
import com.goraqt.utils.DateTimeUtils


class SelectionActivity : BaseActivity() {

    lateinit var binding: ActivitySelectionBinding
    var name = ""


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_selection
        )

        init()
    }

    private fun init() {
        binding.toolBar.ivCart.visibility = View.VISIBLE
        setupClickListener()
        getIntentt()
        setDateTime()

    }

    private fun setDateTime(){
        binding.toolBar.txtDate.text = DateTimeUtils.getFormattedDateTime()
    }
    private fun getIntentt(){
        if (intent.hasExtra(Constants.INTENT_KEY_DATA)) {
            name = intent.getStringExtra(Constants.INTENT_KEY_DATA)!!
            when (name) {
                "ability level" -> {
                    binding.mbGame.visibility = View.VISIBLE
                    binding.mbPlayer.visibility = View.VISIBLE
                }

                "characteristics" -> {
                    binding.mbGame.visibility = View.GONE
                    binding.mbPlayer.visibility = View.GONE

                    binding.mbFeel.visibility = View.VISIBLE
                    binding.mbSpin.visibility = View.VISIBLE
                    binding.txtDescription.text = "Which characteristics do you most want in a racquet?"
                }

            }
        }
    }


    private fun setupClickListener() {
        binding.toolBar.ivBack.setOnClickListener(this)
        binding.toolBar.icHome.setOnClickListener(this)
//        binding.mbPower.setOnClickListener(this)
//        binding.mbSpin.setOnClickListener(this)
//        binding.mbControl.setOnClickListener(this)
//        binding.mbComfort.setOnClickListener(this)
        binding.mbGame.setOnClickListener(this)
        binding.mbPlayer.setOnClickListener(this)
        binding.mbFeel.setOnClickListener(this)
        binding.mbSpin.setOnClickListener(this)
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
            R.id.ivCart -> {
                val intent = Intent(this, ConfirmReviewOrderActivity::class.java)
                startActivity(intent)
            }
/*
            R.id.mbComfort -> {
                val intent = Intent(this, SelectaDateTimeFixActivity::class.java)
                intent.putExtra(Constants.INTENT_KEY_DATA,3)
                switchActivity(intent)
            }

            R.id.mbControl -> {
                val intent = Intent(this, SelectaDateTimeFixActivity::class.java)
                intent.putExtra(Constants.INTENT_KEY_DATA,0)
                switchActivity(intent)

            }*/

          /*  R.id.mbTwo -> {
                binding.consSelection.visibility = View.GONE
                binding.consFitnessLevel.visibility = View.VISIBLE
            }

            R.id.mbTwoPlus -> {
                binding.consSelection.visibility = View.GONE
                binding.consAbility.visibility = View.VISIBLE
            }

            R.id.mbTreadmil -> {
                binding.consFitnessLevel.visibility = View.GONE
                binding.consRacquet.visibility = View.VISIBLE
            }

            R.id.mbWorkout -> {
                binding.consFitnessLevel.visibility = View.GONE
                binding.consRacquet.visibility = View.VISIBLE
            }

            R.id.mbFriendly -> {
                switchActivity(Intent(this, SelectaDateTimeActivity::class.java).apply {
                })
            }*/

//            R.id.mbPower -> {
//                val intent = Intent(this, SelectaDateTimeFixActivity::class.java)
//                intent.putExtra(Constants.INTENT_KEY_DATA,2)
//                switchActivity(intent)
//
//            }

            R.id.mbGame -> {

                val intent = Intent(this, RacketSelectCharacteristicsActivity::class.java)
                intent.putExtra(Constants.INTENT_KEY_DATA,"red")
                switchActivity(intent)
//                binding.consAbility.visibility = View.GONE
//                binding.consRacquet.visibility = View.VISIBLE
            }

            R.id.mbPlayer -> {

                val intent = Intent(this, SelectionActivity::class.java)
                intent.putExtra(Constants.INTENT_KEY_DATA,"characteristics")
                switchActivity(intent)
//                binding.consAbility.visibility = View.GONE
//                binding.consCharacteristics.visibility = View.VISIBLE
            }

            R.id.mbFeel -> {

                val intent = Intent(this, RacketDetailsActivity::class.java)
                intent.putExtra(Constants.INTENT_KEY_DATA,"grey")
                switchActivity(intent)
            }

            R.id.mbSpin -> {

                val intent = Intent(this, RacketDetailsActivity::class.java)
                intent.putExtra(Constants.INTENT_KEY_DATA,"blue")
                switchActivity(intent)
            }
        }
    }

}

package com.goraqt.ui.activities.rackets

import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import androidx.databinding.DataBindingUtil
import com.goraqt.R
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivitySelectaFixDateTimeBinding
import com.goraqt.utils.Constants

class SelectaDateTimeFixActivity : BaseActivity() {

    lateinit var binding: ActivitySelectaFixDateTimeBinding
    private var option: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_selecta_fix_date_time
        )

        init()
    }

    private fun init() {
        if (intent.hasExtra(Constants.INTENT_KEY_DATA)) {
            option = intent.getIntExtra(Constants.INTENT_KEY_DATA, 0)
        }
        when (option) {
            0 -> {
                binding.constraint.background =
                    ContextCompat.getDrawable(this, R.drawable.racket_option_1)
            }

            1 -> {
                binding.constraint.background =
                    ContextCompat.getDrawable(this, R.drawable.racket_option_2)
            }

            2 -> {
                binding.constraint.background =
                    ContextCompat.getDrawable(this, R.drawable.racket_option_3)
            }

            3 -> {
                binding.constraint.background =
                    ContextCompat.getDrawable(this, R.drawable.racket_option_4)
            }
        }
        binding.constraint.setOnClickListener(this)
    }

    override fun onClick(view: View?) {
        super.onClick(view)
        when (view?.id) {
            R.id.constraint -> {
                onBackPressed()

            }

        }


    }
}
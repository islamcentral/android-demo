package com.goraqt.ui.activities

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import com.goraqt.R
import com.goraqt.base.BaseActivity


class SplashActivity : BaseActivity() {

    internal var DELAY_TIME = 3000L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)
        whiteStatusBar()
        Handler(Looper.getMainLooper()).postDelayed({
            openNextScreen()
        }, DELAY_TIME)


    }


    private fun openNextScreen() {
        switchActivity(Intent(this, WelcomeActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
        })

    }
}
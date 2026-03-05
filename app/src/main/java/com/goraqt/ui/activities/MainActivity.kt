package com.goraqt.ui.activities

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.View
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.databinding.DataBindingUtil
import com.goraqt.R
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivityMainBinding
import com.goraqt.ui.activities.rackets.ConfirmReviewOrderActivity
import com.goraqt.utils.Constants
import com.goraqt.utils.DateTimeUtils
import com.house.djtennisracketmachinesdk.services.USBMonitorService


class MainActivity : BaseActivity() {
    lateinit var binding: ActivityMainBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_main
        )
        init()
    }

    private fun init() {
        setupClickListener()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            checkAndRequestCameraPermission()
        }
        binding.toolBar.ivBack.visibility =View.VISIBLE
        binding.toolBar.ivCart.visibility =View.VISIBLE
        val usbServiceIntent = Intent(this@MainActivity, USBMonitorService::class.java)
        startService(usbServiceIntent)
        setDateTime()

    }

    private fun setDateTime(){
        binding.toolBar.txtDate.text = DateTimeUtils.getFormattedDateTime()
    }

    private fun setupClickListener() {
        binding.mbRent.setOnClickListener(this)
        binding.mbScan.setOnClickListener(this)
        binding.mbPick.setOnClickListener(this)
        binding.bottomBar.mbLanguage.setOnClickListener(this)
        binding.bottomBar.mbFAQs.setOnClickListener(this)
        binding.bottomBar.ivQr.setOnClickListener(this)
        binding.bottomBar.txtHelp.setOnClickListener(this)
        binding.toolBar.ivCart.setOnClickListener(this)
        binding.toolBar.ivBack.setOnClickListener(this)

    }


    override fun onClick(view: View?) {
        when (view?.id) {
            R.id.ivBack-> {
                finish()
            }
            R.id.mbRent -> {
                val intent = Intent(this, EquipmentActivity::class.java)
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

            R.id.mbScan -> {
                val intent = Intent(this, SelectOptionActivity::class.java)
                switchActivity(intent)
            }

            R.id.ivCart -> {
                val intent = Intent(this, ConfirmReviewOrderActivity::class.java)
                startActivity(intent)
            }
            R.id.mbPick -> {
                val intent = Intent(this, KioskMachineActivity::class.java)
                intent.putExtra(Constants.INTENT_KEY_DATA, operations[0])
                switchActivity(intent)
            }

        }
    }

    private fun checkAndRequestCameraPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
            != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.CAMERA),
                Constants.PERMISSIONS_REQUEST_CAMERA_IMAGE
            )
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == Constants.PERMISSIONS_REQUEST_CAMERA_IMAGE) {
//            if ((grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED)) {
//
//            } else {
//
//            }
        }
    }

}
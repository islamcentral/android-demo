package com.goraqt.ui.activities

import android.hardware.camera2.CameraManager
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.databinding.DataBindingUtil
import com.budiyev.android.codescanner.AutoFocusMode
import com.budiyev.android.codescanner.CodeScanner
import com.budiyev.android.codescanner.DecodeCallback
import com.budiyev.android.codescanner.ErrorCallback
import com.budiyev.android.codescanner.ScanMode
import com.goraqt.R
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivityQrscanBinding
import com.goraqt.utils.Utils
import com.house.djtennisracketmachinesdk.bean.LowerComputerInfo
import com.house.djtennisracketmachinesdk.bean.OperationResultBean
import com.house.djtennisracketmachinesdk.bll.MachineManager
import com.house.djtennisracketmachinesdk.bll.MachineManager.OnMachineOperationResultListener


class QRScanActivity : BaseActivity() {

    lateinit var binding: ActivityQrscanBinding
    private lateinit var codeScanner: CodeScanner
    private val selectedChannel = 2
    private var mainListener: OnMachineOperationResultListener? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_qrscan
        )
        setupListeners()
       init()
    }


    private fun init(){
        codeScanner = CodeScanner(this, binding.scannerView)
        // Parameters (default values)
        val cameraManager = getSystemService(CAMERA_SERVICE) as CameraManager
            val cameraId = cameraManager.cameraIdList[0]
        codeScanner.camera =  CodeScanner.CAMERA_BACK
        codeScanner.formats = CodeScanner.ALL_FORMATS // list of type BarcodeFormat,
        // ex. listOf(BarcodeFormat.QR_CODE)
        codeScanner.autoFocusMode = AutoFocusMode.SAFE // or CONTINUOUS
        codeScanner.scanMode = ScanMode.CONTINUOUS // or CONTINUOUS or PREVIEW
        codeScanner.isAutoFocusEnabled = true // Whether to enable auto focus or not
        codeScanner.isFlashEnabled = false // Whether to enable flash or not
        // Callbacks
        codeScanner.decodeCallback = DecodeCallback {
            runOnUiThread {
                Toast.makeText(this, "Scan result: ${it.text}", Toast.LENGTH_LONG).show()
                MachineManager.getInstance().rentalRacketOperations(selectedChannel)
            }
        }
        codeScanner.errorCallback = ErrorCallback { // or ErrorCallback.SUPPRESS
            runOnUiThread {
                Toast.makeText(this, "Camera initialization error: ${it.message}",
                    Toast.LENGTH_LONG).show()
            }
        }

        binding.scannerView.setOnClickListener {
            codeScanner.startPreview()
        }

    }


    override fun onClick(view: View?) {
        when (view?.id) {
            R.id.ivBack -> {
                onBackPressed()
            }
        }
    }

    override fun onResume() {
        super.onResume()
        codeScanner.startPreview()
        MachineManager.getInstance().setMachineOperationResultListener(mainListener)
    }

    override fun onPause() {
        codeScanner.releaseResources()

        MachineManager.getInstance().setListener(null)
        super.onPause()
    }

    private fun setupListeners() {
        mainListener = object : OnMachineOperationResultListener {
            override fun onOperationResult(operationResultBean: OperationResultBean) {
                Log.d("Check", operationResultBean.operationType.name)
                Log.d("Check", operationResultBean.errorType.name)
                Log.d("Check", operationResultBean.processStatus.name)
                Utils.toast(operationResultBean.operationType.name, this@QRScanActivity)
                Utils.toast(operationResultBean.errorType.name, this@QRScanActivity)
                Utils.toast(operationResultBean.processStatus.name, this@QRScanActivity)
            }

            override fun onHeartBeatReceiving(data: LowerComputerInfo) {
                val logMessage =
                    "onHeartBeatReceiving Received: " + data.version + " | " + data.number
                Log.d("Check", logMessage)
                Utils.toast(logMessage, this@QRScanActivity)
            }
        }

        MachineManager.getInstance().setMachineOperationResultListener(mainListener)
    }
}
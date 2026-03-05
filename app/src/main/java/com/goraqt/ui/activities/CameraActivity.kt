package com.goraqt.ui.activities

import android.Manifest
import android.app.AlertDialog
import android.content.DialogInterface
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.ImageFormat
import android.hardware.camera2.CameraAccessException
import android.hardware.camera2.CameraCaptureSession
import android.hardware.camera2.CameraCharacteristics
import android.hardware.camera2.CameraDevice
import android.hardware.camera2.CameraManager
import android.media.Image
import android.media.ImageReader
import android.media.ImageReader.OnImageAvailableListener
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.util.Size
import android.view.Surface
import android.view.SurfaceHolder
import android.view.View
import android.widget.ImageView
import android.widget.Toast
import androidx.core.app.ActivityCompat
import androidx.databinding.DataBindingUtil
import com.goraqt.R
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivityCameraBinding
import com.goraqt.utils.ImageUtils
import java.util.Arrays


class CameraActivity : BaseActivity(), SurfaceHolder.Callback {
    lateinit var binding: ActivityCameraBinding
    private var cameraDevice: CameraDevice? = null
    private var surfaceHolder: SurfaceHolder? = null
    private var imageReader: ImageReader? = null
    private
    val MAX_IMAGES: Int = 1
    private var previewSize: Size? = null // Add preview size field
    private var savedImage: Bitmap? = null
    private val hasImageBeenTaken = false
    private val handler = Handler(Looper.getMainLooper())
    private val imageLock = Any()
    private val startedTimer = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_camera
        )
       init()
    }


    private fun init(){
        // Initialize SurfaceView
        surfaceHolder = binding.surfaceCameraView.getHolder()
        surfaceHolder!!.addCallback(this)
        // Initialize view image button
        binding.viewImageButton.setEnabled(false)
        setupClickListener()
    }


    private fun setupClickListener(){
        binding.viewImageButton.setOnClickListener(View.OnClickListener { v: View? -> showSavedImage() })
    }




    override fun onClick(view: View?) {
        when (view?.id) {
            R.id.ivBack -> {
                onBackPressed()
            }
        }
    }

    private fun setupCamera() {
        val cameraManager = getSystemService(CAMERA_SERVICE) as CameraManager
        try {
            val cameraId = cameraManager.cameraIdList[0]

            // Get camera characteristics
            val characteristics = cameraManager.getCameraCharacteristics(cameraId)

            // Get supported preview sizes
            val map = characteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)
            if (map != null) {
                // Get list of supported preview sizes
                val sizes = map.getOutputSizes(ImageFormat.YUV_420_888)

                // Choose an appropriate preview size (here we simply select the first supported size)
                if (sizes.size > 0) {
                    previewSize = sizes[0]
                    // Print supported sizes for debugging
                    for (size in sizes) {
                        Log.d("【setupCamera】", "Supported size: " + size.width + "x" + size.height)
                    }

                    // Create ImageReader with the selected size
                    imageReader = ImageReader.newInstance(
                        previewSize!!.width,
                        previewSize!!.height,
                        ImageFormat.YUV_420_888,
                        MAX_IMAGES
                    )

                    imageReader!!.setOnImageAvailableListener(OnImageAvailableListener { reader ->
                        val image = reader.acquireLatestImage()
                        if (image != null) {
                            // Verify image size
                            Log.d(
                                "【setupCamera】",
                                "Received image size: " + image.width + "x" + image.height
                            )
                            // Call ai analysis function here
                            analyzeFace(image)
                            image.close()
                        }
                    }, null)

                    // Continue opening the camera
                    openCamera()
                }
            }
        } catch (e: CameraAccessException) {
            Log.e("【setupCamera】", "Failed to access camera", e)
        }
    }

    private fun openCamera() {
        val cameraManager = getSystemService(CAMERA_SERVICE) as CameraManager

        try {
            // Get camera ID, assuming using rear camera (can select other camera IDs as needed)
            val cameraId =
                cameraManager.cameraIdList[0] // Here you can choose a different camera ID

            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED
            ) {
                // Handle permission request
                return
            }

            cameraManager.openCamera(cameraId, object : CameraDevice.StateCallback() {
                override fun onOpened(camera: CameraDevice) {
                    cameraDevice = camera
                    startCameraPreview()
                }

                override fun onDisconnected(camera: CameraDevice) {
                    camera.close()
                }

                override fun onError(camera: CameraDevice, error: Int) {
                    camera.close()
                    cameraDevice = null
                }
            }, null)
        } catch (e: CameraAccessException) {
            Log.e("【openCamera】", "Failed to open camera", e)
        }
    }

    // ai analysis function
    private fun analyzeFace(image: Image) {
        // Convert YUV image to Bitmap
        val bitmap: Bitmap = ImageUtils.imageToRGB(image)

        if (bitmap != null) {
            // Save the Bitmap for later display
            savedImage = bitmap
            // Enable view button
            binding.viewImageButton.isEnabled = true
            // Update UI on the main thread
            handler.post {}
        }
    }

    private fun showSavedImage() {
        if (savedImage != null) {
            val builder = AlertDialog.Builder(this)
            val imageView = ImageView(this)
            imageView.setImageBitmap(savedImage)

            builder.setView(imageView)
                .setTitle("Captured Image")
                .setPositiveButton(
                    "Close"
                ) { dialog: DialogInterface, id: Int -> dialog.dismiss() }

            val dialog = builder.create()
            dialog.show()
        }
    }

    private fun startCameraPreview() {
        try {
            val previewSurface = surfaceHolder!!.surface
            val readerSurface = imageReader!!.surface

            val captureRequest =
                cameraDevice!!.createCaptureRequest(CameraDevice.TEMPLATE_PREVIEW)
            captureRequest.addTarget(previewSurface) // Add preview Surface
            captureRequest.addTarget(readerSurface) // Add ImageReader Surface

            // Create CaptureSession with both Surfaces
            cameraDevice!!.createCaptureSession(
                Arrays.asList<Surface>(previewSurface, readerSurface),
                object : CameraCaptureSession.StateCallback() {
                    override fun onConfigured(session: CameraCaptureSession) {
                        try {
                            session.setRepeatingRequest(
                                captureRequest.build(), null, null
                            )
                        } catch (e: CameraAccessException) {
                            e.printStackTrace()
                        }
                    }

                    override fun onConfigureFailed(session: CameraCaptureSession) {
                        Toast.makeText(
                            this@CameraActivity,
                            "Failed to configure camera.",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }, null
            )
        } catch (e: CameraAccessException) {
            e.printStackTrace()
        }
    }


    override fun onPause() {
        super.onPause()
        if (cameraDevice != null) {
            cameraDevice!!.close()
            cameraDevice = null
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        if (savedImage != null) {
            savedImage!!.recycle()
            savedImage = null
        }
    }

    override fun surfaceCreated(holder: SurfaceHolder) {

    }

    override fun surfaceChanged(holder: SurfaceHolder, format: Int, width: Int, height: Int) {

    }

    override fun surfaceDestroyed(holder: SurfaceHolder) {
        if (cameraDevice != null) {
            cameraDevice!!.close()
            cameraDevice = null
        }
    }
}
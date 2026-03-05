package com.goraqt.base

import android.Manifest
import android.app.Activity
import android.app.Dialog
import android.content.ContentResolver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.Matrix
import android.graphics.Typeface
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.preference.PreferenceManager
import android.provider.MediaStore
import android.text.Editable
import android.text.TextUtils
import android.text.TextWatcher
import android.util.Log
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.viewpager.widget.ViewPager
import com.bumptech.glide.Glide
import com.google.android.material.tabs.TabLayout
import com.goraqt.R
import com.goraqt.interfaces.IDialog
import com.goraqt.models.utils.MediaType
import com.goraqt.models.utils.UploadImage
import com.goraqt.myviewmodel.BaseViewModel
import com.goraqt.ui.activities.GalleryImagePreviewActivity
import com.goraqt.utils.Constants
import com.goraqt.utils.ExifUtil
import com.goraqt.utils.Utils
import java.io.File
import java.io.FileOutputStream


open class BaseFragment : Fragment(), TextWatcher,
    TabLayout.BaseOnTabSelectedListener<TabLayout.Tab>,
    ViewPager.OnPageChangeListener, View.OnClickListener, IDialog {
    lateinit var dialog: androidx.appcompat.app.AlertDialog
    lateinit var dialogBuilder: androidx.appcompat.app.AlertDialog.Builder
    private lateinit var dialogCustomAlert: AlertDialog
    private lateinit var suspendCustomAlertDialog: AlertDialog
    private lateinit var dialogBuilderCustomAlert: AlertDialog.Builder
    private lateinit var suspendCustomAlert: AlertDialog.Builder
    private lateinit var dialogYesNoCustomAlert: androidx.appcompat.app.AlertDialog
    private lateinit var dialogYesNoBuilderCustomAlert: androidx.appcompat.app.AlertDialog.Builder
    private var aspectRationX: Int = 1;
    private var aspectRationY: Int = 1;
    private var shouldCropImage: Boolean = false;
    private val CAMERA_IMAGE_REQUEST = 1001;
    private val GALLERY_IMAGE_REQUEST = 1002;
    private val CAMERA_VIDEO_REQUEST = 1003;
    private val GALLERY_IMAGE_AND_VIDEO_REQUEST = 1004;
    private val GALLERY_IMAGE_AND_VIDEO_PREVIEW_REQUEST = 1008;
    private var imagePickRequest: Int = 0;
    private var mCameraImageUri: Uri? = null;
    private var mSelectedUploadImage = UploadImage()
    private lateinit var internetDialogBuilder: androidx.appcompat.app.AlertDialog.Builder
    private lateinit var internetAlertDialog: androidx.appcompat.app.AlertDialog

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        dialogBuilder = androidx.appcompat.app.AlertDialog.Builder(requireActivity())
        dialogBuilder.setCancelable(false)
        dialogBuilder.setView(R.layout.layout_progress_dialog)
        dialog = dialogBuilder.create()
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.window?.clearFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);

        //no internet dialog
        internetDialogBuilder =
            androidx.appcompat.app.AlertDialog.Builder(requireContext(), R.style.dialog_theme)
        internetDialogBuilder.setCancelable(false)
        internetDialogBuilder.setView(R.layout.dialog_no_internet)
        internetAlertDialog = internetDialogBuilder.create()
        internetAlertDialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        internetAlertDialog.window?.setDimAmount(0F)
    }

    override fun onClick(view: View?) {
    }


    fun log(value: String) {
        Log.e(javaClass.simpleName, value)
    }

    fun toast(message: String) {
        Toast.makeText(activity, message, Toast.LENGTH_LONG).show()
    }

    fun clearPreferences() {
        PreferenceManager.getDefaultSharedPreferences(activity).edit().clear().commit()
    }

    fun switchActivity(intent: Intent) {
        switchActivity(intent)
        startAct(requireContext())
    }

    fun startActivity(intent: Intent, requestCode: Int) {
        startActivityForResult(intent, requestCode)
        startAct(requireContext())
    }

    fun animateActivity() {
        activity?.overridePendingTransition(
            R.anim.fade_in_activity_switching,
            R.anim.fade_out_activity_switching
        )
    }

    fun startAct(context: Context) {
        try {
            (context as Activity).overridePendingTransition(
                R.anim.slide_in_right,
                R.anim.slide_out_left
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun putStringDataInPreferences(key: String, value: String?) {
        PreferenceManager.getDefaultSharedPreferences(activity).edit().putString(key, value).apply()
    }

    fun getStringDataFromPreferences(key: String): String {
        return PreferenceManager.getDefaultSharedPreferences(activity).getString(key, "").toString()
    }

    fun putBooleanDataInPreferences(key: String, value: Boolean?) {
        PreferenceManager.getDefaultSharedPreferences(activity).edit().putBoolean(key, value!!)
            .apply()
    }

    fun getBooleanDataFromPreferences(key: String): Boolean {
        return PreferenceManager.getDefaultSharedPreferences(activity).getBoolean(key, false)
    }


    fun onInfo(message: String) {
        customOnInfo("", message, resources.getString(R.string.ok), false, null, 0)
    }

    fun onInfo(message: String, finishOnOk: Boolean) {
        customOnInfo("", message, resources.getString(R.string.ok), finishOnOk, null, 0)
    }

    fun onInfo(message: String, buttonName: String) {
        customOnInfo("", message, buttonName, false, null, 0)
    }

    fun onInfo(
        title: String,
        message: String,
        buttonName: String,
        callbackDialog: IDialog?,
        tag: Int
    ) {
        customOnInfo(title, message, buttonName, false, callbackDialog, tag)
    }

    fun onInfo(message: String, buttonName: String, finishOnOk: Boolean) {
        customOnInfo("", message, buttonName, false, null, 0)
    }

    /* fun onInfo(message: String?, finishOnOk: Boolean) {
         getAlertDialogBuilder(null, message, false).setPositiveButton(getString(R.string.ok),
             if (finishOnOk)
                 DialogInterface.OnClickListener { dialogInterface, i -> activity?.onBackPressed(); }
             else
                 null).show()
     }*/

    fun getAlertDialogBuilder(
        title: String?,
        message: String?,
        cancellable: Boolean
    ): androidx.appcompat.app.AlertDialog.Builder {
        return androidx.appcompat.app.AlertDialog.Builder(requireActivity())
            .setTitle(title)
            .setMessage(message)
            .setCancelable(cancellable)
    }
    /*=========================================================*/

    fun getMyContext(): Context? {
        return activity
    }

    override fun onDialogClick(isOk: Boolean, tag: Int) {
    }

    fun getMyActivity(): Activity? {
        return activity
    }

    /*To show progress bar*/
    fun enableLoadingBar(enable: Boolean) {
        if (enable && !requireActivity().isFinishing) {
            dialog.show()
        } else {
            dialog.dismiss()
        }
    }


    private fun customOnInfo(
        title: String?,
        message: String?,
        buttonName: String,
        finishOnOk: Boolean,
        callbackDialog: IDialog?,
        tag: Int
    ) {
        if (this::dialogCustomAlert.isInitialized && dialogCustomAlert.isShowing) {
            dialogCustomAlert.dismiss()
        }
        dialogBuilderCustomAlert =
            androidx.appcompat.app.AlertDialog.Builder(requireContext(), R.style.dialog_theme)
        dialogBuilderCustomAlert.setCancelable(false)
        dialogBuilderCustomAlert.setView(R.layout.dialog_custom_alert)

        dialogCustomAlert = dialogBuilderCustomAlert.create()
        dialogCustomAlert.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialogCustomAlert.window?.setDimAmount(0F)
        dialogCustomAlert.show()

        val lp = WindowManager.LayoutParams()
        lp.copyFrom(dialogCustomAlert.window?.attributes)
        lp.width = WindowManager.LayoutParams.MATCH_PARENT
        lp.height = WindowManager.LayoutParams.MATCH_PARENT

        dialogCustomAlert.window?.attributes = lp

        val btnLeave = dialogCustomAlert.findViewById<EditText>(R.id.btnLeave) as TextView;
        val faceBold = Typeface.createFromAsset(requireActivity().assets, "font/poppins_bold.ttf")
        val face = Typeface.createFromAsset(requireActivity().assets, "font/poppins_regular.ttf")
        btnLeave.setTypeface(face)
        if (buttonName.equals("Ok", true)) {
            btnLeave.getLayoutParams().width = resources.getDimension(com.intuit.sdp.R.dimen._95sdp).toInt()
        }
        btnLeave.text = buttonName
        val tvAlertMessage =
            dialogCustomAlert.findViewById<EditText>(R.id.tvAlertMessage) as TextView;
        tvAlertMessage.setTypeface(face)
        val tvAlertTitle = dialogCustomAlert.findViewById<EditText>(R.id.tvAlertTitle) as TextView;
        if (title.isNullOrEmpty()) {
            tvAlertTitle.visibility = View.GONE
        } else {
            tvAlertTitle.visibility = View.VISIBLE
            tvAlertTitle.text = title
        }
        tvAlertMessage.text = message
        tvAlertTitle.setTypeface(faceBold)
        btnLeave.setOnClickListener(View.OnClickListener {
            dialogCustomAlert.dismiss()

            if (callbackDialog != null) {
                callbackDialog.onDialogClick(true, tag)
            } else {
                if (finishOnOk) {
                    requireActivity().onBackPressed()
                }
            }
        })
    }

    fun suspendOnInfo(
        title: String?,
        message: String?
    ) {
        if (this::suspendCustomAlertDialog.isInitialized && suspendCustomAlertDialog.isShowing) {
            suspendCustomAlertDialog.dismiss()
        }
        suspendCustomAlert =
            androidx.appcompat.app.AlertDialog.Builder(requireContext())
        suspendCustomAlert.setCancelable(false)
        suspendCustomAlert.setView(R.layout.dialog_custom_alert)

        suspendCustomAlertDialog = suspendCustomAlert.create()
        suspendCustomAlertDialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        suspendCustomAlertDialog.window?.setDimAmount(0F)
        suspendCustomAlertDialog.show()

        val lp = WindowManager.LayoutParams()
        lp.copyFrom(suspendCustomAlertDialog.window?.attributes)
        lp.width = WindowManager.LayoutParams.MATCH_PARENT
        lp.height = WindowManager.LayoutParams.MATCH_PARENT

        suspendCustomAlertDialog.window?.attributes = lp

        val btnLeave = suspendCustomAlertDialog.findViewById<EditText>(R.id.btnLeave) as TextView;
        val faceBold = Typeface.createFromAsset(requireActivity().assets, "font/poppins_bold.ttf")
        val face = Typeface.createFromAsset(requireActivity().assets, "font/poppins_regular.ttf")
        btnLeave.setTypeface(face)
        btnLeave.getLayoutParams().width = resources.getDimension(com.intuit.sdp.R.dimen._95sdp).toInt()
        btnLeave.text = "Ok"
        val tvAlertMessage =
            suspendCustomAlertDialog.findViewById<EditText>(R.id.tvAlertMessage) as TextView;
        tvAlertMessage.setTypeface(face)
        val tvAlertTitle =
            suspendCustomAlertDialog.findViewById<EditText>(R.id.tvAlertTitle) as TextView;
        if (title.isNullOrEmpty()) {
            tvAlertTitle.visibility = View.GONE
        } else {
            tvAlertTitle.visibility = View.VISIBLE
            tvAlertTitle.text = title
        }
        tvAlertMessage.text = message
        tvAlertTitle.setTypeface(faceBold)
        btnLeave.setOnClickListener(View.OnClickListener {
            suspendCustomAlertDialog.dismiss()
            clearData()
            /*switchActivity(
                Intent(
                    requireContext(),
                    LoginActivity::class.java
                ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
            )*/
        })
    }


    fun observeLoaderAndError(viewModel: BaseViewModel) {
        viewModel.loading.observe(this,
            Observer<Boolean> { aBoolean -> enableLoadingBar(aBoolean!!) })

        viewModel.error.observe(this,
            Observer<String> { value ->
                onError(value)
            })

        viewModel.forceUpdate.observe(this,
            Observer<String> { value -> onError(value) })
        viewModel.hideKeyBoard.observe(this,
            Observer<String> { Utils.hideKeyboard(getMyActivity()) })
    }

    /*To show error message*/
    fun onError(reason: String) {
        onError(reason, false)
    }

    /*To show error message*/
    fun onError(reason: String, finishOnOk: Boolean) {

    }

    fun clearData() {
        PreferenceManager.getDefaultSharedPreferences(getMyActivity()).edit()
            .putBoolean(Constants.PREFERENCE_KEY_IS_LOGGED_IN, false).commit()
        PreferenceManager.getDefaultSharedPreferences(getMyActivity()).edit()
            .putString(Constants.PREFERENCE_KEY_USER_ID, "").commit()
        PreferenceManager.getDefaultSharedPreferences(getMyActivity()).edit()
            .putString(Constants.PREFERENCE_KEY_USER_TOKEN, "").commit()
        PreferenceManager.getDefaultSharedPreferences(getMyActivity()).edit()
            .putString(Constants.PREFERENCE_KEY_USER_DATA, "").commit()
        PreferenceManager.getDefaultSharedPreferences(getMyActivity()).edit()
    }

    override fun onTabReselected(p0: TabLayout.Tab?) {

    }

    override fun onTabUnselected(p0: TabLayout.Tab?) {

    }

    override fun onTabSelected(p0: TabLayout.Tab?) {

    }

    override fun onPageScrolled(position: Int, positionOffset: Float, positionOffsetPixels: Int) {
        TODO("Not yet implemented")
    }

    override fun onPageSelected(position: Int) {
        TODO("Not yet implemented")
    }

    override fun onPageScrollStateChanged(state: Int) {
        TODO("Not yet implemented")
    }

    override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {
        TODO("Not yet implemented")
    }

    override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {
        TODO("Not yet implemented")
    }

    override fun afterTextChanged(p0: Editable?) {
        TODO("Not yet implemented")
    }


    fun putIntDataInPreferences(key: String, value: Int?) {
        PreferenceManager.getDefaultSharedPreferences(activity).edit().putInt(key, value!!).apply()
    }

    fun getIntDataFromPreferences(key: String): Int {
        return PreferenceManager.getDefaultSharedPreferences(activity).getInt(key, -1)
    }

    fun selectImageFromGalleryOrClickImageWithCamera(
        shouldCropImage: Boolean,
        aspectRationX: Int,
        aspectRationY: Int,
        imagePickRequest: Int
    ) {
        Utils.hideKeyboard(requireActivity());
        this.shouldCropImage = shouldCropImage
        this.aspectRationX = aspectRationX;
        this.aspectRationY = aspectRationY;
        this.imagePickRequest = imagePickRequest
        validateAspectsRatios()
        var myAlertDialog: android.app.AlertDialog.Builder =
            android.app.AlertDialog.Builder(requireActivity());
        myAlertDialog.setTitle(getResources().getString(R.string.app_name));
        myAlertDialog.setMessage(getResources().getString(R.string.select_image_from));

        myAlertDialog.setPositiveButton(resources.getString(R.string.gallery))
        { dialog, which ->
            openGalleryForSelectImage();
        }

        myAlertDialog.setNegativeButton(resources.getString(R.string.camera))
        { dialog, which ->
            openCameraToClickImage();
        }

        myAlertDialog.show();
    }

    private fun validateAspectsRatios() {
        if (aspectRationX == 0 || aspectRationY == 0) {
            aspectRationX = 1
            aspectRationY = 1
        }
    }

    private fun openGalleryForSelectImage() {
        if (Build.VERSION.SDK_INT >= 23) {
            if ((ActivityCompat.checkSelfPermission(
                    requireActivity(),
                    Manifest.permission.READ_EXTERNAL_STORAGE
                ) != PackageManager.PERMISSION_GRANTED) ||
                (ActivityCompat.checkSelfPermission(
                    requireActivity(),
                    Manifest.permission.WRITE_EXTERNAL_STORAGE
                ) != PackageManager.PERMISSION_GRANTED)
            ) {
                requestPermissions(
                    Constants.PERMISSIONS_STORAGE,
                    Constants.PERMISSIONS_REQUEST_GALLERY
                );
            } else {
                actionGalleryForSelectImage();
            }
        } else {
            actionGalleryForSelectImage();
        }
    }


    /*To get image from gallery*/
    private fun actionGalleryForSelectImage() {

        var intent: Intent = Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        if (intent.resolveActivity(requireActivity().packageManager) != null) {
            startActivityForResult(
                Intent.createChooser(intent, getString(R.string.select_picture)),
                GALLERY_IMAGE_REQUEST
            );
            animateActivity();
        } else {
            onInfo(getString(R.string.gallery_unavailable));
        }
    }

    fun openCameraToClickImage() {
        if (Build.VERSION.SDK_INT >= 23) {
            if (ActivityCompat.checkSelfPermission(
                    requireActivity(),
                    Manifest.permission.CAMERA
                ) != PackageManager.PERMISSION_GRANTED ||
                (ActivityCompat.checkSelfPermission(
                    requireActivity(),
                    Manifest.permission.WRITE_EXTERNAL_STORAGE
                ) != PackageManager.PERMISSION_GRANTED)
            ) {
                requestPermissions(
                    Constants.PERMISSIONS_CAMERA,
                    Constants.PERMISSIONS_REQUEST_CAMERA_IMAGE
                );
            } else {
                actionCameraToClickImage();
            }
        } else {
            actionCameraToClickImage();
        }
    }

    /*To pic image from camera*/
    private fun actionCameraToClickImage() {

        mCameraImageUri = Utils.getOutputMediaFileUri(requireActivity())
        if (mCameraImageUri != null) {
            var intent: Intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.N) {
                intent.putExtra(MediaStore.EXTRA_OUTPUT, mCameraImageUri);
            } else {
                var file: File = File(mCameraImageUri!!.getPath());
                val photoUri: Uri = FileProvider.getUriForFile(
                    requireActivity().applicationContext,
                    requireActivity().packageName + ".provider",
                    file
                )
                intent.putExtra(MediaStore.EXTRA_OUTPUT, photoUri)
            }

            if (intent.resolveActivity(requireActivity().packageManager) != null) {
                startActivityForResult(intent, CAMERA_IMAGE_REQUEST);
                startAct(requireActivity())
            } else {
                onInfo(getResources().getString(R.string.camera_unavailable));
            }
        } else {
            onInfo(getResources().getString(R.string.file_save_error));
        }
    }

    public fun selectDocument() {
        if (Build.VERSION.SDK_INT >= 23) {
            if ((ActivityCompat.checkSelfPermission(
                    requireActivity(),
                    Manifest.permission.READ_EXTERNAL_STORAGE
                ) != PackageManager.PERMISSION_GRANTED) ||
                (ActivityCompat.checkSelfPermission(
                    requireActivity(),
                    Manifest.permission.WRITE_EXTERNAL_STORAGE
                ) != PackageManager.PERMISSION_GRANTED)
            ) {
                requestPermissions(
                    Constants.PERMISSIONS_STORAGE,
                    Constants.PERMISSIONS_REQUEST_DOCUMENT
                );
            } else {

            }
        } else {

        }
    }



    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        when (requestCode) {
            CAMERA_IMAGE_REQUEST -> if (resultCode == Activity.RESULT_OK) {
                if (mCameraImageUri != null) {
                    mSelectedUploadImage.imageFilePath =
                        Utils.getRealPathFromURI_2(requireActivity(), mCameraImageUri!!)
                    mSelectedUploadImage.mediaType = MediaType.CAMERA
                    if (shouldCropImage) {

                    } else {
                        compressImage(Intent(), mCameraImageUri!!)
                    }
                }
            }

            GALLERY_IMAGE_REQUEST -> if (resultCode == Activity.RESULT_OK) {
                if (data != null && data.data != null) {
                    mSelectedUploadImage.mediaType = MediaType.GALLERY
                    if (shouldCropImage) {

                    } else {
                        compressImage(Intent(), data.data!!)
                    }
                }
            }

            GALLERY_IMAGE_REQUEST -> if (resultCode == Activity.RESULT_OK) {
                if (data != null && data.data != null) {
                    writeContactPermissionGrantted()
                }
            }




            GALLERY_IMAGE_AND_VIDEO_REQUEST -> if (resultCode == Activity.RESULT_OK) {
                var cR: ContentResolver = requireActivity().getContentResolver()
                var selectedMediaUri: Uri = data!!.getData()!!
                var type: String = cR.getType(selectedMediaUri)!!
                if (type.contains("image")) {
                    startActivity(
                        Intent(
                            requireActivity(),
                            GalleryImagePreviewActivity::class.java
                        ).putExtra(Constants.INTENT_KEY_DATA, data.data.toString()).putExtra(
                            Constants.INTENT_KEY_DATA_TWO, true
                        ), GALLERY_IMAGE_AND_VIDEO_PREVIEW_REQUEST
                    )

                }
            }

            GALLERY_IMAGE_AND_VIDEO_PREVIEW_REQUEST -> {
                if (resultCode == Activity.RESULT_OK) {
                    var cR: ContentResolver = requireActivity().getContentResolver();
                    var selectedMediaUri: Uri? = null
                    val bundle = data?.extras
                    if (bundle != null) {
                        val uriString = bundle.getString(Constants.INTENT_KEY_DATA)
                        selectedMediaUri = Uri.parse(uriString)
                    }
                    if (selectedMediaUri != null) {
                        var type: String = cR.getType(selectedMediaUri)!!
                        if (type.contains("image")) {
                            if (shouldCropImage) {

                            } else {
                                compressImage(Intent(), selectedMediaUri)
                            }
                        }
                    }
                }
            }

        }
    }

    open fun onDocumentSelected(documentPath: String) {

    }

    open fun writeContactPermissionGrantted() {

    }



    private fun compressImage(data: Intent?, uri: Uri) {
        var imageBitmap: Bitmap? = null
        lateinit var imagePath: String

        if (shouldCropImage == true) {
            if (data == null) {
                return
            }
            /*if (Crop.getError(data) != null) {
                return
            }*/
        }
        try {

            mSelectedUploadImage.imageFilePath = Utils.getRealPathFromURI_2(requireActivity(), uri);
            var rotation: Int = ExifUtil.getExifRotation(mSelectedUploadImage.imageFilePath);

            mSelectedUploadImage.bitmap =
                MediaStore.Images.Media.getBitmap(requireActivity().getContentResolver(), uri);
            if (rotation != 0) {
                var m: Matrix = Matrix();
                m.preRotate(rotation.toFloat());
                mSelectedUploadImage.bitmap = Bitmap.createBitmap(
                    mSelectedUploadImage.bitmap as Bitmap,
                    0,
                    0,
                    mSelectedUploadImage.bitmap!!.getWidth(),
                    mSelectedUploadImage.bitmap!!.getHeight(),
                    m,
                    true
                );
            } else {
                mSelectedUploadImage.bitmap = Bitmap.createBitmap(
                    mSelectedUploadImage.bitmap as Bitmap,
                    0,
                    0,
                    mSelectedUploadImage.bitmap!!.getWidth(),
                    mSelectedUploadImage.bitmap!!.getHeight()
                );

            }

            /**Create a temporary file **/
            var outFile: File? = Utils.getOutputMediaFile(requireActivity());
            var finalImagePath: String? = outFile?.getAbsolutePath();
            if (!TextUtils.isEmpty(finalImagePath)) {
                var mHandler: Handler = Handler(Looper.getMainLooper());

                mHandler.post(Runnable {
                    kotlin.run {
                        var out: FileOutputStream? = null;
                        try {
                            out = FileOutputStream(finalImagePath);
                            mSelectedUploadImage.bitmap!!.compress(
                                Bitmap.CompressFormat.JPEG,
                                100,
                                out
                            );

                            mSelectedUploadImage.imageFilePath = finalImagePath;

                            imageBitmap = mSelectedUploadImage.bitmap!!;
                            imagePath = mSelectedUploadImage.imageFilePath!!;

                            imageBitmap =
                                Utils.compressImage(
                                    mSelectedUploadImage.imageFilePath!!,
                                    requireActivity()
                                );
                            if (imageBitmap != null) {
                                onImagePickSuccess(
                                    imageBitmap!!,
                                    imagePickRequest,
                                    outFile!!.extension
                                );
                                imagePickRequest = 0
                            }
                        } catch (e: Exception) {

                        }
                    }
                })
            }


        } catch (e: Exception) {

        }

    }

    fun showFullScreenImage(url: String) {
        try {
            val now = System.currentTimeMillis()
            val nagDialog = Dialog(requireActivity(), R.style.dialogTheme)
            nagDialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
            nagDialog.setCancelable(false)
            nagDialog.getWindow()!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
            nagDialog.setContentView(R.layout.preview_image)
            val btnClose: ImageView = nagDialog.findViewById(R.id.btnIvClose)
            val ivPreview: ImageView = nagDialog.findViewById(R.id.iv_preview_image)
            Glide
                .with(this)
                .load(Constants.IMAGE_BASE_URL + url)
                .placeholder(resources.getDrawable(R.mipmap.ic_launcher))
                .into(ivPreview)
            btnClose.setOnClickListener(View.OnClickListener {
                nagDialog.dismiss()

            })
            nagDialog.show()
        } catch (e: java.lang.Exception) {
            e.printStackTrace()
        }
    }

    open fun onImagePickSuccess(bitmap: Bitmap, imagePickRequest: Int, type: String) {

    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        when (requestCode) {
            Constants.PERMISSIONS_REQUEST_GALLERY -> {
                // If request is cancelled, the result arrays are empty.
                if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    if ((ActivityCompat.checkSelfPermission(
                            requireActivity(),
                            Manifest.permission.READ_EXTERNAL_STORAGE
                        ) == PackageManager.PERMISSION_GRANTED) ||
                        (ActivityCompat.checkSelfPermission(
                            requireActivity(),
                            Manifest.permission.WRITE_EXTERNAL_STORAGE
                        ) == PackageManager.PERMISSION_GRANTED)
                    ) {
                        openGalleryForSelectImage()
                    } else {
                        openGalleryForSelectImage()
                    }
                } else {
                    openGalleryForSelectImage()
                }

            }
            Constants.PERMISSIONS_REQUEST_CAMERA_IMAGE -> {
                if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    if (ActivityCompat.checkSelfPermission(
                            requireActivity(),
                            Manifest.permission.CAMERA
                        ) == PackageManager.PERMISSION_GRANTED ||
                        (ActivityCompat.checkSelfPermission(
                            requireActivity(),
                            Manifest.permission.WRITE_EXTERNAL_STORAGE
                        ) == PackageManager.PERMISSION_GRANTED)
                    ) {
                        openCameraToClickImage()
                    } else {
                        openCameraToClickImage()
                    }
                } else {
                    openCameraToClickImage()
                }

            }
        }


    }


    open fun onImagePickSuccess(bitmap: Bitmap, imagePickRequest: Int) {

    }

    fun processError(errorMessage: String?, exception: Exception?, statusCode: Int) {
        (activity as BaseActivity).processError(errorMessage, exception, statusCode)
    }


    fun yesNoOnInfo(
        title: String?,
        message: String?,
        buttonNag: String,
        buttonPos: String,
        callbackDialog: IDialog?,
        tag: Int
    ) {
        if (this::dialogYesNoCustomAlert.isInitialized && dialogYesNoCustomAlert.isShowing) {
            dialogYesNoCustomAlert.dismiss()
        }

        dialogYesNoBuilderCustomAlert =
            androidx.appcompat.app.AlertDialog.Builder(requireContext(), R.style.dialog_theme)
        dialogYesNoBuilderCustomAlert.setCancelable(false)
        dialogYesNoBuilderCustomAlert.setView(R.layout.dialog_yes_no_alert)

        dialogYesNoCustomAlert = dialogYesNoBuilderCustomAlert.create()
        dialogYesNoCustomAlert.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialogYesNoCustomAlert.window?.setDimAmount(0F)

        dialogYesNoCustomAlert.show()

        val lp = WindowManager.LayoutParams()
        lp.copyFrom(dialogYesNoCustomAlert.window?.attributes)
        lp.width = WindowManager.LayoutParams.MATCH_PARENT
        lp.height = WindowManager.LayoutParams.MATCH_PARENT

        dialogYesNoCustomAlert.window?.attributes = lp

        val btnNo = dialogYesNoCustomAlert.findViewById<EditText>(R.id.btnNo) as TextView;
        val btnYes = dialogYesNoCustomAlert.findViewById<EditText>(R.id.btnYes) as TextView;
        btnNo.text = buttonNag
        btnYes.text = buttonPos
        val tvAlertMessage =
            dialogYesNoCustomAlert.findViewById<EditText>(R.id.tvAlertMessage) as TextView;

        val tvAlertTitle =
            dialogYesNoCustomAlert.findViewById<EditText>(R.id.tvAlertTitle) as TextView;
        if (title.isNullOrEmpty()) {
            tvAlertTitle.visibility = View.GONE
        } else {
            tvAlertTitle.visibility = View.VISIBLE
            tvAlertTitle.text = title
        }
        tvAlertMessage.text = message
        btnNo.setOnClickListener(View.OnClickListener {
            dialogYesNoCustomAlert.dismiss()

            callbackDialog?.onDialogClick(true, tag)
        })
        btnYes.setOnClickListener(View.OnClickListener {
            dialogYesNoCustomAlert.dismiss()
        })
    }


    override fun onResume() {
        super.onResume()
        /*if (Utils.isNetworkAvailableWithoutMessage(requireContext())) {
            if (internetAlertDialog.isShowing) {
                internetAlertDialog.dismiss()
            }
        } else {
            internetDialogShow()

        }*/
    }

    fun internetDialogShow() {
        if (!internetAlertDialog.isShowing) {
            internetAlertDialog.show()
        }
        val btnRetry = internetAlertDialog.findViewById<TextView>(R.id.btnRetry) as TextView
        val lp = WindowManager.LayoutParams()
        lp.copyFrom(internetAlertDialog.window?.attributes)
        lp.width = WindowManager.LayoutParams.MATCH_PARENT
        lp.height = WindowManager.LayoutParams.MATCH_PARENT
        internetAlertDialog.window?.attributes = lp
        btnRetry.setOnClickListener(View.OnClickListener {
            if (Utils.isNetworkAvailableWithoutMessage(requireContext())) {
                internetAlertDialog.dismiss()
            }
        })
    }

    fun internetDialogDismiss(){
        if (internetAlertDialog.isShowing) {
            internetAlertDialog.dismiss()
        }
    }
    fun changeFocus(editText: EditText, icEmail: Int, icEmailDisable: Int) {
        editText.onFocusChangeListener = View.OnFocusChangeListener { view, b ->
            if (b) {
                // do something when edit text get focus
                editText.background = ContextCompat.getDrawable(requireContext(), R.drawable.editext_bg)
                editText.setCompoundDrawablesWithIntrinsicBounds(icEmail, 0, 0, 0);

            } else {
                // do something when edit text lost focus
                if (!editText.text.isNullOrEmpty()) {
                    editText.background = ContextCompat.getDrawable(requireContext(), R.drawable.editext_bg)
                    editText.setCompoundDrawablesWithIntrinsicBounds(icEmail, 0, 0, 0);
                } else {
                    editText.background =
                        ContextCompat.getDrawable(requireContext(), R.drawable.editext_bg_default)
                    editText.setCompoundDrawablesWithIntrinsicBounds(icEmailDisable, 0, 0, 0);
                }

            }
        }
    }
}

package com.goraqt.base

import android.Manifest
import android.app.Activity
import android.app.AlertDialog
import android.app.DatePickerDialog
import android.app.Dialog
import android.app.admin.DevicePolicyManager
import android.content.ActivityNotFoundException
import android.content.ComponentName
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
import android.text.TextUtils
import android.view.MotionEvent
import android.view.View
import android.view.Window
import android.view.WindowInsets
import android.view.WindowManager
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.annotation.IdRes
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import com.bumptech.glide.Glide
import com.goraqt.App
import com.goraqt.R
import com.goraqt.interfaces.IDialog
import com.goraqt.models.utils.MediaType
import com.goraqt.models.utils.UploadImage
import com.goraqt.myviewmodel.BaseViewModel
import com.goraqt.receiver.MyAdminReceiver
import com.goraqt.ui.activities.GalleryImagePreviewActivity
import com.goraqt.utils.Constants
import com.goraqt.utils.Constants.PERMISSIONS_REQUEST_CAMERA_IMAGE
import com.goraqt.utils.Constants.PERMISSIONS_REQUEST_GALLERY
import com.goraqt.utils.ExifUtil
import com.goraqt.utils.MyContextWrapper
import com.goraqt.utils.StringUtility
import com.goraqt.utils.Utils
import java.io.File
import java.io.FileOutputStream
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale


open class BaseActivity : AppCompatActivity(), View.OnClickListener, IDialog{

    lateinit var alertBuilder: AlertDialog.Builder
    private lateinit var dialog: androidx.appcompat.app.AlertDialog
    private lateinit var dialogBuilder: androidx.appcompat.app.AlertDialog.Builder
    private lateinit var dialogCustomAlert: androidx.appcompat.app.AlertDialog
    private lateinit var suspendCustomAlert: androidx.appcompat.app.AlertDialog.Builder
    private lateinit var dialogBuilderCustomAlert: androidx.appcompat.app.AlertDialog.Builder
    private lateinit var suspendCustomAlertDialog: androidx.appcompat.app.AlertDialog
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
    private lateinit var GPSDialogBuilder: androidx.appcompat.app.AlertDialog.Builder
    private lateinit var GPSAlertDialog: androidx.appcompat.app.AlertDialog
    var operations: Array<String> =
        arrayOf( //Since the SDK includes simulation code, please use the following parameters for testing and do not modify them.
            "Locker Operations",  // opening the locker door, closing the locker door, etc. Applicable to item storage, item retrieval
            "Rental Racket Operations",  // selecting the tray, pushing out the tray, taking the racket, and retrieving the tray
            "Return Racket Operations",  // selecting a tray, pushing out the tray, placing the racket, and retracting the tray
            "Ball Vending Operations",  // selecting the ball tube channel number, pushing out the ball tube
            "Move to Camera Operations",  // Move the tray to the camera for subsequent AI vision analysis
            "Function Control",  // Function control (sterilization lamp, internal lighting)
            "Color Lamp Operations"
        )


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) {
            window.statusBarColor = ContextCompat.getColor(this, R.color.colorPrimaryDark)
            /*Below full screen code working fine in Lollipon but there is some problem with this full screen effect on chat screen(Send message section hide below Keyboard)*/
            //window.setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN)
        }
      //  enableKioskMode()
        hideSystemToast()
        hideSystemBars()
        dialogBuilder = androidx.appcompat.app.AlertDialog.Builder(this)
        dialogBuilder.setCancelable(false)
        dialogBuilder.setView(R.layout.layout_progress_dialog)
        dialog = dialogBuilder.create()
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.window?.clearFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND)
        //no internet dialog
        internetDialogBuilder =
            androidx.appcompat.app.AlertDialog.Builder(this, R.style.dialog_theme)
        internetDialogBuilder.setCancelable(false)
        internetDialogBuilder.setView(R.layout.dialog_no_internet)
        internetAlertDialog = internetDialogBuilder.create()
        internetAlertDialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        internetAlertDialog.window?.setDimAmount(0F)

        //GPS dialog
        GPSDialogBuilder =
            androidx.appcompat.app.AlertDialog.Builder(this, R.style.dialog_theme)
        GPSDialogBuilder.setCancelable(false)
        GPSDialogBuilder.setView(R.layout.dialog_no_gps)
        GPSAlertDialog = GPSDialogBuilder.create()
        GPSAlertDialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        GPSAlertDialog.window?.setDimAmount(0F)
    }

    fun hideSystemBars() {
        window.decorView.systemUiVisibility = (
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                        or View.SYSTEM_UI_FLAG_FULLSCREEN
                        or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        or View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        or View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                )

    }
    override fun onUserInteraction() {
        super.onUserInteraction()
        (application as App).resetIdleTimer()
    }

    fun whiteStatusBar(){
        val window = this.window
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
        window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS)
        window.statusBarColor = ContextCompat.getColor(this, R.color.white)
        getWindow().decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
    }

    fun hideStatusBar() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) { // Android 11+
            window.insetsController?.hide(WindowInsets.Type.statusBars())
        } else { // Android 10 and below
            window.addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN)
            window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_FULLSCREEN
        }
    }

    override fun attachBaseContext(newBase: Context?) {
        if (Locale.getDefault().language.equals("zh") && Locale.getDefault().country.equals("HK")) {
            putStringDataInPreferences(
                Constants.PREFERENCE_KEY_USER_LANGUAGE_CODE,
                Constants.HongKongCode, newBase!!
            )
        } else {
            putStringDataInPreferences(
                Constants.PREFERENCE_KEY_USER_LANGUAGE_CODE,
                Constants.englishCode, newBase!!
            )
        }
        val locale: Locale = if (newBase != null) {
            Locale(
                getStringDataFromPreferences(
                    Constants.PREFERENCE_KEY_USER_LANGUAGE_CODE,
                    newBase!!
                )
            )
        } else {
            Locale(Constants.englishCode)
        }
        val context: Context = MyContextWrapper.wrap(newBase, locale)
        Constants.LANGUAGE_CODE = getStringDataFromPreferences(
            Constants.PREFERENCE_KEY_USER_LANGUAGE_CODE,
            newBase!!
        )
        super.attachBaseContext(context)
    }

    override fun onDialogClick(isOk: Boolean, tag: Int) {
    }


    /*To show error message*/
    fun onError(reason: String) {
        onError(reason, false)
    }

    /*To show error message*/
    fun onError(reason: String, finishOnOk: Boolean) {
        onInfo(reason, finishOnOk)
    }

    /*To show error message*/
    fun onErrorInfo(reason: String) {
        onErrorInfo(reason, false)
    }

    /*To show error message*/
    fun onErrorInfo(reason: String, finishOnOk: Boolean) {

        if (reason != null && StringUtility.validateString(reason) && !reason.equals(
                "null",
                ignoreCase = true
            )
        ) {
            if (!reason.contains("java.", true) && !reason.contains("javax.", true))
                onInfo(reason)
        } else {
            onInfo(getString(R.string.gender))
        }
    }


    override fun dispatchTouchEvent(event: MotionEvent): Boolean {
        val view = currentFocus
        val ret = super.dispatchTouchEvent(event)
        if (view is EditText) {
            val w = currentFocus
            val location = IntArray(2)
            if (w != null) {
                w.getLocationOnScreen(location)
                val x = event.rawX + w.left - location[0]
                val y = event.rawY + w.top - location[1]
                if (event.action == MotionEvent.ACTION_DOWN
                    && (x < w.left || x >= w.right || y < w.top || y > w.bottom)
                ) {
                    val imm: InputMethodManager =
                        getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
                    imm.hideSoftInputFromWindow(window.currentFocus!!.windowToken, 0)
                }
            }
        }
        return ret
    }

    fun forceLogout() {
        /*if (BuildConfig.FLAVOR.equals(Constants.ROLE_Driver)) {
            switchActivity(
                Intent(
                    this,
                    LoginActivity::class.java
                ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
            )
        } else {
            switchActivity(
                Intent(
                    this,
                    LoginActivity::class.java
                ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
            )
        }*/
        runOnUiThread(Runnable {
            Handler().postDelayed({
                clearData()
            }, 1000)
        })
    }

    fun clearData() {
        PreferenceManager.getDefaultSharedPreferences(this).edit()
            .putBoolean(Constants.PREFERENCE_KEY_IS_LOGGED_IN, false).commit()
        PreferenceManager.getDefaultSharedPreferences(this).edit()
            .putString(Constants.PREFERENCE_KEY_USER_ID, "").commit()
        PreferenceManager.getDefaultSharedPreferences(this).edit()
            .putString(Constants.PREFERENCE_KEY_USER_TOKEN, "").commit()
        PreferenceManager.getDefaultSharedPreferences(this).edit()
            .putString(Constants.PREFERENCE_KEY_USER_DATA, "").commit()
        PreferenceManager.getDefaultSharedPreferences(this).edit()
    }


    fun onInfo(message: String?) {
        if (!message.isNullOrEmpty()) {
            customOnInfo("", message, resources.getString(R.string.ok), false, null, 0)
        } else {
            customOnInfo(
                "",
                resources.getString(R.string.something_went_wrong),
                resources.getString(R.string.ok),
                false,
                null,
                0
            )
        }

    }

    fun onInfo(message: String, finishOnOk: Boolean) {
        customOnInfo("", message, resources.getString(R.string.ok), finishOnOk, null, 0)
    }

    fun onInfo(message: String, buttonName: String) {
        customOnInfo("", message, buttonName, false, null, 0)
    }

    fun onInfo(message: String, buttonName: String, finishOnOk: Boolean) {
        customOnInfo("", message, buttonName, false, null, 0)
        /* customOnInfo(message, buttonName, false, null)*/
    }

    fun onInfo(message: String, buttonName: String, finishOnOk: Boolean, callbackDialog: IDialog?) {
        customOnInfo("", message, buttonName, false, callbackDialog, 0)
    }

    fun onInfo(
        title: String,
        message: String,
        buttonName: String,
        callbackDialog: IDialog?
    ) {
        customOnInfo(title, message, buttonName, false, callbackDialog, 0)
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
            androidx.appcompat.app.AlertDialog.Builder(this)
        dialogBuilderCustomAlert.setCancelable(false)
        dialogBuilderCustomAlert.setView(R.layout.dialog_custom_alert)
        dialogCustomAlert = dialogBuilderCustomAlert.create()
        dialogCustomAlert.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialogCustomAlert.window?.setDimAmount(0f)

        dialogCustomAlert.show()

        val lp = WindowManager.LayoutParams()
        lp.copyFrom(dialogCustomAlert.window?.attributes)
        lp.width = WindowManager.LayoutParams.MATCH_PARENT
        lp.height = WindowManager.LayoutParams.MATCH_PARENT

        dialogCustomAlert.window?.attributes = lp

        val btnLeave = dialogCustomAlert.findViewById<EditText>(R.id.btnLeave) as TextView;
        val faceBold = Typeface.createFromAsset(assets, "font/poppins_bold.ttf")
        val face = Typeface.createFromAsset(assets, "font/poppins_regular.ttf")
        btnLeave.setTypeface(face)
        if (buttonName.equals("Ok", true)) {
            btnLeave.layoutParams.width = resources.getDimension(com.intuit.sdp.R.dimen._95sdp).toInt()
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
                    onBackPressed()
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
            androidx.appcompat.app.AlertDialog.Builder(this, R.style.dialog_theme)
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
        val faceBold = Typeface.createFromAsset(assets, "font/poppins_bold.ttf")
        val face = Typeface.createFromAsset(assets, "font/poppins_regular.ttf")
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
                    this,
                    LoginActivity::class.java
                ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
            )*/
        })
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
            androidx.appcompat.app.AlertDialog.Builder(this, R.style.dialog_theme)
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

    private fun getAlertDialogBuilder(title: String?, message: String): AlertDialog.Builder {
        alertBuilder = AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(message)
            .setCancelable(false)
        return alertBuilder
    }

    fun configureToolBar(toolbar: Toolbar) {
        setSupportActionBar(toolbar)
        toolbar.setNavigationIcon(R.drawable.ic_back)
        toolbar.setNavigationOnClickListener { onBackPressed() }
        if (supportActionBar != null) {
            supportActionBar!!.title = ""
        }
    }

    /*To show progress bar*/
    fun enableLoadingBar(enable: Boolean) {
        if (enable && !isFinishing) {
            dialog.show()
        } else {
            dialog.dismiss()
        }
    }

    private fun loadProgressBar() {
        if (!this.isFinishing) {
            handleProgressLoader(true)
        }

    }

    private fun dismissProgressBar() {
        handleProgressLoader(false)
    }

    fun handleProgressLoader(isLoading: Boolean) {
        val progressView = findViewById<View>(R.id.progressBar)
        if (progressView != null) {
            if (isLoading) {
                progressView.visibility = View.VISIBLE
                getWindow().setFlags(
                    WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE,
                    WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE
                );

            } else {
                progressView.visibility = View.GONE
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
            }
        }

    }

    fun dropDownDialog(title: String, listData: Array<String>, @IdRes id: Int) {
        val builder = androidx.appcompat.app.AlertDialog.Builder(this@BaseActivity)
        builder.setTitle(title)
        builder.setItems(listData) { dialog, which ->
            dialog.dismiss()
            onDropDownItemSelected(id, which)
        }
        builder.show()
    }

    open fun onDropDownItemSelected(@IdRes id: Int, position: Int) {

    }

    fun openDateDialog() {
        val calendar = Calendar.getInstance()
        val datePickerDialog = DatePickerDialog(
            this,
            DatePickerDialog.OnDateSetListener { view, year, monthOfYear, dayOfMonth ->

                val selectedTime = Calendar.getInstance().apply {
                    set(Calendar.YEAR, year)
                    set(Calendar.MONTH, monthOfYear)
                    set(Calendar.DAY_OF_MONTH, dayOfMonth)
                }.time
                onDOBSelected(
                    SimpleDateFormat(Constants.FORMATE_dd_MMMM_yyyy, Locale.US).format(
                        selectedTime
                    )
                )
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )
        // min age allowed is 18 yrs for DOB
        calendar.add(Calendar.YEAR, -18)
        datePickerDialog.datePicker.maxDate = calendar.timeInMillis
        datePickerDialog.show()
    }

    open fun onDOBSelected(Dob: String) {

    }

    override fun onClick(view: View?) {
        disableViewForFewSeconds(view)
    }

    fun disableViewForFewSeconds(view: View?) {
        view?.isEnabled = false
        Handler().postDelayed({
            view?.isEnabled = true
        }, 1000)
    }


    fun switchActivity(intent: Intent) {
        startActivity(intent)
        startAct(this)
    }

    fun switchActivity(intent: Intent, requestCode: Int) {
        startActivityForResult(intent, requestCode)
      startAct(this)
    }

    fun startAct(context: Context) {
        try {
            overridePendingTransition(R.anim.zoom_in, R.anim.zoom_out)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    /**
     * animation on finishing activity
     *
     * @param context
     */
    fun endAct(context: Context) {
        try {
            overridePendingTransition(R.anim.zoom_in, R.anim.zoom_out)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun animateActivity() {
        overridePendingTransition(
            R.anim.fade_in_activity_switching,
            R.anim.fade_out_activity_switching
        )
    }

    override fun onBackPressed() {
        super.onBackPressed()
        endAct(this)
    }

    fun getReplaceFragment(container: Int, fragment: Fragment, tag: String) {
        val fragmentTransaction =
            supportFragmentManager.beginTransaction().replace(container, fragment, tag)
        fragmentTransaction.commit()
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
            Observer<String> { Utils.hideKeyboard(this@BaseActivity) })
    }

    /*============================    Shared Preferences   =====================================*/


    fun putStringDataInPreferences(key: String, value: String?, context: Context) {
        PreferenceManager.getDefaultSharedPreferences(context).edit().putString(key, value).apply()
    }

    fun getStringDataFromPreferences(key: String, context: Context): String {
        return PreferenceManager.getDefaultSharedPreferences(context).getString(key, "")!!
    }

    fun putStringDataInPreferences(key: String, value: String?) {
        PreferenceManager.getDefaultSharedPreferences(this).edit().putString(key, value).apply()
    }

    fun getStringDataFromPreferences(key: String): String {
        return PreferenceManager.getDefaultSharedPreferences(this).getString(key, "")!!
    }

    fun putBooleanDataInPreferences(key: String, value: Boolean?) {
        PreferenceManager.getDefaultSharedPreferences(this).edit().putBoolean(key, value!!).apply()
    }

    fun getBooleanDataFromPreferences(key: String): Boolean {
        return PreferenceManager.getDefaultSharedPreferences(this).getBoolean(key, false)
    }

    fun putIntDataInPreferences(key: String, value: Int?) {
        PreferenceManager.getDefaultSharedPreferences(this).edit().putInt(key, value!!).apply()
    }

    fun getIntDataFromPreferences(key: String): Int {
        return PreferenceManager.getDefaultSharedPreferences(this).getInt(key, -1)
    }

    fun putFloatDataInPreferences(key: String, value: Float?) {
        PreferenceManager.getDefaultSharedPreferences(this).edit().putFloat(key, value!!).apply()
    }

    fun getFloatDataFromPreferences(key: String): Float {
        return PreferenceManager.getDefaultSharedPreferences(this).getFloat(key, -1f)
    }

    fun processError(errorMessage: String?, exception: Exception?, statusCode: Int) {
        when (statusCode) {
            -1 -> {
                if (exception is UnknownHostException) {
                    onInfo(getString(R.string.info_internet_error))
                } else if (exception is SocketTimeoutException) {
                    onInfo(getString(R.string.info_timeout_exception_error))
                }
            }
            401 -> {
                suspendOnInfo(
                    resources.getString(R.string.app_name),
                    errorMessage
                )
            }
            Constants.UNAUTHORIZED -> {
                suspendOnInfo(
                    resources.getString(R.string.app_name),
                    errorMessage
                )
            }

            else -> {
                if (!errorMessage.isNullOrEmpty()) {
                    onInfo(errorMessage)
                } else if (exception?.localizedMessage != null) {
                    onInfo(exception.localizedMessage)
                }
            }
        }
    }

    fun changeFocus(editText: EditText, icEmail: Int, icEmailDisable: Int) {
        editText.onFocusChangeListener = View.OnFocusChangeListener { view, b ->
            if (b) {
                // do something when edit text get focus
                editText.background = ContextCompat.getDrawable(this, R.drawable.editext_bg)
                editText.setCompoundDrawablesWithIntrinsicBounds(icEmail, 0, 0, 0);

            } else {
                // do something when edit text lost focus
                if (!editText.text.isNullOrEmpty()) {
                    editText.background = ContextCompat.getDrawable(this, R.drawable.editext_bg)
                    editText.setCompoundDrawablesWithIntrinsicBounds(icEmail, 0, 0, 0);
                } else {
                    editText.background =
                        ContextCompat.getDrawable(this, R.drawable.editext_bg_default)
                    editText.setCompoundDrawablesWithIntrinsicBounds(icEmailDisable, 0, 0, 0);
                }

            }
        }
    }



    fun showSoftUpdate() {
        runOnUiThread {
            App.softUpdateAvailConsume = true
            getAlertDialogBuilder(getString(R.string.app_name), getString(R.string.soft_update_msg))
                .setPositiveButton(getString(R.string.yes)) { dialogInterface, i ->
                    dialogInterface.dismiss()
                    App.softUpdateAvailConsume = false
                    try {
                        switchActivity(
                            Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse("market://details?id=$packageName")
                            )
                        )
                    } catch (anfe: ActivityNotFoundException) {
                        switchActivity(
                            Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse("https://play.google.com/store/apps/details?id=$packageName")
                            )
                        )
                    }
                }
                .setNegativeButton(getString(R.string.no)) { dialogInterface, i ->
                    App.softUpdateDisable = true
                    dialogInterface.dismiss()

                }.show()
        }
    }


    fun showForceUpdate(message: String) {
        runOnUiThread {
            getAlertDialogBuilder(getString(R.string.app_name), message)
                .setPositiveButton(getString(R.string.update)) { dialogInterface, i ->
                    dialogInterface.dismiss()
                    try {
                        switchActivity(
                            Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse("market://details?id=$packageName")
                            )
                        )
                    } catch (anfe: ActivityNotFoundException) {
                        switchActivity(
                            Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse("https://play.google.com/store/apps/details?id=$packageName")
                            )
                        )
                    }
                }.setCancelable(false).show()
        }
    }

    fun showMaintenanceMode(message: String) {
        onInfo(message)
    }

    fun selectImageFromGalleryOrClickImageWithCamera(
        shouldCropImage: Boolean,
        aspectRationX: Int,
        aspectRationY: Int,
        imagePickRequest: Int
    ) {
        Utils.hideKeyboard(this);
        this.shouldCropImage = shouldCropImage
        this.aspectRationX = aspectRationX;
        this.aspectRationY = aspectRationY;
        this.imagePickRequest = imagePickRequest
        validateAspectsRatios()
        var myAlertDialog: AlertDialog.Builder = AlertDialog.Builder(this);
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
                    this,
                    Manifest.permission.READ_EXTERNAL_STORAGE
                ) != PackageManager.PERMISSION_GRANTED) ||
                (ActivityCompat.checkSelfPermission(
                    this,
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
        if (intent.resolveActivity(getPackageManager()) != null) {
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
                    this,
                    Manifest.permission.CAMERA
                ) != PackageManager.PERMISSION_GRANTED ||
                (ActivityCompat.checkSelfPermission(
                    this,
                    Manifest.permission.WRITE_EXTERNAL_STORAGE
                ) != PackageManager.PERMISSION_GRANTED)
            ) {
                requestPermissions(
                    Constants.PERMISSIONS_CAMERA,
                    Constants.PERMISSIONS_REQUEST_CAMERA_IMAGE
                );
            } else {
             //   actionCameraToClickImage();
            }
        } else {
         //   actionCameraToClickImage();
        }
    }

    /*To pic image from camera*/
    private fun actionCameraToClickImage() {

        mCameraImageUri = Utils.getOutputMediaFileUri(this)
        if (mCameraImageUri != null) {
            var intent: Intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.N) {
                intent.putExtra(MediaStore.EXTRA_OUTPUT, mCameraImageUri);
            } else {
                var file: File = File(mCameraImageUri!!.getPath());
                val photoUri: Uri = FileProvider.getUriForFile(
                    getApplicationContext(),
                    getPackageName() + ".provider",
                    file
                )
                intent.putExtra(MediaStore.EXTRA_OUTPUT, photoUri)
            }

            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivityForResult(intent, CAMERA_IMAGE_REQUEST);
                startAct(this)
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
                    this,
                    Manifest.permission.READ_EXTERNAL_STORAGE
                ) != PackageManager.PERMISSION_GRANTED) ||
                (ActivityCompat.checkSelfPermission(
                    this,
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
                        Utils.getRealPathFromURI_2(this, mCameraImageUri!!)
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
                var cR: ContentResolver = getContentResolver()
                var selectedMediaUri: Uri = data!!.getData()!!
                var type: String = cR.getType(selectedMediaUri)!!
                if (type.contains("image")) {
                    switchActivity(
                        Intent(
                            this,
                            GalleryImagePreviewActivity::class.java
                        ).putExtra(Constants.INTENT_KEY_DATA, data.data.toString()).putExtra(
                            Constants.INTENT_KEY_DATA_TWO, true
                        ), GALLERY_IMAGE_AND_VIDEO_PREVIEW_REQUEST
                    )

                }
            }

            GALLERY_IMAGE_AND_VIDEO_PREVIEW_REQUEST -> {
                if (resultCode == Activity.RESULT_OK) {
                    var cR: ContentResolver = getContentResolver();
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

            mSelectedUploadImage.imageFilePath = Utils.getRealPathFromURI_2(this, uri);
            var rotation: Int = ExifUtil.getExifRotation(mSelectedUploadImage.imageFilePath);

            mSelectedUploadImage.bitmap =
                MediaStore.Images.Media.getBitmap(getContentResolver(), uri);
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
            var outFile: File? = Utils.getOutputMediaFile(this);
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
                                    this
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
            val nagDialog = Dialog(this, R.style.dialogTheme)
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
            PERMISSIONS_REQUEST_GALLERY -> {
                // If request is cancelled, the result arrays are empty.
                if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    if ((ActivityCompat.checkSelfPermission(
                            this,
                            Manifest.permission.READ_EXTERNAL_STORAGE
                        ) == PackageManager.PERMISSION_GRANTED) ||
                        (ActivityCompat.checkSelfPermission(
                            this,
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
            PERMISSIONS_REQUEST_CAMERA_IMAGE -> {
                if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    if (ActivityCompat.checkSelfPermission(
                            this,
                            Manifest.permission.CAMERA
                        ) == PackageManager.PERMISSION_GRANTED ||
                        (ActivityCompat.checkSelfPermission(
                            this,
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



    override fun onResume() {
        super.onResume()
        /*if (Utils.isNetworkAvailableWithoutMessage(this)) {
            if (internetAlertDialog.isShowing) {
                internetAlertDialog.dismiss()
            }
        } else {
            if (ReadyNGoApp.currentActivity !is SplashActivity) {
                internetDialogShow()
            }
        }*/
    }

    fun internetDialogShow() {
        internetAlertDialog.show()
        val btnRetry = internetAlertDialog.findViewById<TextView>(R.id.btnRetry) as TextView
        val lp = WindowManager.LayoutParams()
        lp.copyFrom(internetAlertDialog.window?.attributes)
        lp.width = WindowManager.LayoutParams.MATCH_PARENT
        lp.height = WindowManager.LayoutParams.MATCH_PARENT
        internetAlertDialog.window?.attributes = lp
        btnRetry.setOnClickListener(View.OnClickListener {
            if (Utils.isNetworkAvailableWithoutMessage(this)) {
                internetAlertDialog.dismiss()
            }
        })
    }

    fun internetDialogDismiss() {
        if (internetAlertDialog.isShowing) {
            internetAlertDialog.dismiss()
        }
    }

    fun hideCustomDialog() {
        if (::dialogCustomAlert.isInitialized && dialogCustomAlert.isShowing) {
            dialogCustomAlert.dismiss()
        }
    }


    fun gpsDialogShow() {
        GPSAlertDialog.show()
        val btnRetry = GPSAlertDialog.findViewById<TextView>(R.id.btnRetry) as TextView
        val lp = WindowManager.LayoutParams()
        lp.copyFrom(GPSAlertDialog.window?.attributes)
        lp.width = WindowManager.LayoutParams.MATCH_PARENT
        lp.height = WindowManager.LayoutParams.MATCH_PARENT
        GPSAlertDialog.window?.attributes = lp
        btnRetry.setOnClickListener(View.OnClickListener {
            if (Utils.locationEnabled(this)) {
                GPSAlertDialog.dismiss()
            }
        })
    }

    fun gpsDialogDismiss() {
        if (GPSAlertDialog.isShowing) {
            GPSAlertDialog.dismiss()
        }
    }

    fun enableKioskMode(){
        window.decorView.systemUiVisibility = (View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                or View.SYSTEM_UI_FLAG_FULLSCREEN)
        val devicePolicyManager = getSystemService(Context.DEVICE_POLICY_SERVICE) as DevicePolicyManager
        val componentName = ComponentName(this, MyAdminReceiver::class.java)
        if (devicePolicyManager.isDeviceOwnerApp(packageName)) {
            devicePolicyManager.setLockTaskPackages(componentName, arrayOf(packageName))
        }
        startLockTask() // Start Kiosk Mode
    }
     fun hideSystemToast() {
        Handler(Looper.getMainLooper()).postDelayed({
            try {
                val toast = Toast.makeText(this, "", Toast.LENGTH_SHORT)
                toast.cancel() // Cancels any toast that might be shown
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }, 50) // Small delay to override system toast
    }

    override fun onDestroy() {
        super.onDestroy()

        // Stop App Pinning
        stopLockTask()

        // Hide the default "App unpinned" toast
        hideSystemToast()
    }

}



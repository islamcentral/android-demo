package com.goraqt.utils


import android.annotation.SuppressLint
import android.app.Activity
import android.content.*
import android.graphics.*
import android.graphics.drawable.ColorDrawable
import android.location.LocationManager
import android.media.ExifInterface
import android.net.ConnectivityManager
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.preference.PreferenceManager
import android.provider.MediaStore
import android.provider.Settings
import android.text.*
import android.util.DisplayMetrics
import android.util.Log
import android.view.View
import android.view.WindowManager
import android.view.inputmethod.InputMethodManager
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.widget.AppCompatTextView
import com.google.gson.GsonBuilder
import com.goraqt.App
import com.goraqt.R
import okhttp3.*
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.io.*
import java.text.DecimalFormat
import java.util.*
import java.util.concurrent.TimeUnit

class Utils {

    companion object {
        private lateinit var dialogCustomAlert: AlertDialog
        private lateinit var dialogBuilderCustomAlert: AlertDialog.Builder
        var activityList = ArrayList<Activity?>()
        val decimalFormat = DecimalFormat("0.0")


        /*This method is use to show toast*/
        fun toast(message: String, context: Context) {
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
        }

        fun locationEnabled(context: Context): Boolean {
            val locationManager =
                context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
            return locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)
        }


        /*This method is use to hide or close keyboard*/
        fun hideKeyboard(activity: Activity?) {
            var view = activity!!.getWindow().getCurrentFocus();
            var imm: InputMethodManager =
                activity.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            if (view != null) {
                imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
            } else {
                imm.hideSoftInputFromWindow(
                    if (null == activity.getCurrentFocus()) null else activity.getCurrentFocus()!!
                        .getWindowToken(),
                    InputMethodManager.HIDE_NOT_ALWAYS
                )
            }
        }

        /* Check internet connectivity */
        fun isNetworkAvailable(context: Context): Boolean {
            val connectivityManager =
                context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
            val activeNetworkInfo = connectivityManager.activeNetworkInfo
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected) {
                return true
            } else {
                //toast(context.resources.getString(R.string.you_do_not_have_active_internet_connection), context)

                customOnInfo(
                    context.resources.getString(R.string.you_do_not_have_active_internet_connection),
                    context.resources.getString(R.string.ok),
                    context
                )
                return false
            }
        }

        /* Check internet connectivity */
        fun isNetworkAvailableWithoutMessage(context: Context): Boolean {
            val connectivityManager =
                context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
            val activeNetworkInfo = connectivityManager.activeNetworkInfo
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected) {
                return true
            } else {
                return false
            }
        }

        /* Check internet connectivity */
        fun isNetworkAvailableWithOrWithoutMessage(
            context: Context,
            showMessage: Boolean
        ): Boolean {
            val connectivityManager =
                context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
            val activeNetworkInfo = connectivityManager.activeNetworkInfo
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected) {
                return true
            } else {
                if (showMessage) {
                    customOnInfo(
                        context.resources.getString(R.string.you_do_not_have_active_internet_connection),
                        context.resources.getString(R.string.ok),
                        context
                    )
                }
                return false
            }
        }

        private fun customOnInfo(message: String?, buttonName: String, context: Context) {
            if (App.currentActivity != null) {
                dialogBuilderCustomAlert =
                    AlertDialog.Builder(
                        App.currentActivity!!,
                        R.style.dialog_theme
                    )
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

                val fontRegular = Typeface.createFromAsset(
                    App.currentActivity!!.assets,
                    "fonts/" + App.currentActivity!!.resources.getString(R.string.font_regular)
                )

                val btnLeave = dialogCustomAlert.findViewById<TextView>(R.id.btnLeave) as TextView;
                btnLeave.text = buttonName
                val tvAlertMessage =
                    dialogCustomAlert.findViewById<AppCompatTextView>(R.id.tvAlertMessage) as AppCompatTextView;
                tvAlertMessage.text = message
                tvAlertMessage.setTypeface(fontRegular)
                btnLeave.setTypeface(fontRegular)
                btnLeave.setOnClickListener(View.OnClickListener {
                    dialogCustomAlert.dismiss()
                })
            }
        }


        @SuppressLint("HardwareIds")
        fun getRetrofit(context: Context): Retrofit {
            val builder = OkHttpClient.Builder()
            builder.connectTimeout(1, TimeUnit.MINUTES)
                .writeTimeout(5, TimeUnit.MINUTES)
                .readTimeout(5, TimeUnit.MINUTES)
                .connectionPool(ConnectionPool(0, 5 * 60 * 1000, TimeUnit.SECONDS))
                .addInterceptor(object : NetworkUtility.KotlinDemoInterceptor() {
                    @Throws(IOException::class)
                    override fun intercept(chain: Interceptor.Chain): Response {
                        var request = chain.request()
                        request = request.newBuilder()
                            .addHeader("device-id", Build.MANUFACTURER)
//                            .addHeader("accept-version", BuildConfig.VERSION_NAME)
                            .addHeader("accept-version", "1.0")
                            .build()
                        Log.d("Headers", request.headers.toString())
                        val response = chain.proceed(request)
                        Log.d("Response Headers", response.headers.toString())
                        if (response != null && (response.header("maintenance_mode", "false")
                                .equals("true")) && App.currentActivity != null
                        ) {
                            App.currentActivity?.runOnUiThread {
                                try {
                                    App.currentActivity?.showMaintenanceMode(
                                        context.getString(
                                            R.string.under_maintenance
                                        )
                                    )
                                } catch (ex: Exception) {
                                    ex.printStackTrace()
                                }

                            }
                        } else if (response != null && (response.header("force_update", "false")
                                .equals("true") || response.header("soft_update", "false")
                                .equals("true"))
                        ) {
                            if (response.header("force_update", "false").equals("true")) {
                                App.currentActivity?.showForceUpdate(context.getString(R.string.force_update_msg))
                            } else if (response.header("soft_update", "false")
                                    .equals("true") && !App.softUpdateDisable
                            ) {
                                App.currentActivity?.showSoftUpdate()
                            }
                        }


                        return response
                    }
                })

            val httpLoggingInterceptor = HttpLoggingInterceptor()
            httpLoggingInterceptor.level = HttpLoggingInterceptor.Level.BODY
            builder.addInterceptor(httpLoggingInterceptor)
            val gson = GsonBuilder().create()
            val okHttpClient = builder.build()
            return Retrofit.Builder().client(okHttpClient)
                .baseUrl(Constants.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create(gson))
                .build()

        }

        @JvmStatic
        fun req_width(neededWidth: Int, activity: Context): Int {
            val displaymetrics = DisplayMetrics()
            scanForActivity(activity)!!.getWindowManager().getDefaultDisplay()
                .getMetrics(displaymetrics)
            val width = displaymetrics.widthPixels
            return width * neededWidth / 100

        }


        fun getToken(context: Context): String? {
            return PreferenceManager.getDefaultSharedPreferences(context)
                .getString(Constants.PREFERENCE_KEY_USER_TOKEN, "")
        }

        @JvmStatic
        fun getCurrentTimezoneOffset(): String {
            val timezone = TimeZone.getDefault()
            val calendar = GregorianCalendar.getInstance(timezone)
            val offsetInMillis = timezone.getOffset(calendar.timeInMillis)
            var offset = (offsetInMillis / 60000).toString()
            offset = (if (offsetInMillis >= 0) "+" else "") + offset
            return offset
        }



        private fun scanForActivity(cont: Context?): Activity? {
            if (cont == null)
                return null
            else if (cont is Activity)
                return cont
            else if (cont is ContextWrapper)
                return scanForActivity(cont.baseContext)

            return null
        }

        /*Method is use to disable space in edit text*/
        fun getEditTextFilterSpace(): InputFilter {
            return InputFilter { source, start, end, dest, dstart, dend ->
                for (i in start until end) {
                    if (Character.isWhitespace(source[i])) {
                        return@InputFilter ""
                    }
                }
                null
            }
        }

        /*get Output Media FileUri*/
        fun getOutputMediaFileUri(context: Context): Uri? {
            var file: File? = getOutputMediaFile(context);
            if (file != null)
                return Uri.fromFile(file);
            else
                return null;
        }


        /*
                imageFile = new File(Env.currentActivity.getFilesDir(), "funedulearn" + System.currentTimeMillis() + ".jpg");
                outputFileUri = Uri.fromFile(imageFile);
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                    outputFileUri = FileProvider.getUriForFile(Env.currentActivity, Env.currentActivity.getApplicationContext().getPackageName() + ".provider", imageFile);
                } else {
                    outputFileUri = Uri.fromFile(imageFile);
                }*/
        /*get Output Media FileUri*/
        fun getOutputMediaFile(context: Context): File? {
            var mediaFile: File =
                File(context.getFilesDir(), "telemed" + System.currentTimeMillis() + ".jpg");
            return mediaFile;
        }

        fun getRealPathFromURI_2(context: Context, contentURI: Uri): String {
            try {
                var result: String;
                var data = arrayOf(MediaStore.Images.Media.DATA);
                val cursor = context.contentResolver.query(contentURI, data, null, null, null)

                if (cursor == null) {
                    result = contentURI.getPath()!!;
                } else {
                    cursor.moveToFirst();
                    var idx: Int = cursor.getColumnIndex(MediaStore.Images.Media.DATA);
                    result = cursor.getString(idx);
                    cursor.close();
                }
                return result;
            } catch (e: Exception) {
                e.printStackTrace()
                return ""
            }
        }

        /*==============================Compress Image==================================================*/

        /*This method  is use to compress or reduce size of image*/
        fun compressImage(imageUri: String, context: Context): Bitmap {

            val filePath = getRealPathFromURI(imageUri, context)
            var scaledBitmap: Bitmap? = null

            val options = BitmapFactory.Options()

            //      by setting this field as true, the actual bitmap pixels are not loaded in the memory. Just the bounds are loaded. If
            //      you try the use the bitmap here, you will get null.
            options.inJustDecodeBounds = true
            var bmp = BitmapFactory.decodeFile(filePath, options)

            var actualHeight = options.outHeight
            var actualWidth = options.outWidth

            //      max Height and width values of the compressed image is taken as 816x612

            val maxHeight = 816.0f
            val maxWidth = 612.0f
            var imgRatio = (actualWidth / actualHeight).toFloat()
            val maxRatio = maxWidth / maxHeight

            //      width and height values are set maintaining the aspect ratio of the image

            if (actualHeight > maxHeight || actualWidth > maxWidth) {
                if (imgRatio < maxRatio) {
                    imgRatio = maxHeight / actualHeight
                    actualWidth = (imgRatio * actualWidth).toInt()
                    actualHeight = maxHeight.toInt()
                } else if (imgRatio > maxRatio) {
                    imgRatio = maxWidth / actualWidth
                    actualHeight = (imgRatio * actualHeight).toInt()
                    actualWidth = maxWidth.toInt()
                } else {
                    actualHeight = maxHeight.toInt()
                    actualWidth = maxWidth.toInt()

                }
            }

            //      setting inSampleSize value allows to load a scaled down version of the original image

            options.inSampleSize = calculateInSampleSize(options, actualWidth, actualHeight)

            //      inJustDecodeBounds set to false to load the actual bitmap
            options.inJustDecodeBounds = false

            //      this options allow android to claim the bitmap memory if it runs low on memory
            options.inPurgeable = true
            options.inInputShareable = true
            options.inTempStorage = ByteArray(16 * 1024)

            try {
                //          load the bitmap from its path
                bmp = BitmapFactory.decodeFile(filePath, options)
            } catch (exception: OutOfMemoryError) {
                exception.printStackTrace()

            }

            try {
                scaledBitmap =
                    Bitmap.createBitmap(actualWidth, actualHeight, Bitmap.Config.ARGB_8888)
            } catch (exception: OutOfMemoryError) {
                exception.printStackTrace()
            }

            val ratioX = actualWidth / options.outWidth.toFloat()
            val ratioY = actualHeight / options.outHeight.toFloat()
            val middleX = actualWidth / 2.0f
            val middleY = actualHeight / 2.0f

            val scaleMatrix = Matrix()
            scaleMatrix.setScale(ratioX, ratioY, middleX, middleY)

            val canvas = Canvas(scaledBitmap!!)
            canvas.setMatrix(scaleMatrix)
            canvas.drawBitmap(
                bmp,
                middleX - bmp.width / 2,
                middleY - bmp.height / 2,
                Paint(Paint.FILTER_BITMAP_FLAG)
            )

            //      check the rotation of the image and display it properly
            val exif: ExifInterface
            try {
                exif = ExifInterface(filePath)

                val orientation = exif.getAttributeInt(
                    ExifInterface.TAG_ORIENTATION, 0
                )
                Log.d("EXIF", "Exif: " + orientation)
                val matrix = Matrix()
                if (orientation == 6) {
                    matrix.postRotate(90f)
                    Log.d("EXIF", "Exif: " + orientation)
                } else if (orientation == 3) {
                    matrix.postRotate(180f)
                    Log.d("EXIF", "Exif: " + orientation)
                } else if (orientation == 8) {
                    matrix.postRotate(270f)
                    Log.d("EXIF", "Exif: " + orientation)
                }
                scaledBitmap = Bitmap.createBitmap(
                    scaledBitmap, 0, 0,
                    scaledBitmap.width, scaledBitmap.height, matrix,
                    true
                )
            } catch (e: IOException) {
                e.printStackTrace()
            }

            var out: FileOutputStream? = null
            val filename = getFilename()
            try {
                out = FileOutputStream(filename)

                //          write the compressed bitmap at the destination specified by filename.
                scaledBitmap!!.compress(Bitmap.CompressFormat.JPEG, 100, out)

            } catch (e: FileNotFoundException) {
                e.printStackTrace()
            }

            return scaledBitmap!!

        }

        private fun getRealPathFromURI(contentURI: String, context: Context): String {
            val contentUri = Uri.parse(contentURI)
            val cursor = context.contentResolver.query(contentUri, null, null, null, null)
            if (cursor == null) {
                return contentUri.path!!
            } else {
                cursor.moveToFirst()
                val index = cursor.getColumnIndex(MediaStore.Images.ImageColumns.DATA)
                return cursor.getString(index)
            }
        }

        fun calculateInSampleSize(
            options: BitmapFactory.Options,
            reqWidth: Int,
            reqHeight: Int
        ): Int {
            val height = options.outHeight
            val width = options.outWidth
            var inSampleSize = 1

            if (height > reqHeight || width > reqWidth) {
                val heightRatio = Math.round(height.toFloat() / reqHeight.toFloat())
                val widthRatio = Math.round(width.toFloat() / reqWidth.toFloat())
                inSampleSize = if (heightRatio < widthRatio) heightRatio else widthRatio
            }
            val totalPixels = (width * height).toFloat()
            val totalReqPixelsCap = (reqWidth * reqHeight * 2).toFloat()
            while (totalPixels / (inSampleSize * inSampleSize) > totalReqPixelsCap) {
                inSampleSize++
            }

            return inSampleSize
        }

        fun getFilename(): String {
            val file =
                File(Environment.getExternalStorageDirectory().path, Constants.IMAGE_DIRECTORY_NAME)
            if (!file.exists()) {
                file.mkdirs()
            }
            return file.absolutePath + "/" + System.currentTimeMillis() + ".jpg"
        }

        // Method to save an bitmap to a file
        fun bitmapToFile(bitmap: Bitmap, context: Context): File {
            // Get the context wrapper
            val wrapper = ContextWrapper(context)

            // Initialize a new file instance to save bitmap object
            var file = wrapper.getDir("Images", Context.MODE_PRIVATE)
            file = File(file, "${UUID.randomUUID()}.jpg")

            try {
                // Compress the bitmap and save in jpg format
                val stream: OutputStream = FileOutputStream(file)
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream)
                stream.flush()
                stream.close()
            } catch (e: IOException) {
                e.printStackTrace()
            }

            // Return the saved bitmap uri
            return file
        }

        fun getImageKeyForAmazon(
            file: File,
            contentResolver: ContentResolver,
            context: Context
        ): String {
            val android_id = Settings.Secure.getString(contentResolver, Settings.Secure.ANDROID_ID)
            val timeStamp = "" + Calendar.getInstance().getTimeInMillis();
            val fileName =
                context.getString(R.string.app_name) + "_" + android_id + "_" + timeStamp + "_" + file.name
            val finalName = fileName.replace(" ", "")
            return finalName
        }

        @JvmStatic
        fun putStringDataInPreferences(key: String, value: String?, activity: Context?) {
            PreferenceManager.getDefaultSharedPreferences(activity).edit().putString(key, value)
                .apply()
        }

        @JvmStatic
        fun getStringDataFromPreferences(key: String, activity: Context?): String {
            return PreferenceManager.getDefaultSharedPreferences(activity).getString(key, "")
                .toString()
        }

        fun getScreenDisplay(context: Activity?) {
            val displayMetrics = DisplayMetrics()
            context?.windowManager?.defaultDisplay?.getMetrics(displayMetrics)

            val width = displayMetrics.widthPixels
            val height = displayMetrics.heightPixels
            val density = displayMetrics.density
            val densityDpi = displayMetrics.densityDpi
            Log.d("ScreenInfo", "Resolution: ${width}x${height}")
            Log.d("ScreenInfo", "Density: $density, DPI: $densityDpi")

        }

        /*@SuppressLint("UnspecifiedImmutableFlag", "NotificationPermission")
        @JvmStatic
        fun sendNotification(title: String?, remoteMessage: RemoteMessage?, context: Context) {
            val channelId = context.getString(R.string.default_notification_channel_id)
            val channelName = context.getString(R.string.app_name)
            val intent = Intent(context, SplashActivity::class.java)
            if (remoteMessage != null) {
                val b = Bundle()
                b.putString("utcTime", remoteMessage.getData().get("utcTime"))
                b.putString("type", remoteMessage.getData().get("type"))
                b.putString("appointment", remoteMessage.getData().get("appointment"))
                intent.putExtras(b)
            }
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
            val pendingIntent =
                PendingIntent.getActivity(
                    context,
                    System.currentTimeMillis().toInt(),
                    intent,
                    PendingIntent.FLAG_ONE_SHOT
                )
            val defaultSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
            val notificationBuilder = NotificationCompat.Builder(context, channelId)
                .setSmallIcon(R.mipmap.ic_launcher_round)
                .setContentTitle(title)
                .setContentText(remoteMessage?.notification!!.body)
                .setAutoCancel(true)
                .setSound(defaultSoundUri)
                .setColor(ContextCompat.getColor(context, R.color.colorPrimary))
                .setContentIntent(pendingIntent)
            val notificationManager =
                context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val attributes = AudioAttributes.Builder()
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .setUsage(AudioAttributes.USAGE_ALARM)
                    .build()
                val channel = NotificationChannel(
                    channelId,
                    channelName,
                    NotificationManager.IMPORTANCE_HIGH
                )
                channel.description = "used to show notification"
                channel.enableLights(true)
                channel.enableVibration(true)
                channel.setSound(defaultSoundUri, attributes) // This is IMPORTANT
                notificationManager.createNotificationChannel(channel)
            }
            notificationManager.notify(
                System.currentTimeMillis().toInt(),
                notificationBuilder.build()
            )
        }*/

    }


}
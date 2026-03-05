package com.goraqt.utils

import android.Manifest


object Constants {

    //Development  Environment
    const val BASE_URL = "https://constantinfo.net" // BASE URL
    const val MAIN_URL = BASE_URL + ":20402/" // AUTH(login signup url)


    //Image base url
    const val IMAGE_BASE_URL = "https://readyngo-dev.s3.amazonaws.com/"

    const val FIGMA_BASE_URL =
        "https://www.figma.com/proto/UP2pJ4i5M3JGZZ4U8YYV4t/GoRaqt-Kiosk-UI-FullHD?node-id=2827-12981&t=C1lGrxOgEQlcSAKi-1&scaling=scale-down&content-scaling=fixed&page-id=2416%3A916&starting-point-node-id=2416%3A3643"
    const val FIGMA_BASE_URL_KIOSK =
        "https://www.figma.com/proto/UP2pJ4i5M3JGZZ4U8YYV4t/GoRaqt-Kiosk-UI-FullHD?page-id=2416%3A916&node-id=2416-3643&viewport=-8252%2C2924%2C0.13&t=d3pDHApuuXO3VT0W-1&scaling=scale-down&content-scaling=fixed&starting-point-node-id=2416%3A3643"

    /*Headers*/
    const val languageHeader = "Accept-Language"
    const val authorizationHeader = "Authorization"
    const val OS = "android"
    const val VERSION = "1.0.0"

    const val PRIVACY_POLICY = "privacy_policy"
    const val TERMS_CONDITIONS = "terms_and_conditions"
    const val ABOUT_US = "about-us"


    const val VIDEO_TIME = 45000L



    /*Miscellaneous*/
    const val FORMATE_dd_MMMM_yyyy: String = "dd MMMM yyyy"
    const val FORMATE_MMMM_yyyy: String = "MMMM yyyy"

    //for now the app will be available only in india
    const val countryCode: String = "+91"

    //static device token
    const val staticToken: String = "static_device_token"


    /*Date time format*/
    const val DATE_FORMAT_dd_MMM = "dd MMM"
    const val DATE_FORMAT_dd_MMM_yyyy = "dd MMM yyyy"

    @JvmStatic
    val DATE_FORMAT_dd_MMM_yyyy_HH_MM_A = "dd MMM yyyy hh:mm a"
    const val DATE_FORMAT_dd_MMM_yyyy_HH_MM = "dd MMM yyyy, hh:mm"

    @JvmStatic
    val DATE_FORMAT_HH_MM_A = "hh:mm a"

    @JvmStatic
    val DATE_FORMAT_yyyy_mm_dd = "yyyy-MM-dd"
    const val DATE_FORMAT_dd_MMM_HH_MM_A = "dd MMM, HH:mm"

    /*    @JvmStatic
        val DATE_FORMAT_hh_mm = "hh:mm"*/
    @JvmStatic
    val DATE_FORMAT_dd_MM_yy = "dd/MM/yy"

    @JvmStatic
    val DATE_FORMAT_HH_mm = "HH:mm"

    @JvmStatic
    val DATE_FORMAT_MMM_dd_yyyy = "MMM dd, yyyy"

    @JvmStatic
    val DATE_FORMAT_dd_MM = "dd/MM"

    @JvmStatic
    val DATE_FORMAT_MONGO_DB = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'"

    @JvmStatic
    val DATE_FORMAT_dd_MM_yyyy = "dd/MM/yyyy"

    @JvmStatic
    val DATE_FORMAT_dd_MMM_yy = "dd MMM yy"

    @JvmStatic
    val DATE_FORMAT_yyyy_mm_dd_ = "yyyy/MM/dd"

    @JvmStatic
    val DATE_FORMAT_EEEE_dd_MMMM_yyyy = "EEEE, dd MMMM yyyy"/* @JvmStatic
     val DATE_FORMAT_HH_MM = "HH:MM"*/

    @JvmStatic
    val DATE_FORMAT_dd_MMM_yyyy_ = "dd MMM yyyy"

    /*=========================================== Intent Keys =============================================================*/
    const val INTENT_KEY_DATA = "response"
    const val INTENT_KEY_DATA_TWO = "data_two"
    const val INTENT_KEY_DATA_THREE = "data_three"
    const val INTENT_KEY_DATA_FOUR = "data_four"
    const val INTENT_KEY_DATA_FIVE = "data_five"

    val CHECKOUT = "CHECKOUT"
    val RETURN = "RETURN"


    val IMAGE = "IMAGE"
    val CONTENT_IMAGE = "image/jpg"
    const val GOOGLE_PLACE_SUCCESS = "SUCCESS"
    const val SUCCESS = 200
    const val BAD_REQUEST = 400
    const val UNAUTHORIZED = 440
    const val NOT_FOUND = 404   //if any response which we request is not
    const val SERVER_ERROR = 500
    const val RELOAD_API = 403
    const val FORCE_LOGOUT = 440
    const val AUTOCOMPLETE_REQUEST_CODE = 200
    const val PREFERENCE_KEY_USER_ID = "user_id"
    const val PREFERENCE_KEY_DEVICE_TOKEN = "device_token"
    const val PREFERENCE_KEY_USER_TOKEN = "user_token"
    const val PREFERENCE_KEY_USER_IMAGE = "user_image"
    const val PREFERENCE_KEY_USER_RATING = "user_rating"
    const val PREFERENCE_KEY_USER_NAME = "user_name"
    const val PREFERENCE_KEY_USER_EMAIL = "user_email"
    const val PREFERENCE_KEY_USER_ROLE = "user_role"
    const val PREFERENCE_KEY_USER_DATA = "user_data"
    const val PREFERENCE_KEY_USER_LOGIN_TYPE = "login_type"
    const val PREFERENCE_KEY_USER_SOCIAL_TYPE = "social_type"
    val PREFERENCE_KEY_IS_LOGGED_IN = "is_user_logged_in"
    val PREFERENCE_KEY_PROFILE_UPDATE = "profile_update"
    val PREFERENCE_KEY_LOGIN_STEP = "login_step"
    const val PREFERENCE_KEY_USER_NOTIFICATION = "user_Notification"
    const val PREFERENCE_KEY_USER_LANGUAGE_CODE = "user_Language_code"
    const val PREFERENCE_KEY_USER_ONLINE = "user_Online"
    const val PREFERENCE_KEY_USER_Latitude = "user_Latitude"
    const val PREFERENCE_KEY_USER_Longitude = "user_Longitude"
    val IMAGE_DIRECTORY_NAME = "PlanetOnce";

    //static language code
    const val englishCode: String = "en"
    const val HongKongCode: String = "zh"
    var LANGUAGE_CODE: String = englishCode

    /*User permissions*/
    val PERMISSIONS_REQUEST_DOCUMENT = 20;
    val PERMISSIONS_REQUEST_CAMERA_IMAGE = 12;
    val PERMISSIONS_REQUEST_GALLERY = 13;
    var PERMISSIONS_STORAGE = arrayOf(
        Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE
    )

     const val BUTTON_NAME = "button_name";
    enum class Buttons {
        TRY, RESERVE, Purchase
    }
    val PERMISSIONS_CAMERA =
        arrayOf(Manifest.permission.CAMERA, Manifest.permission.WRITE_EXTERNAL_STORAGE);
}
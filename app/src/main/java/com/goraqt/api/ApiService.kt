package com.goraqt.api

import com.goraqt.api.request.SocialModel
import com.goraqt.api.request.UploadDocRequest
import com.goraqt.api.response.ImageUploadResponse
import com.goraqt.api.response.JsonArrayResponse
import com.goraqt.api.response.JsonObjectResponse
import com.goraqt.api.response.StaticPagesResponse
import com.goraqt.models.UserModel
import com.goraqt.utils.Constants
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query
import retrofit2.http.Url


interface ApiService {

    @POST(Constants.MAIN_URL + "resend-otp")
    @Headers(
        "Content-Type: application/json",
        "device-os: " + Constants.OS,
        "accept-language: en"
    )
    fun resendOTP(@Body requestBuilder: RequestBuilder): Call<JsonObjectResponse<UserModel>>


    @POST(Constants.MAIN_URL + "otp-verify/{path}")
    @Headers(
        "Content-Type: application/json",
        "device-os: " + Constants.OS,
        "accept-language: en"
    )
    fun verifyOTP(
        @Body requestBuilder: RequestBuilder,
        @Path("path") path: String?
    ): Call<JsonObjectResponse<UserModel>>

    @POST(Constants.MAIN_URL + "signup")
    @Headers(
        "Content-Type: application/json",
        "device-os: " + Constants.OS,
        "accept-language: en"
    )
    fun signUp(@Body requestBuilder: RequestBuilder): Call<JsonObjectResponse<UserModel>>

    @POST(Constants.MAIN_URL + "login")
    @Headers(
        "Content-Type: application/json",
        "device-os: " + Constants.OS,
        "accept-language: en"
    )
    fun login(@Body requestBuilder: RequestBuilder): Call<JsonObjectResponse<UserModel>>


    @POST(Constants.MAIN_URL + "social-login")
    @Headers(
        "Content-Type: application/json",
        "device-os: " + Constants.OS,
        "accept-language: en"
    )
    fun socialLogin(@Body model: SocialModel): Call<JsonObjectResponse<UserModel>>

    @POST(Constants.MAIN_URL + "reset-password")
    @Headers(
        "Content-Type: application/json",
        "device-os: " + Constants.OS,
        "accept-language: en"
    )
    fun resetPassword(@Body requestBuilder: RequestBuilder): Call<JsonObjectResponse<UserModel>>


    @POST(Constants.MAIN_URL + "forgot-password")
    @Headers(
        "Content-Type: application/json",
        "device-os: " + Constants.OS,
        "accept-language: en"
    )
    fun forgotPassword(@Body requestBuilder: RequestBuilder): Call<JsonObjectResponse<UserModel>>


    @PUT(Constants.MAIN_URL + "users/password")
    @Headers(
        "Content-Type: application/json",
        "device-os: " + Constants.OS,
        "accept-language: en"
    )
    fun changePassword(
        @Header("Authorization") token: String?,
        @Body requestBuilder: RequestBuilder
    ): Call<JsonObjectResponse<UserModel>>

    @GET(Constants.MAIN_URL + "toggle")
    @Headers(
        "Content-Type: application/json",
        "device-os: " + Constants.OS,
        "accept-language: en"
    )
    fun notification(
        @Header("Authorization") token: String?
    ): Call<JsonObjectResponse<UserModel>>

    @GET(Constants.MAIN_URL + "logout")
    @Headers(
        "Content-Type: application/json",
        "device-os: " + Constants.OS,
        "accept-language: en"
    )
    fun logout(
        @Header("Authorization") token: String?
    ): Call<JsonObjectResponse<UserModel>>


    @GET(Constants.MAIN_URL + "utils/upload-file")
    @Headers(
        "Content-Type: application/json",
        "device-os: " + Constants.OS,
        "accept-language: en"
    )
    fun profilePic(
        @Header("Authorization") token: String?,
        @Query("location") location: String?,
        @Query("type") type: String?,
        @Query("count") count: Int?
    ): Call<JsonArrayResponse<ImageUploadResponse>>

    @PUT
    fun uploadImageOnAmazon(@Url url: String, @Body image: RequestBody): Call<Void>


    @GET(Constants.MAIN_URL + "pages/{path}")
    @Headers(
        "Content-Type: application/json",
        "device-os: " + Constants.OS,
        "accept-language: en"
    )
    fun getStaticPage(
        @Header("Authorization") token: String?,
        @Path("path") path: String?,
    ): Call<JsonObjectResponse<StaticPagesResponse>>


    @GET(Constants.MAIN_URL + "my-profile")
    @Headers(
        "Content-Type: application/json",
        "device-os: " + Constants.OS,
        "accept-language: en"
    )
    fun getProfile(
        @Header("Authorization") token: String?
    ): Call<JsonObjectResponse<UserModel>>


    @GET(Constants.MAIN_URL + "media-upload")
    @Headers(
        "Content-Type: application/json",
        "device-os: " + Constants.OS,
        "accept-language: en"
    )
    fun imageURL(
        @Query("key") key: String?,
        @Query("type") type: String?
    ): Call<JsonObjectResponse<UserModel>>

    @POST(Constants.MAIN_URL + "my-profile")
    @Headers(
        "Content-Type: application/json",
        "device-os: " + Constants.OS,
        "accept-language: en"
    )
    fun updateProfile(@Header("Authorization") token: String?,@Body requestBuilder: RequestBuilder): Call<JsonObjectResponse<UserModel>>

    @POST(Constants.MAIN_URL + "change-password")
    @Headers(
        "Content-Type: application/json",
        "device-os: " + Constants.OS,
        "accept-language: en"
    )
    fun updatePassword(@Header("Authorization") token: String?,@Body requestBuilder: RequestBuilder): Call<JsonObjectResponse<UserModel>>


    @POST(Constants.MAIN_URL + "is-unique")
    @Headers(
        "Content-Type: application/json",
        "device-os: " + Constants.OS,
        "accept-language: en"
    )
    fun uniqueMobile(@Header("Authorization") token: String?,@Body requestBuilder: RequestBuilder): Call<JsonObjectResponse<UserModel>>

    @GET(Constants.MAIN_URL + "resend-otp-profile")
    @Headers(
        "Content-Type: application/json",
        "device-os: " + Constants.OS,
        "accept-language: en"
    )
    fun getOTPProfile(
        @Header("Authorization") token: String?
    ): Call<JsonObjectResponse<UserModel>>



    @POST(Constants.MAIN_URL + "otp-verify")
    @Headers(
        "Content-Type: application/json",
        "device-os: " + Constants.OS,
        "accept-language: en"
    )
    fun verifyOTPProfile(
        @Header("Authorization") token: String?, @Body requestBuilder: RequestBuilder
    ): Call<JsonObjectResponse<UserModel>>



    @POST(Constants.MAIN_URL + "vehicle-document")
    @Headers(
        "Content-Type: application/json",
        "device-os: " + Constants.OS,
        "accept-language: en"
    )
    fun uploadDoc(@Body requestBuilder: UploadDocRequest): Call<JsonObjectResponse<UserModel>>

}


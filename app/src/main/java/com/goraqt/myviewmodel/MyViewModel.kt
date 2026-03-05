package com.goraqt.myviewmodel

import android.app.Activity
import android.app.Application
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.goraqt.api.ApiCallback
import com.goraqt.api.ApiSingleTonCore
import com.goraqt.api.RequestBuilder
import com.goraqt.api.response.InternalStatus
import com.goraqt.api.response.JsonObjectResponse
import com.goraqt.api.response.Resource
import com.goraqt.api.response.ResourceWithData
import com.goraqt.models.MyExtraData
import com.goraqt.models.UserModel
import com.goraqt.utils.Utils
import okhttp3.Headers
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response


class MyViewModel(application: Application) : BaseViewModel(application) {

    var uploadImageOnAmazonObserver = MutableLiveData<ResourceWithData<Response<Void>>>()

    fun profileAPI(
        myActivity: Activity?
    ): LiveData<Resource<JsonObjectResponse<UserModel>>> {
        val liveData = MutableLiveData<Resource<JsonObjectResponse<UserModel>>>()
        liveData.value = Resource(internalStatus = InternalStatus.LOADING)
        ApiSingleTonCore.getInstance(getApplication()).apiService.getProfile(
            Utils.getToken(
                myActivity!!
            )
        )
            .enqueue(object : ApiCallback<JsonObjectResponse<UserModel>>() {
                override fun handleResponseData(
                    data: JsonObjectResponse<UserModel>?,
                    statusCode: Int,
                    headers: Headers?
                ) {
                    liveData.value = Resource(
                        internalStatus = InternalStatus.SUCCESS,
                        statusCode,
                        data!!,
                        headers = headers
                    )
                }

                override fun handleException(
                    ex: Exception,
                    statusCode: Int,
                    headers: Headers?,
                    message: String
                ) {
                    liveData.value =
                        Resource(
                            internalStatus = InternalStatus.ERROR,
                            statusCode = statusCode,
                            exception = ex,
                            headers = headers,
                            errorMessage = message
                        )
                }

            })
        return liveData
    }


    fun imageURLAPI(key: String, type: String): LiveData<Resource<JsonObjectResponse<UserModel>>> {
        val liveData = MutableLiveData<Resource<JsonObjectResponse<UserModel>>>()
        liveData.value = Resource(internalStatus = InternalStatus.LOADING)
        ApiSingleTonCore.getInstance(getApplication()).apiService.imageURL(key, type)
            .enqueue(object : ApiCallback<JsonObjectResponse<UserModel>>() {
                override fun handleResponseData(
                    data: JsonObjectResponse<UserModel>?,
                    statusCode: Int,
                    headers: Headers?
                ) {
                    liveData.value = Resource(
                        internalStatus = InternalStatus.SUCCESS,
                        statusCode,
                        data!!,
                        headers = headers
                    )
                }

                override fun handleException(
                    ex: Exception,
                    statusCode: Int,
                    headers: Headers?,
                    message: String
                ) {
                    liveData.value =
                        Resource(
                            internalStatus = InternalStatus.ERROR,
                            statusCode = statusCode,
                            exception = ex,
                            headers = headers,
                            errorMessage = message
                        )
                }

            })
        return liveData
    }



    fun uploadImageOnAmazonApi(
        url: String,
        file: RequestBody,
        showProgress: Boolean,
        extraData: MyExtraData
    ) {
        if (Utils.isNetworkAvailable(getApplication())) {
            hideKeyBoard.value = ""
            loading.value = showProgress

            ApiSingleTonCore.getInstance(getApplication()).apiService.uploadImageOnAmazon(url, file)
                .enqueue(object : Callback<Void> {
                    override fun onResponse(
                        call: Call<Void>,
                        response: Response<Void>
                    ) {
                        loading.value = false
                        uploadImageOnAmazonObserver.value =
                            ResourceWithData(response.code(), response, "", extraData)
                        extraData.fileUploadInterface?.onFileUploadSuccess(
                            ResourceWithData(
                                response.code(),
                                response,
                                "",
                                extraData
                            )
                        )
                    }

                    override fun onFailure(
                        call: Call<Void>,
                        t: Throwable
                    ) {
                        onFail(t.toString())
                    }
                })
        }
    }

    fun updateProfile(
        builder: RequestBuilder, myActivity : Activity
    ): LiveData<Resource<JsonObjectResponse<UserModel>>> {
        val liveData = MutableLiveData<Resource<JsonObjectResponse<UserModel>>>()
        liveData.value = Resource(internalStatus = InternalStatus.LOADING)
        ApiSingleTonCore.getInstance(getApplication()).apiService.updateProfile(Utils.getToken(
            myActivity
        ),builder)
            .enqueue(object : ApiCallback<JsonObjectResponse<UserModel>>() {
                override fun handleResponseData(
                    data: JsonObjectResponse<UserModel>?,
                    statusCode: Int,
                    headers: Headers?
                ) {
                    liveData.value = Resource(
                        internalStatus = InternalStatus.SUCCESS,
                        statusCode,
                        data!!,
                        headers = headers
                    )
                }

                override fun handleException(
                    ex: Exception,
                    statusCode: Int,
                    headers: Headers?,
                    message: String
                ) {
                    liveData.value =
                        Resource(
                            internalStatus = InternalStatus.ERROR,
                            statusCode = statusCode,
                            exception = ex,
                            headers = headers,
                            errorMessage = message
                        )
                }

            })
        return liveData
    }




    fun uniqueMobile(
        builder: RequestBuilder, myActivity : Activity
    ): LiveData<Resource<JsonObjectResponse<UserModel>>> {
        val liveData = MutableLiveData<Resource<JsonObjectResponse<UserModel>>>()
        liveData.value = Resource(internalStatus = InternalStatus.LOADING)
        ApiSingleTonCore.getInstance(getApplication()).apiService.uniqueMobile(Utils.getToken(
            myActivity
        ),builder)
            .enqueue(object : ApiCallback<JsonObjectResponse<UserModel>>() {
                override fun handleResponseData(
                    data: JsonObjectResponse<UserModel>?,
                    statusCode: Int,
                    headers: Headers?
                ) {
                    liveData.value = Resource(
                        internalStatus = InternalStatus.SUCCESS,
                        statusCode,
                        data!!,
                        headers = headers
                    )
                }

                override fun handleException(
                    ex: Exception,
                    statusCode: Int,
                    headers: Headers?,
                    message: String
                ) {
                    liveData.value =
                        Resource(
                            internalStatus = InternalStatus.ERROR,
                            statusCode = statusCode,
                            exception = ex,
                            headers = headers,
                            errorMessage = message
                        )
                }

            })
        return liveData
    }


    fun resendOTPApi(myActivity: Activity
    ): LiveData<Resource<JsonObjectResponse<UserModel>>> {
        val liveData = MutableLiveData<Resource<JsonObjectResponse<UserModel>>>()
        liveData.value = Resource(internalStatus = InternalStatus.LOADING)
        ApiSingleTonCore.getInstance(getApplication()).apiService.getOTPProfile(Utils.getToken(
            myActivity
        ))
            .enqueue(object : ApiCallback<JsonObjectResponse<UserModel>>() {
                override fun handleResponseData(
                    data: JsonObjectResponse<UserModel>?,
                    statusCode: Int,
                    headers: Headers?
                ) {
                    liveData.value = Resource(
                        internalStatus = InternalStatus.SUCCESS,
                        statusCode,
                        data!!,
                        headers = headers
                    )
                }

                override fun handleException(
                    ex: Exception,
                    statusCode: Int,
                    headers: Headers?,
                    message: String
                ) {
                    liveData.value =
                        Resource(
                            internalStatus = InternalStatus.ERROR,
                            statusCode = statusCode,
                            exception = ex,
                            headers = headers,
                            errorMessage = message
                        )
                }

            })
        return liveData
    }


    fun verifyOTPApi(
        builder: RequestBuilder, myActivity: Activity
    ): LiveData<Resource<JsonObjectResponse<UserModel>>> {
        val liveData = MutableLiveData<Resource<JsonObjectResponse<UserModel>>>()
        liveData.value = Resource(internalStatus = InternalStatus.LOADING)
        ApiSingleTonCore.getInstance(getApplication()).apiService.verifyOTPProfile(Utils.getToken(
            myActivity
        ),builder)
            .enqueue(object : ApiCallback<JsonObjectResponse<UserModel>>() {
                override fun handleResponseData(
                    data: JsonObjectResponse<UserModel>?,
                    statusCode: Int,
                    headers: Headers?
                ) {
                    liveData.value = Resource(
                        internalStatus = InternalStatus.SUCCESS,
                        statusCode,
                        data!!,
                        headers = headers
                    )
                }

                override fun handleException(
                    ex: Exception,
                    statusCode: Int,
                    headers: Headers?,
                    message: String
                ) {
                    liveData.value =
                        Resource(
                            internalStatus = InternalStatus.ERROR,
                            statusCode = statusCode,
                            exception = ex,
                            headers = headers,
                            errorMessage = message
                        )
                }

            })
        return liveData
    }
}
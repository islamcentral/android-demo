package com.goraqt.myviewmodel

import android.app.Activity
import android.app.Application
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.goraqt.api.ApiCallback
import com.goraqt.api.ApiSingleTonCore
import com.goraqt.api.RequestBuilder
import com.goraqt.api.request.SocialModel
import com.goraqt.api.request.UploadDocRequest
import com.goraqt.api.response.InternalStatus
import com.goraqt.api.response.JsonObjectResponse
import com.goraqt.api.response.Resource
import com.goraqt.models.UserModel
import com.goraqt.utils.Utils
import okhttp3.Headers


class UserViewModel(application: Application) : BaseViewModel(application) {


    fun signupApi(
        builder: RequestBuilder
    ): LiveData<Resource<JsonObjectResponse<UserModel>>> {
        val liveData = MutableLiveData<Resource<JsonObjectResponse<UserModel>>>()
        liveData.value = Resource(internalStatus = InternalStatus.LOADING)
        ApiSingleTonCore.getInstance(getApplication()).apiService.signUp(builder)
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
        builder: RequestBuilder, path: String
    ): LiveData<Resource<JsonObjectResponse<UserModel>>> {
        val liveData = MutableLiveData<Resource<JsonObjectResponse<UserModel>>>()
        liveData.value = Resource(internalStatus = InternalStatus.LOADING)
        ApiSingleTonCore.getInstance(getApplication()).apiService.verifyOTP(builder, path)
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

    fun reQuestOTPApi(
        builder: RequestBuilder
    ): LiveData<Resource<JsonObjectResponse<UserModel>>> {
        val liveData = MutableLiveData<Resource<JsonObjectResponse<UserModel>>>()
        liveData.value = Resource(internalStatus = InternalStatus.LOADING)
        ApiSingleTonCore.getInstance(getApplication()).apiService.resendOTP(builder)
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

    fun loginApi(
        builder: RequestBuilder
    ): LiveData<Resource<JsonObjectResponse<UserModel>>> {
        val liveData = MutableLiveData<Resource<JsonObjectResponse<UserModel>>>()
        liveData.value = Resource(internalStatus = InternalStatus.LOADING)
        ApiSingleTonCore.getInstance(getApplication()).apiService.login(builder)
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


    fun socialLoginApi(
        model: SocialModel
    ): LiveData<Resource<JsonObjectResponse<UserModel>>> {
        val liveData = MutableLiveData<Resource<JsonObjectResponse<UserModel>>>()
        liveData.value = Resource(internalStatus = InternalStatus.LOADING)
        ApiSingleTonCore.getInstance(getApplication()).apiService.socialLogin(model)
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


    fun forgotPasswordApi(
        builder: RequestBuilder
    ): LiveData<Resource<JsonObjectResponse<UserModel>>> {
        val liveData = MutableLiveData<Resource<JsonObjectResponse<UserModel>>>()
        liveData.value = Resource(internalStatus = InternalStatus.LOADING)
        ApiSingleTonCore.getInstance(getApplication()).apiService.forgotPassword(builder)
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

    fun resetPasswordApi(
        builder: RequestBuilder
    ): LiveData<Resource<JsonObjectResponse<UserModel>>> {
        val liveData = MutableLiveData<Resource<JsonObjectResponse<UserModel>>>()
        liveData.value = Resource(internalStatus = InternalStatus.LOADING)
        ApiSingleTonCore.getInstance(getApplication()).apiService.resetPassword(builder)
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

    fun notificationAPI(
        myActivity: Activity?
    ): LiveData<Resource<JsonObjectResponse<UserModel>>> {
        val liveData = MutableLiveData<Resource<JsonObjectResponse<UserModel>>>()
        liveData.value = Resource(internalStatus = InternalStatus.LOADING)
        ApiSingleTonCore.getInstance(getApplication()).apiService.notification(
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

    fun logoutAPI(
        myActivity: Activity?
    ): LiveData<Resource<JsonObjectResponse<UserModel>>> {
        val liveData = MutableLiveData<Resource<JsonObjectResponse<UserModel>>>()
        liveData.value = Resource(internalStatus = InternalStatus.LOADING)
        ApiSingleTonCore.getInstance(getApplication()).apiService.logout(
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

    fun changePasswordAPI(
        builder: RequestBuilder, myActivity: Activity
    ): LiveData<Resource<JsonObjectResponse<UserModel>>> {
        val liveData = MutableLiveData<Resource<JsonObjectResponse<UserModel>>>()
        liveData.value = Resource(internalStatus = InternalStatus.LOADING)
        ApiSingleTonCore.getInstance(getApplication()).apiService.updatePassword(Utils.getToken(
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




    fun uploadDocApi(
        builder: UploadDocRequest
    ): LiveData<Resource<JsonObjectResponse<UserModel>>> {
        val liveData = MutableLiveData<Resource<JsonObjectResponse<UserModel>>>()
        liveData.value = Resource(internalStatus = InternalStatus.LOADING)
        ApiSingleTonCore.getInstance(getApplication()).apiService.uploadDoc(builder)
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
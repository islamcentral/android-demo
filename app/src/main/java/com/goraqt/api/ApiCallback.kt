package com.goraqt.api

import com.google.gson.Gson
import com.goraqt.api.response.BaseResponse
import okhttp3.Headers
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response


//we using negative status code if request does not happen due to internet or similar connectivity issues
abstract class ApiCallback<T>() : Callback<T> {

    open val errorHandler: ApiErrorHandler = ApiErrorHandler()

    override fun onResponse(call: Call<T>, response: Response<T>) {
        val statusCode = response.code()
        when (response.code()) {
            in 200 until 209 -> {
                handleResponseData(response.body(), statusCode, response.headers())
            }
            else -> {
                handleError(response, statusCode, response.headers())
            }
        }
    }

    protected abstract fun handleResponseData(data: T?, statusCode: Int, headers: Headers?)

    private fun handleError(response: Response<T>, statusCode: Int, headers: Headers?) {
        handleException(
            errorHandler.getExceptionType(response),
            statusCode,
            headers,
            getErrorMessage(response)
        )
    }

    protected abstract fun handleException(
        ex: Exception,
        statusCode: Int,
        headers: Headers?,
        message: String = ""
    )

    override fun onFailure(call: Call<T>, t: Throwable) {
        if (t is Exception) {
            handleException(t, -1, null, "")
        } else {
            //do something else
        }
    }

    private fun getErrorMessage(response: Response<*>): String {
        return try {
            val jsonData = Gson().fromJson(
                response.errorBody()?.string(),
                BaseResponse::class.java
            )
            if (jsonData.message != null) {
                jsonData.message!!
            } else {
                ""
            }
        } catch (e: Exception) {
            ""
        }
    }
}
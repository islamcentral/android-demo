package com.goraqt.api

open class ApiErrorHandler {
    open fun getExceptionType(response: retrofit2.Response<*>): ApiException {
        return ApiException(response.errorBody(), response.message(), null, response.code())
    }
}
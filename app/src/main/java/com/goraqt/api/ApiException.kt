package com.goraqt.api

import okhttp3.ResponseBody

class ApiException(val errorBody: ResponseBody?, message: String?, cause: Throwable?, val statusCode: Int): Exception(message, cause)
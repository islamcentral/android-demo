package com.goraqt.api.response


import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

open class BaseResponse {

    @SerializedName("success")
    @Expose
    var status: Boolean? = false

    @SerializedName("message")
    @Expose
    var message: String? = ""
}

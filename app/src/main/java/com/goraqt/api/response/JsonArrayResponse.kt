package com.goraqt.api.response

import com.google.gson.annotations.SerializedName

class JsonArrayResponse<T> : BaseResponse() {
    @SerializedName("data")
    var dataObject: ArrayList<T>? = null
}
package com.goraqt.api.request

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    @SerializedName("mobile")
    var mobile: String = ""
)
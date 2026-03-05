package com.goraqt.api.request

import com.google.gson.annotations.SerializedName
import com.goraqt.models.BaseModel

data class SocialModel(

    @field:SerializedName("fName")
    var fName: String? = null,

    @field:SerializedName("lName")
    var lName: String? = null,

    @field:SerializedName("socialId")
    var socialId: String? = null,

    @field:SerializedName("email")
    var email: String? = null,

    @field:SerializedName("socialType")
    var socialType: String? = null,

    @SerializedName("deviceToken")
    var deviceToken: String? = null,

    @field:SerializedName("mobile")
    var mobile: String? = null,

    @SerializedName("company")
    var company: String? = null,

    @SerializedName("countryCode")
    var countryCode: String? = null



) : BaseModel()
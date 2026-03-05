package com.goraqt.api.request

import com.google.gson.annotations.SerializedName
import com.goraqt.models.BaseModel

class UploadDocRequest : BaseModel() {

    @field:SerializedName("vehicleDocument")
    val vehicleDocument: ArrayList<VehicleDocumentItem> = arrayListOf()

    @field:SerializedName("token")
    var token: String? = null
}

class VehicleDocumentItem : BaseModel() {

    @field:SerializedName("insurance")
    var insurance: String = ""

    @field:SerializedName("license")
    var license: String = ""

    @field:SerializedName("registration")
    var registration: String = ""

    @field:SerializedName("pic")
    var pic: String = ""

    @field:SerializedName("vehicle")
    var vehicle: String = ""
}

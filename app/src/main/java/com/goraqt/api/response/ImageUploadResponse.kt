package com.goraqt.api.response

import com.google.gson.annotations.SerializedName
import com.goraqt.models.BaseModel

class ImageUploadResponse : BaseModel() {

    @field:SerializedName("preview")
    val preview: String? = null

    @field:SerializedName("url")
    val url: String? = null
}

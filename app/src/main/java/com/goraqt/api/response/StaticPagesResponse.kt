package com.goraqt.api.response

import com.google.gson.annotations.SerializedName
import com.goraqt.models.BaseModel

class StaticPagesResponse : BaseModel() {

    @field:SerializedName("description")
    val description: String? = null

    @field:SerializedName("isSuspended")
    val isSuspended: Boolean? = null

    @field:SerializedName("_id")
    val id: String? = null


}

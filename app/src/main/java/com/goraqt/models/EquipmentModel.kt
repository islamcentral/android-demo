package com.goraqt.models

import android.graphics.drawable.Drawable
import com.google.gson.annotations.SerializedName


class EquipmentModel : BaseModel() {

    @field:SerializedName("name")
    var name: String? = null


    @field:SerializedName("title")
    var title: String? = null

    @field:SerializedName("description")
    var description: String? = null

    @field:SerializedName("icon")
    var icon: Drawable? = null

    @field:SerializedName("icon1")
    var icon1: Drawable? = null


    @field:SerializedName("isSelect")
    var isSelect: Boolean? = null


}





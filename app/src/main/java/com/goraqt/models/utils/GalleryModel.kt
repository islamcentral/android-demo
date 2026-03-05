package com.goraqt.models.utils

import com.google.gson.annotations.SerializedName
import com.goraqt.models.BaseModel

class GalleryModel: BaseModel(){
   //var sdcardPath: String? = null
   @SerializedName("sdcardPath")
   var sdcardPath: String? = null
}
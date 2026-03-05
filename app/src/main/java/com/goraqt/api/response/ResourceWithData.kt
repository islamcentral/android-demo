package com.goraqt.api.response

import com.goraqt.models.MyExtraData
import org.jetbrains.annotations.Nullable

// A generic class that contains response and code about loading this response.
data class ResourceWithData<out T>(val code: Int, @Nullable val response: T, var message: String, val extraData: MyExtraData) {

}

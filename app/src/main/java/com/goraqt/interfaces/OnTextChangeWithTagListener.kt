package com.goraqt.interfaces

import android.view.View
import com.goraqt.models.BaseModel

/**
 * Created by Nitesh on 02-June-21.
 */
interface OnTextChangeWithTagListener {
    fun onTextChange(view: View, vale:String, `object`: BaseModel)

}
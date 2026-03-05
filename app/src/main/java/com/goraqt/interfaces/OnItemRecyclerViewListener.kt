package com.goraqt.interfaces

import android.view.View
import com.goraqt.models.BaseModel

/**
 * Created by Nitesh on 02-June-21.
 */
interface OnItemRecyclerViewListener {
    fun onItemRender(view: View, `object`: BaseModel)
}
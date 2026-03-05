package com.goraqt.interfaces

import android.view.View

/**
 * Created by Nitesh on 02-June-21.
 */

interface OnItemClickListener<T> {
    fun onItemClick(view: View, `object`: T)
}
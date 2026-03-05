package com.goraqt.interfaces

import android.view.View

/**
 * Created by Nitesh on 02-June-21.
 */
interface OnTextChangeListener{
    fun onTextChange(view: View, value: String)
    fun onBackPress(view: View)
}
package com.goraqt.interfaces

import android.view.View

/**
 * Created by Nitesh on 02-June-21.
 */

interface OnItemMultipleClickListener{
    fun onSingleTapClick(view: View, position:Int)
    fun onDoubleTapClick(view: View, position:Int)
    fun onLongPressClick(view: View, position:Int)
}
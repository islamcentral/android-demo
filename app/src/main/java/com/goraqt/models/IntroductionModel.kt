package com.goraqt.models

import android.graphics.drawable.Drawable


class IntroductionModel(
     var title: String,
     var content: String,
     var position: Int?,
     var drawable: Drawable?
) : BaseModel()

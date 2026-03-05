package com.goraqt.api

import android.os.Parcelable
import kotlinx.android.parcel.Parcelize

/**
 * Created by Vipul Asri on 05-12-2015.
 */
@Parcelize
class TimeLineModel(
    var message: String,
    var time: String,
    var status: OrderStatus
) : Parcelable
package com.goraqt.models

import com.goraqt.interfaces.FileUploadInterface
import java.io.File

class MyExtraData {

    var file: File? = null
    var videoFile: File? = null
    var mediaKey: String? = null
    var mediaKeyToSendOnServer: String? = null
    var type: String? = null
    var contactMessage: String? = null
    var contactCount: Int = 0
    var isRefereshHashtagCount=false
    var fileUploadInterface: FileUploadInterface? = null
    var mediaExtension: String? = null
    var compressedVideoFileName: String? = null
    var dbLastMessageTimeStamp: Int = 0
    var dbLastMessage: String = ""
    var msgId: String = ""
    var timelineCurrentDate: String = ""
    var timelineGetPlacesRequest: Map<String, String>?=null
    var hashTagId: String = ""
    var hashTagName: String = ""
}
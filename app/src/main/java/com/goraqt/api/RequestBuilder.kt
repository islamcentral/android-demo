package com.goraqt.api

import com.google.gson.annotations.SerializedName
import java.io.Serializable


class RequestBuilder : Serializable {

    @SerializedName("_id")
    var id: String? = null

    @SerializedName("email")
    var email: String? = null

    @SerializedName("countryCode")
    var countryCode: String? = null

    @SerializedName("mobile")
    var mobile: String? = null

    @SerializedName("deviceToken")
    var deviceToken: String? = null

    @SerializedName("role")
    var role: String? = null

    @SerializedName("otp")
    var otp: Int? = null

    @SerializedName("password")
    var password: String? = null

    @SerializedName("newPass")
    var newPass: String? = null

    @SerializedName("confirmPass")
    var confirmPass: String? = null

    @SerializedName("conf_password")
    var confPassword: String? = null

    @SerializedName("token")
    var token: String? = null

    @SerializedName("username")
    var username: String? = null

    @SerializedName("fName")
    var fName: String? = null

    @SerializedName("lName")
    var lName: String? = null

    @SerializedName("city")
    var city: String? = null

    @SerializedName("tempToken")
    var tempToken: String? = null

    @SerializedName("device_model")
    var deviceModel: String? = null

    @SerializedName("file")
    var file: String? = null

    @SerializedName("type")
    var type: String? = null

    @SerializedName("key")
    var key: String? = null

    @SerializedName("fullName")
    var fullName: String? = null

    @SerializedName("status")
    var status: String? = null

    @SerializedName("hashtag")
    var hashTag: String? = null

    @SerializedName("timeCreated")
    var timeCreated: String? = null

    @SerializedName("search")
    var search: String? = null

    @SerializedName("lat")
    var lat: Double? = null

    @SerializedName("lng")
    var lng: Double? = null

    @SerializedName("address")
    var address: String? = null

    @SerializedName("memory")
    var memory: String? = null

    @SerializedName("collectionId")
    var collectionId: String? = null

    @SerializedName("category")
    var category: String? = null

    @SerializedName("itemId")
    var itemId: String? = null

    @SerializedName("countryCodeName")
    var countryCodeName: String? = null

    @SerializedName("id")
    var _id: String? = null

    @SerializedName("comment")
    var comment: String? = null

    @SerializedName("pagetoken")
    var pageToken: String? = null

    @SerializedName("flag")
    var flag: String? = null

    @SerializedName("company")
    var company: String? = null

    @SerializedName("profilePic")
    var profilePic: String? = null

    @SerializedName("ID")
    var ID: String? = null

    @SerializedName("driverType")
    var driverType: List<String>? = null
}


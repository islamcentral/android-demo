package com.goraqt.models

import com.google.gson.annotations.SerializedName
import com.goraqt.utils.Constants
import com.goraqt.utils.DateTimeUtils


class UserModel : BaseModel() {


    @field:SerializedName("lName")
    val lName: String? = null

    @field:SerializedName("fName")
    val fName: String? = null

    @field:SerializedName("role")
    val role: String? = null

    @field:SerializedName("countryCode")
    val countryCode: String? = null

    @field:SerializedName("formattedMobile")
    val formattedMobile: String? = null

    @field:SerializedName("mobile")
    val mobile: String? = null

    @field:SerializedName("email")
    val email: String? = null

    @field:SerializedName("token")
    val token: String? = null

    @field:SerializedName("status")
    val status: Boolean? = null

    @field:SerializedName("mobileVerify")
    val mobileVerify: Boolean? = null

    @field:SerializedName("nToggle")
    val nToggle: Boolean? = null

    @field:SerializedName("userId")
    val userId: String? = null

    @field:SerializedName("profilePic")
    val profilePic: String? = null

    @field:SerializedName("rating")
    val rating: Float? = null

    @field:SerializedName("signedRequest")
    val signedRequest: String? = null

    @field:SerializedName("url")
    val url: String? = null

    @field:SerializedName("key")
    val key: String? = null

    @field:SerializedName("loginBy")
    val loginBy: String? = null

    @field:SerializedName("socialType")
    val socialType: String? = null

    @field:SerializedName("createdAt")
    val createdAt: String? = null

    @field:SerializedName("step")
    val step: Int? = null

    @field:SerializedName("account")
    val account: accountModel? = null

    @field:SerializedName("driverType")
    val driverType: ArrayList<String>? = null


    fun showCustomerId(): String {
        return "Customer ID #" + userId
    }

    fun showAgentId(): String {
        return "Agent ID #" + userId
    }

    fun showJoinDate(): String {
        return "Joined since " + DateTimeUtils.getDateWithPostFix(DateTimeUtils.getDateFromUTCString(
            createdAt,
            Constants.DATE_FORMAT_MONGO_DB,
            Constants.FORMATE_dd_MMMM_yyyy
        ),Constants.FORMATE_dd_MMMM_yyyy,Constants.FORMATE_MMMM_yyyy)
    }
}

class accountModel : BaseModel() {
    @field:SerializedName("name")
    val name: String? = null

    @field:SerializedName("no")
    val no: String = ""

    @field:SerializedName("routing")
    val routing: String = ""

    fun showNo(): String {
        return if(no.length > 4){
            "xxxx-xxxx-" + no.substring(no.length - 4)
        }else{
            ""
        }

    }
    fun showRouting(): String {
        return if(no.length > 4){
            "xxxx-xxxx-" + routing.substring(routing.length - 4)
        }else{
            ""
        }
    }
}




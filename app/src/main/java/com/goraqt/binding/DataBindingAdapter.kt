package com.goraqt.binding

import android.app.Activity
import android.content.Context
import android.graphics.drawable.Drawable
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.widget.AppCompatImageView
import androidx.core.content.res.ResourcesCompat
import androidx.databinding.BindingAdapter
import com.bumptech.glide.Glide
import com.bumptech.glide.load.DataSource
import com.bumptech.glide.load.engine.GlideException
import com.bumptech.glide.request.RequestListener
import com.goraqt.R
import com.goraqt.interfaces.OnTextChangeListener
import com.goraqt.utils.Constants
import com.goraqt.utils.DateTimeUtils
import com.goraqt.utils.StringUtility


class DataBindingAdapter {
    companion object {


        private fun isValidContextForGlide(context: Context?): Boolean {
            if (context == null) {
                return false
            }
            if (context is Activity) {
                val activity: Activity = context
                if (activity.isDestroyed || activity.isFinishing) {
                    return false
                }
            }
            return true
        }

        @JvmStatic
        @BindingAdapter("bind:bindLayoutWidth")
        fun setLayoutWidth(view: View, width: Int) {
            val params = view.layoutParams
            params.width = width
            view.layoutParams = params
        }

        @JvmStatic
        @BindingAdapter("bind:bindLayoutHeight")
        fun setLayoutHeight(view: View, height: Int) {
            val params = view.layoutParams
            params.height = height
            view.layoutParams = params
        }

        @JvmStatic
        @BindingAdapter("bind:loadSdCardImage")
        fun loadSdCardImage(view: AppCompatImageView, url: String?) {
            if (url != null && StringUtility.validateString(url) && isValidContextForGlide(view.context)) {
                Glide
                    .with(view.context)
                    .load("file://" + url)
                    .into(view)
            }
        }

        @JvmStatic
        @BindingAdapter("bind:loadSdCardImage")
        fun loadSdCardImage(view: ImageView, url: String?) {
            if (url != null && StringUtility.validateString(url) && isValidContextForGlide(view.context)) {
                Glide
                    .with(view.context)
                    .load("file://" + url)
                    .into(view)
            }
        }


        @JvmStatic
        @BindingAdapter("bind:url")
        fun url(view: ImageView, url: String?) {
            if (isValidContextForGlide(view.context)) {
                if (url != null && StringUtility.validateString(url)) {
                    Glide
                        .with(view.context)
                        .load(url)
                        .placeholder(view.context.resources.getDrawable(R.drawable.ic_launcher_background))
                        .into(view)

                } else {
                    view.setImageDrawable(view.context.resources.getDrawable(R.drawable.ic_launcher_background))
                }
            }
        }

        @JvmStatic
        @BindingAdapter("bind:url", "bind:chatType")
        fun urlWithDifferentPlaceHolder(view: ImageView, url: String?, chatType: String?) {
            url(
                view,
                url,
                ResourcesCompat.getDrawable(
                    view.getResources(),
                    R.drawable.ic_launcher_background,
                    null
                )!!
            )

        }

        @JvmStatic
        @BindingAdapter("bind:url", "bind:placeholder")
        fun url(view: ImageView, url: String?, drawable: Drawable) {
            if (isValidContextForGlide(view.context)) {
                if (url != null && StringUtility.validateString(url)) {
                    Glide
                        .with(view.context)
                        .load(url)
                        .placeholder(drawable)
                        .into(view)

                } else {
                    view.setImageDrawable(drawable)
                }
            }
        }

        @JvmStatic
        @BindingAdapter("bind:urlWithoutPlaceholder")
        fun urlWithoutPlaceholder(view: ImageView, url: String?) {
            if (url != null && StringUtility.validateString(url) && isValidContextForGlide(view.context)) {
                var completeUrl = Constants.BASE_URL + url
                Glide
                    .with(view.context)
                    .load(completeUrl)
                    .into(view)


            } else {
            }
        }


        @JvmStatic
        @BindingAdapter("bind:fade")
        fun fade(view: AppCompatImageView, fade: Boolean) {
            if (fade != null) {
                if (fade == true) {
                    view.setAlpha(0.30f)
                } else {
                    view.setAlpha(1.0f)
                }
            }
        }


        /*To show date with differenct formats*/
        @JvmStatic
        @BindingAdapter("bind:date", "bind:date_format")
        fun setDate(view: TextView, timeStamp: Long, dateFormat: String) {
            if (timeStamp > 0) {
                view.setText(DateTimeUtils.getDate(timeStamp, dateFormat))
            } else {
                view.text = ""
            }
        }

        /*To show date with different formats*/
        @JvmStatic
        @BindingAdapter("bind:date", "bind:date_format")
        fun setDate(view: TextView, timeStamp: String?, dateFormat: String) {
            if (timeStamp != null) {
                val tmStmp = java.lang.Long.parseLong(timeStamp)
                view.setText(DateTimeUtils.getDate(tmStmp, dateFormat))
            } else {
                view.text = ""
            }
        }

        @JvmStatic
        @BindingAdapter("bind:date", "bind:date_format", "bind:date_type")
        fun setDate(view: TextView, timeStamp: Long, dateFormat: String, dateType: String) {
            if (timeStamp > 0) {
                view.setText(DateTimeUtils.getDate(timeStamp, dateFormat))
            } else {
                view.text = dateType
            }
        }

        @JvmStatic
        @BindingAdapter("bind:fromDate", "bind:toDate", "bind:date_format", "bind:date_type")
        fun setDate(
            view: TextView,
            fromTimeStamp: Long,
            toTimeStamp: Long,
            dateFormat: String,
            dateType: String
        ) {
            if (fromTimeStamp > 0 && toTimeStamp > 0) {
                view.setText(
                    DateTimeUtils.getDate(
                        fromTimeStamp,
                        dateFormat
                    ) + " - " + DateTimeUtils.getDate(toTimeStamp, dateFormat)
                )
            } else {
                view.text = dateType
            }
        }

        /*To show date with different formats*/
        @JvmStatic
        @BindingAdapter("bind:date")
        fun setChatListDate(view: TextView, timeStmp: Long) {
            if (timeStmp != null && timeStmp > 0) {
                view.setText(
                    DateTimeUtils.getChatListDate(
                        view.context,
                        timeStmp,
                        Constants.DATE_FORMAT_dd_MM_yy
                    )
                )
            } else {
                view.text = ""
            }
        }

        @JvmStatic
        @BindingAdapter("bind:textChangeListener")
        fun textChangeListener(view: EditText, textChangeListener: OnTextChangeListener?) {
            view.addTextChangedListener(object : TextWatcher {
                override fun afterTextChanged(editable: Editable?) {
                    if (textChangeListener != null) {
                        textChangeListener!!.onTextChange(view, editable.toString())
                    }
                }

                override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {
                }

                override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {
                }
            })
        }

        @JvmStatic
        @BindingAdapter("bind:url")
        fun loadImage(view: ImageView, url: String?) {
            if (isValidContextForGlide(view.context)) {
                if (url != null && StringUtility.validateString(url)) {
                    Glide
                        .with(view.context)
                        .load(url)
                        .placeholder(
                            ResourcesCompat.getDrawable(
                                view.context.resources,
                                R.drawable.ic_profile_place_holder,
                                null
                            )
                        ) //Change this with actual placeholder
                        .into(view)


                } else {
                    view.setImageDrawable(
                        ResourcesCompat.getDrawable(
                            view.context.resources,
                            R.drawable.ic_profile_place_holder,
                            null
                        )
                    )
                }
            }
        }

        @JvmStatic
        @BindingAdapter("bind:url_progress", "bind:pbView")
        fun loadImageWithProgress(view: ImageView, pbView: ProgressBar, url: String?) {
            if (isValidContextForGlide(view.context)) {
                if (url != null && StringUtility.validateString(url)) {
                    Glide
                        .with(view.context)
                        .load(url)
                        .listener(object : RequestListener<Drawable> {
                            override fun onLoadFailed(
                                p0: GlideException?,
                                p1: Any?,
                                target: com.bumptech.glide.request.target.Target<Drawable>?,
                                p3: Boolean
                            ): Boolean {
                                pbView.visibility = View.GONE
                                return false
                            }

                            override fun onResourceReady(
                                p0: Drawable?,
                                p1: Any?,
                                p2: com.bumptech.glide.request.target.Target<Drawable>?,
                                p3: DataSource?,
                                p4: Boolean
                            ): Boolean {

                                pbView.visibility = View.GONE
                                return false
                            }
                        })
                        .placeholder(
                            ResourcesCompat.getDrawable(
                                view.context.resources,
                                R.mipmap.ic_launcher_round,
                                null
                            )
                        ) //Change this with actual placeholder
                        .into(view)


                } else {
                    view.setImageDrawable(
                        ResourcesCompat.getDrawable(
                            view.context.resources,
                            R.mipmap.ic_launcher_round,
                            null
                        )
                    )
                }
            }
        }


    }
}
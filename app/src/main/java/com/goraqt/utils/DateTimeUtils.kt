package com.goraqt.utils

import android.content.Context
import android.os.Build
import android.text.format.DateFormat
import com.goraqt.R
import org.joda.time.format.DateTimeFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone


class DateTimeUtils {
    companion object {
        @JvmStatic
        fun getDate(timeStamp: Long, dateFormat: String): String {
            return if (timeStamp > 0) {
                DateTimeFormat.forPattern(dateFormat).print(timeStamp)
            } else {
                ""
            }
        }

        @JvmStatic
        fun getFormattedDateTime(): String {
            return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                // For API 26+ (Oreo and above)
                val current = LocalDateTime.now()
                val formatter = DateTimeFormatter.ofPattern("EEEE, MMMM d     h:mm a", Locale.ENGLISH)
                current.format(formatter)
            } else {
                // For older Android versions (Pre-Oreo)
                val current = Calendar.getInstance().time
                val formatter = SimpleDateFormat("EEEE, MMMM d    h:mm a", Locale.ENGLISH)
                formatter.format(current)
            }
        }

        @JvmStatic
        fun getDateWithPostFix(date: String, format: String, outputFormat: String): String? {
            val sdf = SimpleDateFormat(format, Locale.getDefault())
            val mDate = sdf.parse(date)
            val calDate: Calendar = Calendar.getInstance()
            calDate.time = mDate
            val dayNumberSuffix = getDayNumberSuffix(calDate[Calendar.DAY_OF_MONTH])
            val dateFormat = SimpleDateFormat(" d'$dayNumberSuffix' " + outputFormat, Locale.US)
            return dateFormat.format(calDate.time)
        }

        @JvmStatic
        private fun getDayNumberSuffix(day: Int): String {
            return if (day >= 11 && day <= 13) {
                "th"
            } else when (day % 10) {
                1 -> "st"
                2 -> "nd"
                3 -> "rd"
                else -> "th"
            }
        }

        fun getDate(timeStamp: String?, dateFormat: String): String {
            if (timeStamp != null) {
                val tmStmp = java.lang.Long.parseLong(timeStamp)
                return DateTimeFormat.forPattern(dateFormat).print(tmStmp)
            } else {
                return ""
            }
        }

        @JvmStatic
        fun getTimeInMillisFormat(date: String, format: String): Long {
            val sdf = SimpleDateFormat(format, Locale.getDefault())
            val mDate = sdf.parse(date)

            val calDate: Calendar = Calendar.getInstance()
            calDate.time = mDate
            calDate.timeZone = TimeZone.getTimeZone("GMT")
            calDate.set(Calendar.HOUR, 0)
            calDate.set(Calendar.HOUR_OF_DAY, 0)
            calDate.set(Calendar.MINUTE, 0)
            calDate.set(Calendar.SECOND, 0)

            return calDate.timeInMillis
        }

        fun getDateTimeLine(timeStamp: Long, dateFormat: String): String {
            return if (timeStamp > 0) {
                DateTimeFormat.forPattern(dateFormat).print(timeStamp * 1000)
            } else {
                ""
            }
        }

        fun getTimeStamp(): String {
            return "" + System.currentTimeMillis() / 1000
        }

        fun getTimeStampLong(): Long {
            return System.currentTimeMillis() / 1000
        }

        @JvmStatic
        fun getTimeStampLocal(timeStamp: Long): Long {
            return timeStamp * 1000
        }

        fun getChatListDate(context: Context, timeStamp: Long, dateFormat: String): String {
            val date = Calendar.getInstance()
            val neededTime = Calendar.getInstance()
            neededTime.setTimeInMillis(timeStamp)
            date.add(Calendar.DATE, -1)

            val messageDate = getDate(neededTime.timeInMillis, Constants.DATE_FORMAT_dd_MM_yy)
            val todayDate =
                getDate(Calendar.getInstance().timeInMillis, Constants.DATE_FORMAT_dd_MM_yy)
            val yesterdayDate = getDate(date.timeInMillis, Constants.DATE_FORMAT_dd_MM_yy)

            return if (messageDate.equals(todayDate)) {
                DateFormat.format(Constants.DATE_FORMAT_HH_mm, neededTime).toString()
            } else if (messageDate.equals(yesterdayDate)) {
                context.resources.getString(R.string.yesterday)
            } else {
                DateFormat.format(dateFormat, neededTime).toString()
            }
        }

        @JvmStatic
        fun getDateFromUTCString(
            dateTime: String?,
            inputFormat: String,
            outputFormat: String
        ): String {
            if (dateTime != null) {
                try {
                    val format = SimpleDateFormat(inputFormat, Locale.ENGLISH)
                    format.timeZone = TimeZone.getTimeZone("UTC")
                    val date = format.parse(dateTime)
                    return getDate(date.time, outputFormat)
                } catch (e: ParseException) {
                    e.printStackTrace()
                }
            }
            return ""
        }


        @JvmStatic
        fun getStartEndDateOfCurrentMonth(s: String): Long {
            val calendar = Calendar.getInstance()
            if (s == "start") {
                calendar[Calendar.DATE] = calendar.getActualMinimum(Calendar.DAY_OF_MONTH)
            } else {
                calendar[Calendar.DATE] = calendar.getActualMaximum(Calendar.DAY_OF_MONTH)
            }
            calendar.timeZone = TimeZone.getTimeZone("GMT")
            calendar.set(Calendar.HOUR, 0)
            calendar.set(Calendar.HOUR_OF_DAY, 0)
            calendar.set(Calendar.MINUTE, 0)
            calendar.set(Calendar.SECOND, 0)
            return calendar.timeInMillis / 1000
        }

        @JvmStatic
        fun getStartDateOfMonth(month: Int, year: Int): Long {
            val calendar = Calendar.getInstance()
            calendar.set(Calendar.MONTH, month)
            calendar.set(Calendar.YEAR, year)
            calendar[Calendar.DATE] = calendar.getActualMinimum(Calendar.DAY_OF_MONTH)
            calendar.timeZone = TimeZone.getTimeZone("GMT")
            calendar.set(Calendar.HOUR, 0)
            calendar.set(Calendar.HOUR_OF_DAY, 0)
            calendar.set(Calendar.MINUTE, 0)
            calendar.set(Calendar.SECOND, 0)
            return calendar.timeInMillis / 1000
        }

        @JvmStatic
        fun getEndDateOfMonth(month: Int, year: Int): Long {
            val calendar = Calendar.getInstance()
            calendar.set(Calendar.MONTH, month)
            calendar.set(Calendar.YEAR, year)
            calendar[Calendar.DATE] = calendar.getActualMaximum(Calendar.DAY_OF_MONTH)
            calendar.timeZone = TimeZone.getTimeZone("GMT")
            calendar.set(Calendar.HOUR, 0)
            calendar.set(Calendar.HOUR_OF_DAY, 0)
            calendar.set(Calendar.MINUTE, 0)
            calendar.set(Calendar.SECOND, 0)
            return calendar.timeInMillis / 1000
        }

        @JvmStatic
        fun getTimeInMillis(date: String): Long {
            val sdf = SimpleDateFormat(Constants.DATE_FORMAT_yyyy_mm_dd, Locale.getDefault())
            val mDate = sdf.parse(date)

            val calDate: Calendar = Calendar.getInstance()
            calDate.time = mDate
            calDate.timeZone = TimeZone.getTimeZone("GMT")
            calDate.set(Calendar.HOUR, 0)
            calDate.set(Calendar.HOUR_OF_DAY, 0)
            calDate.set(Calendar.MINUTE, 0)
            calDate.set(Calendar.SECOND, 0)

            return calDate.timeInMillis
        }
    }
}
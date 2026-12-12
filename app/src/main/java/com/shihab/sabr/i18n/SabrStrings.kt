package com.shihab.sabr.i18n

import com.shihab.sabr.model.AppLang
import java.time.Instant
import java.time.ZoneId
import java.time.ZonedDateTime

object SabrStrings {
    private val BN_DIGITS = charArrayOf('০', '১', '২', '৩', '৪', '৫', '৬', '৭', '৮', '৯')
    private val BN_MONTHS = arrayOf(
        "জানু", "ফেব", "মার্চ", "এপ্রিল", "মে", "জুন",
        "জুলাই", "আগস্ট", "সেপ্টে", "অক্টোব", "নভে", "ডিসে"
    )
    private val EN_MONTHS = arrayOf(
        "Jan", "Feb", "Mar", "Apr", "May", "Jun",
        "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
    )

    fun num(value: Int, lang: AppLang): String = num(value.toString(), lang)

    fun num(value: String, lang: AppLang): String {
        if (lang == AppLang.EN) return value
        val sb = StringBuilder(value.length)
        for (ch in value) {
            if (ch in '0'..'9') {
                sb.append(BN_DIGITS[ch - '0'])
            } else {
                sb.append(ch)
            }
        }
        return sb.toString()
    }

    fun pad2(value: Int, lang: AppLang): String {
        val raw = value.toString().padStart(2, '0')
        return num(raw, lang)
    }

    fun daysText(count: Int, lang: AppLang): String {
        val n = num(count, lang)
        return if (lang == AppLang.EN) {
            if (count == 1) "$n day" else "$n days"
        } else {
            "$n দিন"
        }
    }

    fun formatDate(epochMs: Long, lang: AppLang): String {
        val dt: ZonedDateTime = Instant.ofEpochMilli(epochMs).atZone(ZoneId.systemDefault())
        val d = num(dt.dayOfMonth, lang)
        val m = if (lang == AppLang.EN) EN_MONTHS[dt.monthValue - 1] else BN_MONTHS[dt.monthValue - 1]
        val y = num(dt.year, lang)
        return "$d $m $y"
    }

    fun formatDateTime(epochMs: Long, lang: AppLang): String {
        val dt: ZonedDateTime = Instant.ofEpochMilli(epochMs).atZone(ZoneId.systemDefault())
        val date = formatDate(epochMs, lang)
        val hour24 = dt.hour
        val minute = pad2(dt.minute, lang)
        return if (lang == AppLang.EN) {
            val amPm = if (hour24 < 12) "AM" else "PM"
            val hour12 = when {
                hour24 == 0 -> 12
                hour24 > 12 -> hour24 - 12
                else -> hour24
            }
            "$date · $hour12:$minute $amPm"
        } else {
            val period = when {
                hour24 < 5 -> "রাত"
                hour24 < 12 -> "সকাল"
                hour24 < 15 -> "দুপুর"
                hour24 < 18 -> "বিকাল"
                hour24 < 20 -> "সন্ধ্যা"
                else -> "রাত"
            }
            val hour12 = when {
                hour24 == 0 -> 12
                hour24 > 12 -> hour24 - 12
                else -> hour24
            }
            "$date · $period ${num(hour12, lang)}:$minute"
        }
    }

    fun t(bn: String, en: String, lang: AppLang): String = if (lang == AppLang.EN) en else bn
}


package com.mochiday.app.data

import java.time.LocalDate

data class DualCalendarDate(
    val year: Int,
    val month: Int,
    val day: Int,
    val formatted: String
)

object CalendarUtils {

    private val monthNames = listOf(
        "فروردین", "اردیبهشت", "خرداد",
        "تیر", "مرداد", "شهریور",
        "مهر", "آبان", "آذر",
        "دی", "بهمن", "اسفند"
    )

    fun toPersianDate(date: LocalDate): DualCalendarDate {
        val gy = date.year
        val gm = date.monthValue
        val gd = date.dayOfMonth

        val gDaysInMonth = intArrayOf(
            0, 31, 59, 90, 120, 151,
            181, 212, 243, 273, 304, 334
        )

        val gy2 = if (gm > 2) gy + 1 else gy

        var days = 355666L +
            365L * gy +
            (gy2 + 3) / 4 -
            (gy2 + 99) / 100 +
            (gy2 + 399) / 400 +
            gd +
            gDaysInMonth[gm - 1]

        var jy = -1595L + 33L * (days / 12053L)
        days %= 12053L

        jy += 4L * (days / 1461L)
        days %= 1461L

        if (days > 365) {
            jy += (days - 1L) / 365L
            days = (days - 1L) % 365L
        }

        val jm: Int
        val jd: Int

        if (days < 186) {
            jm = 1 + (days / 31L).toInt()
            jd = 1 + (days % 31L).toInt()
        } else {
            jm = 7 + ((days - 186L) / 30L).toInt()
            jd = 1 + ((days - 186L) % 30L).toInt()
        }

        val monthName = monthNames[jm - 1]

        return DualCalendarDate(
            year = jy.toInt(),
            month = jm,
            day = jd,
            formatted = "$jd $monthName $jy"
        )
    }

    fun formatBoth(date: LocalDate): String {
        val persian = toPersianDate(date)

        return "${date.dayOfMonth}/${date.monthValue}/${date.year}" +
            "  •  ${persian.formatted}"
    }
}

package com.portfoliocompass.utils

import java.text.NumberFormat
import java.util.Locale
import kotlin.math.abs
import kotlin.math.roundToLong

/** Format a number as Indian Rupee — e.g. ₹1,23,456 */
fun Double.toIndianRupee(showSign: Boolean = false): String {
    val format = NumberFormat.getNumberInstance(Locale("en", "IN"))
    format.maximumFractionDigits = 0
    format.minimumFractionDigits = 0
    val formatted = "₹${format.format(this.roundToLong())}"
    return if (showSign && this > 0) "+$formatted" else formatted
}

/** Format a percentage — e.g. +12.34% */
fun Double.toPercent(decimals: Int = 2): String {
    val sign = if (this >= 0) "+" else ""
    return "$sign${"%.${decimals}f".format(this)}%"
}

/** Compact format for large numbers — e.g. 12.3L, 1.2Cr */
fun Double.toCompact(): String {
    return when {
        abs(this) >= 1_00_00_000 -> "₹${"%.2f".format(this / 1_00_00_000)}Cr"
        abs(this) >= 1_00_000    -> "₹${"%.2f".format(this / 1_00_000)}L"
        abs(this) >= 1_000       -> "₹${"%.1f".format(this / 1_000)}K"
        else -> this.toIndianRupee()
    }
}

/** Color resource id based on positive/negative value */
fun Double.gainColor(): Boolean = this >= 0   // true = green, false = red

/** Round to 2 decimal places */
fun Double.round2(): Double = (this * 100.0).roundToLong() / 100.0

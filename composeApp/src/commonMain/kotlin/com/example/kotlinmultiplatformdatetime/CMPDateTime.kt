package com.example.kotlinmultiplatformdatetime

import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.format
import kotlinx.datetime.format.Padding
import kotlinx.datetime.format.char
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlin.time.Instant
@OptIn(ExperimentalTime::class)
fun getCMPDateTime(): String {
    val currentMoment: Instant = Clock.System.now()
    val localDateTime: LocalDateTime = currentMoment
        .toLocalDateTime(TimeZone.currentSystemDefault())

    // Define the format WITH PADDING for day and month
    val format = LocalDateTime.Format {
        hour(Padding.ZERO)
        char(':')
        minute(Padding.ZERO) // mm (00-59) - Add padding
        char(' ')
        dayOfMonth(Padding.ZERO) // DD (01-31) - Crucial for "07"
        char('-')
        monthNumber(Padding.ZERO) // MM (01-12) - Crucial for "03"
        char('-')
        year() // YYYY
    }
    return localDateTime.format(format)
}



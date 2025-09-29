package com.example.kotlinmultiplatformdatetime

import android.os.Build
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
actual fun getPlatform(): String = "Android ${Build.VERSION.SDK_INT}"

actual fun getDateTime(): String {
    val currentDateTime = LocalDateTime.now()
    val formatter = DateTimeFormatter.ofPattern("HH:mm dd-MM-yyyy")

    return currentDateTime.format(formatter)
}
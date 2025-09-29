package com.example.kotlinmultiplatformdatetime

import platform.Foundation.NSDate
import platform.Foundation.NSDateFormatter
import platform.UIKit.UIDevice
actual fun getPlatform(): String =
    UIDevice.currentDevice.systemName() + " " +
            "" + UIDevice.currentDevice.systemVersion

actual fun getDateTime(): String {
    val dateFormatter = NSDateFormatter()
    dateFormatter.dateFormat = "HH:mm dd-MM-yyyy"
    val date = NSDate() // Gets the current date and time
    return dateFormatter.stringFromDate(date)
}
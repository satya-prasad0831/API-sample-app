package com.example.apitwo.model

import okhttp3.internal.platform.Jdk8WithJettyBootPlatform

data class DeviceDetails (
    val device_name: String,
    val os_version: String,
    val app_version: String
)

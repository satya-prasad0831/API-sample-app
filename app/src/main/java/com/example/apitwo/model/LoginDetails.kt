package com.example.apitwo.model

data class LoginRequest(
    val email: String,
    val password: String,
    val device_id: String,
    val platform: Int,
    val device_details: DeviceDetails
)
package com.example.apitwo.model

data class RegisterRequest(
val email : String,
    val name : String,
     val country: String,
    val phone: String,
    val whatsapp : String,
    val address : String,
    val professional : Boolean,
    val commercialCode : String,
    val password: String
)
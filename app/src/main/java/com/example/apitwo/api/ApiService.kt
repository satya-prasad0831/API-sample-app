package com.example.apitwo.api

import com.example.apitwo.model.ForgotRequest
import com.example.apitwo.model.LoginRequest
import com.example.apitwo.model.RegisterRequest
import com.google.gson.JsonObject
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface ApiService{
@Headers("Authorization: 2|xT8kLp3R9vN6qW1bC4yF7mD0sZ5aH8J2uK6Q3L9P1R")
@POST("login")
suspend fun login(
    @Body request : LoginRequest
): Response<Any>

@Headers("Authorization: 2|xT8kLp3R9vN6qW1bC4yF7mD0sZ5aH8J2uK6Q3L9P1R")
@POST("register")
suspend fun register(
    @Body request: RegisterRequest
): Response<Any>

    @Headers("Authorization: 2|xT8kLp3R9vN6qW1bC4yF7mD0sZ5aH8J2uK6Q3L9P1R")
    @POST("forgot-password")
    suspend fun forgotPassword(
        @Body request: ForgotRequest
    ): Response<Any>
}
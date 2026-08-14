package com.example.apitwo.repository


import com.example.apitwo.api.RetrofitInstance
import com.example.apitwo.model.ForgotRequest

class ForgotRepository {

    suspend fun forgotPassword(request: ForgotRequest) =
        RetrofitInstance.api.forgotPassword(request)

}
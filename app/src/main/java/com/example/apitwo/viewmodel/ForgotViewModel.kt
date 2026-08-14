package com.example.apitwo.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apitwo.model.ForgotRequest
import com.example.apitwo.repository.ForgotRepository
import kotlinx.coroutines.launch

class ForgotViewModel : ViewModel() {

    private val repository = ForgotRepository()

    fun forgotPassword(email: String) {

        viewModelScope.launch {

            val request = ForgotRequest(email)

            val response = repository.forgotPassword(request)

            if (response.isSuccessful) {
                println("Success")
            } else {
                println("Failed")
            }

        }

    }

}
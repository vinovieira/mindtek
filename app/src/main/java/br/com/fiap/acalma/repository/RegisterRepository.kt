package br.com.fiap.mindtek.repository

import android.os.Build
import androidx.annotation.RequiresApi
import br.com.fiap.mindtek.model.LoginRequest
import br.com.fiap.mindtek.model.LoginResponse
import br.com.fiap.mindtek.model.Register
import br.com.fiap.mindtek.network.RetrofitClient

class RegisterRepository {
    @RequiresApi(Build.VERSION_CODES.O)
    private val apiService = RetrofitClient.apiRegisterService

    @RequiresApi(Build.VERSION_CODES.O)
    suspend fun registerUser(register: Register): Register {
        return apiService.registerUser(register)
    }

    @RequiresApi(Build.VERSION_CODES.O)
    suspend fun loginUser(loginRequest: LoginRequest): LoginResponse {
        return apiService.loginUser(loginRequest)
    }
}
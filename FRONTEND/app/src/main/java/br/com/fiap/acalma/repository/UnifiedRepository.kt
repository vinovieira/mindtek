package br.com.fiap.mindtek.repository

import android.os.Build
import androidx.annotation.RequiresApi
import br.com.fiap.mindtek.features.progress.model.ProgressState
import br.com.fiap.mindtek.model.*
import br.com.fiap.mindtek.network.ApiService
import br.com.fiap.mindtek.network.MockApiService
import br.com.fiap.mindtek.network.RealApiService

class UnifiedRepository {
    
    private val apiService: ApiService = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        RealApiService()
    } else {
        MockApiService()
    }
    
    // Autenticação
    @RequiresApi(Build.VERSION_CODES.O)
    suspend fun registerUser(register: Register): Register {
        return apiService.registerUser(register)
    }
    
    @RequiresApi(Build.VERSION_CODES.O)
    suspend fun loginUser(loginRequest: LoginRequest): LoginResponse {
        return apiService.loginUser(loginRequest)
    }
    
    // Check-in
    suspend fun sendCheckIn(request: CheckInRequest): Boolean {
        return apiService.sendCheckIn(request)
    }
    
    // Anotações
    suspend fun sendAnotacao(anotacao: Anotacao): Boolean {
        return apiService.sendAnotacao(anotacao)
    }
    
    // Progresso
    suspend fun getProgressData(): ProgressState {
        return apiService.getProgressData()
    }
    
    suspend fun saveProgressData(progressData: ProgressState): Boolean {
        return apiService.saveProgressData(progressData)
    }
    
    suspend fun getProgressDataByPeriod(startDate: String, endDate: String): ProgressState {
        return apiService.getProgressDataByPeriod(startDate, endDate)
    }
}

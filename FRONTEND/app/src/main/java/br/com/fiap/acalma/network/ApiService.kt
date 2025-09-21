package br.com.fiap.mindtek.network

import br.com.fiap.mindtek.features.progress.model.ProgressState
import br.com.fiap.mindtek.model.*

// Interface unificada para todos os serviços de API
interface ApiService {
    // Autenticação
    suspend fun registerUser(register: Register): Register
    suspend fun loginUser(loginRequest: LoginRequest): LoginResponse
    
    // Check-in
    suspend fun sendCheckIn(request: CheckInRequest): Boolean
    
    // Anotações
    suspend fun sendAnotacao(anotacao: Anotacao): Boolean
    
    // Progresso
    suspend fun getProgressData(): ProgressState
    suspend fun saveProgressData(progressData: ProgressState): Boolean
    suspend fun getProgressDataByPeriod(startDate: String, endDate: String): ProgressState
}

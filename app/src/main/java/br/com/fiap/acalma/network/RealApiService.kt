package br.com.fiap.mindtek.network

import android.os.Build
import androidx.annotation.RequiresApi
import br.com.fiap.mindtek.features.progress.model.ProgressState
import br.com.fiap.mindtek.features.progress.mock.mockProgressState
import br.com.fiap.mindtek.model.*

@RequiresApi(Build.VERSION_CODES.O)
class RealApiService : ApiService {
    
    private val authService = RetrofitClient.apiRegisterService
    private val checkInService = ApiClient.checkInService
    
    override suspend fun registerUser(register: Register): Register {
        return authService.registerUser(register)
    }
    
    override suspend fun loginUser(loginRequest: LoginRequest): LoginResponse {
        return authService.loginUser(loginRequest)
    }
    
    override suspend fun sendCheckIn(request: CheckInRequest): Boolean {
        return try {
            checkInService.sendCheckIn(request)
            true
        } catch (e: Exception) {
            false
        }
    }
    
    override suspend fun sendAnotacao(anotacao: Anotacao): Boolean {
        // Por enquanto, usa a implementação antiga
        val repository = br.com.fiap.mindtek.repository.AnotacaoRepository()
        return repository.enviar(anotacao)
    }
    
    override suspend fun getProgressData(): ProgressState {
        // Por enquanto, retorna dados mockados
        // Quando a API de progresso estiver disponível, implementar aqui
        return mockProgressState
    }
    
    override suspend fun saveProgressData(progressData: ProgressState): Boolean {
        // Por enquanto, simula sucesso
        // Quando a API de progresso estiver disponível, implementar aqui
        return true
    }
    
    override suspend fun getProgressDataByPeriod(startDate: String, endDate: String): ProgressState {
        // Por enquanto, retorna dados mockados
        // Quando a API de progresso estiver disponível, implementar aqui
        return mockProgressState
    }
}

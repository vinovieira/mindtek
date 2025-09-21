package br.com.fiap.mindtek.network

import br.com.fiap.mindtek.features.progress.model.ProgressState
import br.com.fiap.mindtek.features.progress.mock.mockProgressState
import br.com.fiap.mindtek.model.*

class MockApiService : ApiService {
    
    override suspend fun registerUser(register: Register): Register {
        // Simula uma resposta de sucesso
        return register.copy(id = 1L)
    }
    
    override suspend fun loginUser(loginRequest: LoginRequest): LoginResponse {
        // Simula uma resposta de login bem-sucedida
        return LoginResponse(
            userId = "mock_user_id",
            username = "Usuário Mock"
        )
    }
    
    override suspend fun sendCheckIn(request: CheckInRequest): Boolean {
        // Simula sucesso no envio do check-in
        return true
    }
    
    override suspend fun sendAnotacao(anotacao: Anotacao): Boolean {
        // Simula sucesso no envio da anotação
        return true
    }
    
    override suspend fun getProgressData(): ProgressState {
        // Retorna dados mockados
        return mockProgressState
    }
    
    override suspend fun saveProgressData(progressData: ProgressState): Boolean {
        // Simula sucesso no salvamento
        return true
    }
    
    override suspend fun getProgressDataByPeriod(startDate: String, endDate: String): ProgressState {
        // Retorna dados mockados para o período
        return mockProgressState
    }
}

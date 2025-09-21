package br.com.fiap.mindtek.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.fiap.mindtek.features.checkin.state.CheckInFormState
import br.com.fiap.mindtek.model.CheckInRequest
import br.com.fiap.mindtek.repository.UnifiedRepository
import kotlinx.coroutines.launch

class CheckInViewModel : ViewModel() {
    private val repository = UnifiedRepository()
    
    fun enviarCheckIn(formState: CheckInFormState, onSuccess: () -> Unit, onError: (Throwable) -> Unit) {
        val request = CheckInRequest(
            selectedEmotions = formState.selectedEmotions.toList(),
            trabalho = formState.trabalho,
            alertas = formState.alertas,
            relacoes = formState.relacoes,
            comunicacao = formState.comunicacao,
            lideranca = formState.lideranca
        )

        viewModelScope.launch {
            try {
                val success = repository.sendCheckIn(request)
                if (success) {
                    onSuccess()
                } else {
                    onError(Exception("Falha ao enviar check-in"))
                }
            } catch (e: Exception) {
                onError(e)
            }
        }
    }
}
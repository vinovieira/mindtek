package br.com.fiap.mindtek.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.fiap.mindtek.model.Anotacao
import br.com.fiap.mindtek.repository.UnifiedRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AnotacaoViewModel : ViewModel() {
    private val repository = UnifiedRepository()

    private val _status = MutableStateFlow<String?>(null)
    val status: StateFlow<String?> = _status

    fun enviarMensagem(mensagem: String, anonimo: Boolean) {
        viewModelScope.launch {
            try {
                val sucesso = repository.sendAnotacao(Anotacao(mensagem = mensagem, anonimo = anonimo))
                _status.value = if (sucesso) "Mensagem enviada com sucesso!" else "Erro ao enviar."
            } catch (e: Exception) {
                _status.value = "Falha: ${e.message}"
            }
        }
    }
}

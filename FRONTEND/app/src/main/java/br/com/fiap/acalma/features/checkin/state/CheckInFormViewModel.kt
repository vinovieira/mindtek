package br.com.fiap.mindtek.features.checkin.state

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel


class CheckInFormViewModel: ViewModel() {
    var formState by mutableStateOf(CheckInFormState())
        private set

    fun toggleEmotion(emotion: String) {
        formState = formState.copy(
            selectedEmotions = formState.selectedEmotions.let {
                if (it.contains(emotion)) it - emotion else it + emotion
            }
        )
    }

    fun answer(section: String, question: String, answer: Any) {
        formState = when (section.lowercase()) {
            "trabalho" -> formState.copy(trabalho = formState.trabalho + (question to answer.toString()))
            "alertas" -> formState.copy(alertas = formState.alertas + (question to answer.toString()))
            "relacoes" -> formState.copy(relacoes = formState.relacoes + (question to (answer as Int)))
            "comunicacao" -> formState.copy(comunicacao = formState.comunicacao + (question to (answer as Int)))
            "lideranca" -> formState.copy(lideranca = formState.lideranca + (question to (answer as Int)))
            else -> formState
        }
    }
}

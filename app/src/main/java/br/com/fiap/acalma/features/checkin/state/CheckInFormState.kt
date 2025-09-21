package br.com.fiap.mindtek.features.checkin.state

data class CheckInFormState(
    val selectedEmotions: Set<String> = emptySet(),
    val trabalho: Map<String, String> = emptyMap(),
    val alertas: Map<String, String> = emptyMap(),
    val relacoes: Map<String, Int> = emptyMap(),
    val comunicacao: Map<String, Int> = emptyMap(),
    val lideranca: Map<String, Int> = emptyMap()
)

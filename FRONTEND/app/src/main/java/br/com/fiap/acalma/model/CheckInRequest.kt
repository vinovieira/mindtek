package br.com.fiap.mindtek.model

data class CheckInRequest(
    val selectedEmotions: List<String>,
    val trabalho: Map<String, String>,
    val alertas: Map<String, String>,
    val relacoes: Map<String, Int>,
    val comunicacao: Map<String, Int>,
    val lideranca: Map<String, Int>
)


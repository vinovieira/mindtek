package br.com.fiap.mindtek.features.checkin.utils

fun Int.toFeedbackLabel(): String = when (this) {
    1 -> "Muito ruim"
    2 -> "Ruim"
    3 -> "Regular"
    4 -> "Bom"
    5 -> "Excelente"
    else -> "$this"
}

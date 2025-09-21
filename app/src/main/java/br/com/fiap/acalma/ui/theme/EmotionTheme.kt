package br.com.fiap.mindtek.ui.theme

import androidx.compose.ui.graphics.Color

object EmotionTheme {
    private val nameAliases: Map<String, String> = mapOf(
        "panico" to "Pânico",
        "pânico" to "Pânico",
        "panic" to "Pânico",
        "ansiedade" to "Ansioso",
        "ansioso" to "Ansioso",
        "anxiety" to "Ansioso",
        "raiva" to "Raiva",
        "anger" to "Raiva",
        "medo" to "Medo",
        "fear" to "Medo",
        "triste" to "Triste",
        "tristeza" to "Triste",
        "alegre" to "Alegre",
        "feliz" to "Alegre",
        "cansado" to "Cansado"
    )

    private fun normalize(name: String): String {
        val key = name.trim().lowercase()
        return nameAliases[key] ?: name
    }

    // Cores pastel (tons claros) para fundo, preservando legibilidade do conteúdo interno
    fun color(name: String): Color = when (normalize(name)) {
        "Pânico" -> Color(0xFFF8BBD0) // pink 100 (mais suave que vermelho 100)
        "Ansioso" -> Color(0xFFFFECB3) // amber 100
        "Raiva" -> Color(0xFFFFCDD2) // red 100
        "Medo" -> Color(0xFFC5CAE9) // indigo 100
        "Triste" -> Color(0xFFCFD8DC) // blue grey 100
        "Alegre" -> Color(0xFFC8E6C9) // green 100
        "Cansado" -> Color(0xFFFFE0B2) // orange 100
        else -> Color(0xFFE0E0E0) // grey 300 como fallback
    }

    fun emoji(name: String): String = when (normalize(name)) {
        "Pânico" -> "😱" // distinto de ansiedade
        "Ansioso" -> "😰"
        "Raiva" -> "😠"
        "Medo" -> "😨"
        "Triste" -> "😢"
        "Alegre" -> "😊"
        "Cansado" -> "😴"
        else -> "🙂"
    }
}

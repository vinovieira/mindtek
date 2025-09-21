package br.com.fiap.mindtek.features.progress.model

import androidx.compose.ui.graphics.Color

data class EmotionData(
    val name: String,
    val averageIntensity: Float,
    val frequency: Int,
    val color: Color
)

data class CheckinData(
    val date: String,
    val emotions: List<EmotionIntensity>
)

data class EmotionIntensity(
    val name: String,
    val intensity: Float
)

data class ProgressState(
    val mostFrequentEmotions: List<EmotionData> = emptyList(),
    val emotionTrends: List<CheckinData> = emptyList(),
    val checkinHistory: List<CheckinData> = emptyList()
)

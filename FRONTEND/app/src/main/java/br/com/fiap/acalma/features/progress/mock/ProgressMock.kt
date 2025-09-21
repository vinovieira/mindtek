package br.com.fiap.mindtek.features.progress.mock

import androidx.compose.ui.graphics.Color
import br.com.fiap.mindtek.features.progress.model.CheckinData
import br.com.fiap.mindtek.features.progress.model.EmotionData
import br.com.fiap.mindtek.features.progress.model.EmotionIntensity
import br.com.fiap.mindtek.features.progress.model.ProgressState
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import kotlin.random.Random

private fun buildMockProgressState(): ProgressState {
    val emotions = listOf("Triste", "Alegre", "Cansado", "Ansioso", "Medo", "Raiva")
    val colors = listOf(
        Color(0xFFCFD8DC),
        Color(0xFFC8E6C9),
        Color(0xFFFFF3E0),
        Color(0xFFFFF9C4),
        Color(0xFFFFCDD2),
        Color(0xFFFFE0B2)
    )

    val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
    val today = LocalDate.now()

    val checkinHistory = (0..29).map { day ->
        val date = today.minusDays(day.toLong())
        val numberOfEmotions = Random.nextInt(1, 4)
        val checkinEmotions = emotions.shuffled().take(numberOfEmotions).map { emotion ->
            EmotionIntensity(name = emotion, intensity = Random.nextFloat() * 10f)
        }
        CheckinData(date = date.format(formatter), emotions = checkinEmotions)
    }

    val emotionStats = emotions.mapIndexed { index, emotionName ->
        val relevantCheckins = checkinHistory.filter { it.emotions.any { e -> e.name == emotionName } }
        val frequency = relevantCheckins.size
        val averageIntensity = if (frequency > 0) {
            relevantCheckins.flatMap { it.emotions }
                .filter { it.name == emotionName }
                .map { it.intensity }
                .average()
                .toFloat()
        } else {
            0f
        }
        EmotionData(
            name = emotionName,
            averageIntensity = averageIntensity,
            frequency = frequency,
            color = colors[index]
        )
    }.sortedByDescending { it.frequency }

    return ProgressState(
        mostFrequentEmotions = emotionStats,
        emotionTrends = checkinHistory.sortedBy { LocalDate.parse(it.date, formatter) },
        checkinHistory = checkinHistory
    )
}

val mockProgressState: ProgressState = buildMockProgressState()

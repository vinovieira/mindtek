package br.com.fiap.mindtek.repository

import br.com.fiap.mindtek.features.progress.model.ProgressState
import br.com.fiap.mindtek.features.progress.model.CheckinData
import br.com.fiap.mindtek.features.progress.model.EmotionData
import br.com.fiap.mindtek.features.progress.model.EmotionIntensity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import androidx.compose.ui.graphics.Color
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import kotlin.random.Random

class ProgressRepository {

    // Dados mockados para simular o que viria do backend ou banco de dados local
    private fun getMockedProgressState(): ProgressState {
        val emotions = listOf("Triste", "Alegre", "Cansado", "Ansioso", "Medo", "Raiva")
        val colors = listOf(
            Color(0xFFCFD8DC), // Triste
            Color(0xFF43A047), // Alegre (verde mais contrastante)
            Color(0xFFF57C00), // Cansado (laranja forte)
            Color(0xFFFFA000), // Ansioso (âmbar forte)
            Color(0xFFFFCDD2), // Medo (mantido)
            Color(0xFFD32F2F)  // Raiva (vermelho forte)
        )

        val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
        val today = LocalDate.now()

        // Gerar histórico de check-ins para os últimos 30 dias
        val checkinHistory = (0..29).map { day ->
            val date = today.minusDays(day.toLong())
            val numberOfEmotions = Random.nextInt(1, 4)
            val checkinEmotions = emotions.shuffled().take(numberOfEmotions).map { emotion ->
                EmotionIntensity(name = emotion, intensity = Random.nextFloat() * 10)
            }
            CheckinData(date = date.format(formatter), emotions = checkinEmotions)
        }

        // Calcular as emoções mais frequentes e suas intensidades médias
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
            emotionTrends = checkinHistory.sortedBy { LocalDate.parse(it.date, formatter) }, // Para gráficos de tendências
            checkinHistory = checkinHistory // Para a lista de histórico
        )
    }

    fun getProgressData(): Flow<ProgressState> = flow {
        emit(getMockedProgressState())
    }

    // O método save pode ser mantido como está, mas não será usado com dados mockados
    suspend fun saveProgressData(progressData: ProgressState): Boolean {
        // Lógica para salvar os dados (ex: em um backend)
        return true // Simula sucesso
    }

    // O método de período pode ser adaptado se necessário
    suspend fun getProgressDataByPeriod(startDate: String, endDate: String): ProgressState {
        // Lógica para filtrar dados mockados por período
        val allData = getMockedProgressState()
        val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
        val start = LocalDate.parse(startDate, formatter)
        val end = LocalDate.parse(endDate, formatter)

        val filteredHistory = allData.checkinHistory.filter {
            val date = LocalDate.parse(it.date, formatter)
            !date.isBefore(start) && !date.isAfter(end)
        }

        return allData.copy(
            checkinHistory = filteredHistory,
            emotionTrends = filteredHistory
        )
    }
}

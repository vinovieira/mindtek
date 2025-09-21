package br.com.fiap.mindtek.features.progress.contents

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import br.com.fiap.mindtek.features.progress.model.ProgressState
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.sp
import br.com.fiap.mindtek.components.SurfaceCard
import br.com.fiap.mindtek.features.progress.model.EmotionData
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import br.com.fiap.mindtek.ui.theme.EmotionTheme

@Composable
fun OverviewContent(progressState: ProgressState) {
    if (progressState.mostFrequentEmotions.isEmpty()) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "Nenhum dado de check-in encontrado.", color = MaterialTheme.colorScheme.onSurface)
        }
        return
    }

    val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
    val last30Days = progressState.emotionTrends
        .sortedBy { LocalDate.parse(it.date, formatter) }
        .takeLast(30)

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Visão Geral das Emoções",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Veja um resumo das emoções que você mais registrou nos últimos 30 dias.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        items(progressState.mostFrequentEmotions) { emotionData ->
            val entries = last30Days.map { day ->
                val intensity = day.emotions.firstOrNull { it.name == emotionData.name }?.intensity ?: 0f
                BarEntry(label = "", value = intensity.coerceIn(0f, 10f))
            }
            val startLabel = last30Days.firstOrNull()?.date?.substring(0, 5) ?: ""
            val endLabel = last30Days.lastOrNull()?.date?.substring(0, 5) ?: ""
            EmotionStatCard(emotionData, entries, startLabel, endLabel)
        }
    }
}

@Composable
fun EmotionStatCard(emotionData: EmotionData, entries: List<BarEntry>, startLabel: String, endLabel: String) {
    SurfaceCard(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier.weight(1f)
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = EmotionTheme.emoji(emotionData.name),
                                style = MaterialTheme.typography.titleLarge
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = emotionData.name,
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Bold
                                ),
                                color = EmotionTheme.color(emotionData.name)
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Registrado ${emotionData.frequency} vez${if (emotionData.frequency > 1) "es" else ""}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
                Box(
                    modifier = Modifier.weight(1f),
                    contentAlignment = Alignment.CenterEnd
                ) {
                    Column(
                        horizontalAlignment = Alignment.End
                    ) {
                        Text(
                            text = "Intensidade Média",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "%.1f".format(emotionData.averageIntensity),
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = EmotionTheme.color(emotionData.name)
                            ),
                            lineHeight = 0.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            BarChart(
                data = entries,
                maxValue = 10f,
                barColor = EmotionTheme.color(emotionData.name),
                chartHeight = 96.dp,
                showLabels = false,
                barSpacing = 2.dp
            )

            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = startLabel,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = endLabel,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

// --- Mini bar chart components ---
data class BarEntry(val label: String, val value: Float)

@Composable
private fun BarChart(
    data: List<BarEntry>,
    maxValue: Float,
    barColor: Color,
    chartHeight: Dp,
    showLabels: Boolean = false,
    barSpacing: Dp = 2.dp,
) {
    if (data.isEmpty() || maxValue <= 0f) return

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(chartHeight),
            horizontalArrangement = Arrangement.spacedBy(barSpacing),
            verticalAlignment = Alignment.Bottom
        ) {
            data.forEach { entry ->
                val fraction = (entry.value / maxValue).coerceIn(0f, 1f)
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .height(chartHeight * fraction)
                        .background(barColor)
                )
            }
        }
        if (showLabels) {
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(barSpacing)
            ) {
                data.forEach { entry ->
                    Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                        Text(
                            text = entry.label,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

// emoji/color centralizados em EmotionTheme

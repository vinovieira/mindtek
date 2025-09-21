package br.com.fiap.mindtek.features.checkin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.stringResource
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import br.com.fiap.mindtek.R
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import br.com.fiap.mindtek.components.PrimaryButton
import br.com.fiap.mindtek.components.SurfaceCard
import br.com.fiap.mindtek.components.EmotionCard
import br.com.fiap.mindtek.model.EmotionCardModel
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Box

// Modelo de emoção com emoji
data class EmotionWithEmoji(
    val title: String,
    val description: String,
    val emoji: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val color: Color
)

// Lista de emoções com emojis
val emotionsWithEmojis = listOf(
    EmotionWithEmoji("Triste", "Sensação de tristeza e melancolia", "😢", Icons.Filled.MoodBad, Color(0xFF607D8B)),
    EmotionWithEmoji("Alegre", "Sentimento de bem-estar e felicidade", "😊", Icons.Filled.Mood, Color(0xFF43A047)),
    EmotionWithEmoji("Cansado", "Sensação de fadiga e exaustão", "😴", Icons.Filled.AirlineSeatFlat, Color(0xFFF57C00)),
    EmotionWithEmoji("Ansioso", "Preocupação e nervosismo", "😰", Icons.Filled.ReportProblem, Color(0xFFFFA000)),
    EmotionWithEmoji("Medo", "Sensação de medo e apreensão", "😨", Icons.Filled.Warning, Color(0xFFB71C1C)),
    EmotionWithEmoji("Raiva", "Sentimento de raiva e frustração", "😠", Icons.Filled.Error, Color(0xFFD32F2F))
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CheckInScreen(navController: NavController) {
    var selectedEmotions by remember { mutableStateOf(mutableSetOf<EmotionWithEmoji>()) }
    var emotionIntensities by remember { mutableStateOf(mutableMapOf<String, Float>()) }

    // Tratamento de erro básico
    var hasError by remember { mutableStateOf(false) }

    if (hasError) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Algo deu errado",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.error
            )
            Spacer(modifier = Modifier.height(16.dp))
            PrimaryButton(
                text = "Tentar novamente",
                onClick = { hasError = false }
            )
        }
        return
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 16.dp), // Ajuste no padding vertical
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header
        item {
            Text(
                text = stringResource(R.string.checkin_title),
                style = MaterialTheme.typography.headlineSmall.copy( // Reduzir um pouco o título
                    fontWeight = FontWeight.Bold
                ),
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = stringResource(R.string.checkin_subtitle),
                style = MaterialTheme.typography.bodyMedium, // Ajustar para bodyMedium
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(24.dp)) // Reduzir espaçamento
        }

        // Seção de seleção de emoção
        item {
            SurfaceCard(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(24.dp)
                ) {
                    Text(
                        text = "Escolha o sentimento de hoje",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Selecione uma ou mais emoções que melhor representam como você está se sentindo.", // Descrição mais concisa
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Start
                    )
                    if (selectedEmotions.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "${selectedEmotions.size} emoção${if (selectedEmotions.size > 1) "ões" else ""} selecionada${if (selectedEmotions.size > 1) "s" else ""}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Medium
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp)) // Reduzir espaçamento

                    // Grid de emoções com altura adaptável
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        maxItemsInEachRow = 2
                    ) {
                        emotionsWithEmojis.forEach { emotion ->
                            Box(modifier = Modifier.weight(1f)) {
                                EmotionSelectionCard(
                                    emotion = emotion,
                                    isSelected = selectedEmotions.contains(emotion),
                                    onClick = {
                                        val newSelectedEmotions = selectedEmotions.toMutableSet()
                                        val newEmotionIntensities = emotionIntensities.toMutableMap()
                                        if (newSelectedEmotions.contains(emotion)) {
                                            newSelectedEmotions.remove(emotion)
                                            newEmotionIntensities.remove(emotion.title)
                                        } else {
                                            newSelectedEmotions.add(emotion)
                                            newEmotionIntensities[emotion.title] = 5f
                                        }
                                        selectedEmotions = newSelectedEmotions
                                        emotionIntensities = newEmotionIntensities
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }

        // Seção de Título e Descrição da Intensidade
        if (selectedEmotions.isNotEmpty()) {
            item {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Spacer(modifier = Modifier.height(24.dp))
                    Text(
                        text = "Qual a intensidade de cada sentimento?",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Para cada emoção selecionada, deslize para indicar sua intensidade.", // Descrição mais concisa
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Sliders de intensidade para cada emoção selecionada
        items(selectedEmotions.toList(), key = { it.title }) { emotion ->
            AnimatedVisibility(
                visible = true,
                enter = expandVertically(animationSpec = tween(300, easing = EaseOutCubic)) + fadeIn(animationSpec = tween(300)),
                exit = shrinkVertically(animationSpec = tween(300, easing = EaseInCubic)) + fadeOut(animationSpec = tween(300))
            ) {
                Column {
                    Spacer(modifier = Modifier.height(16.dp))
                    SurfaceCard(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = emotion.emoji,
                                    style = MaterialTheme.typography.headlineSmall
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = emotion.title,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold
                                    ),
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp)) // Reduzir espaço
                            Column {
                                Slider(
                                    value = emotionIntensities[emotion.title] ?: 5f,
                                    onValueChange = { newValue ->
                                        val newEmotionIntensities = emotionIntensities.toMutableMap()
                                        newEmotionIntensities[emotion.title] = newValue
                                        emotionIntensities = newEmotionIntensities
                                    },
                                    valueRange = 0f..10f,
                                    steps = 9,
                                    colors = SliderDefaults.colors(
                                        thumbColor = MaterialTheme.colorScheme.primary,
                                        activeTrackColor = MaterialTheme.colorScheme.primary,
                                        inactiveTrackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
                                    ),
                                    modifier = Modifier.fillMaxWidth()
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Leve",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Text(
                                        text = "${(emotionIntensities[emotion.title] ?: 5f).toInt()}",
                                        style = MaterialTheme.typography.bodyMedium.copy(
                                            fontWeight = FontWeight.Bold
                                        ),
                                        color = MaterialTheme.colorScheme.primary,
                                    )
                                    Text(
                                        text = "Intenso",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Botão de finalizar (apenas se houver emoções selecionadas)
        if (selectedEmotions.isNotEmpty()) {
            item {
                Spacer(modifier = Modifier.height(32.dp))
                PrimaryButton(
                    text = stringResource(R.string.checkin_finish_button),
                    onClick = {
                        navController.navigate("home") {
                            popUpTo("home") { inclusive = true }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                )
                Spacer(modifier = Modifier.height(16.dp)) // Reduzir espaçamento final
            }
        }
    }
}

@Composable
fun EmotionSelectionCard(
    emotion: EmotionWithEmoji,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (isSelected) 8.dp else 4.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 20.dp, horizontal = 16.dp), // Ajuste no padding
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = emotion.emoji,
                style = MaterialTheme.typography.displaySmall // Ajustar tamanho do emoji
            )
            Spacer(modifier = Modifier.height(12.dp)) // Aumentar espaçamento
            Text(
                text = emotion.title,
                style = MaterialTheme.typography.titleSmall.copy( // Usar titleSmall
                    fontWeight = FontWeight.Bold
                ),
                color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = emotion.description,
                style = MaterialTheme.typography.bodySmall,
                color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f) else MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                minLines = 2 // Garantir espaço para a descrição
            )
        }
    }
}


package br.com.fiap.mindtek.features.support

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.stringResource
import br.com.fiap.mindtek.R
import androidx.navigation.compose.rememberNavController
import br.com.fiap.mindtek.ui.theme.MindtekTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import br.com.fiap.mindtek.features.support.contents.FaqContent
import br.com.fiap.mindtek.features.support.contents.PrivacyContent
import br.com.fiap.mindtek.features.support.contents.SupportChatContent
import br.com.fiap.mindtek.components.HorizontalMenu
import br.com.fiap.mindtek.viewmodel.AnotacaoViewModel
import br.com.fiap.mindtek.viewmodel.ProgressViewModel
import br.com.fiap.mindtek.components.PrimaryButton
import br.com.fiap.mindtek.components.SurfaceCard
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import br.com.fiap.mindtek.features.progress.model.ProgressState
import java.time.LocalDate
import java.time.format.DateTimeFormatter


@Composable
fun SupportScreen(
    navController: NavController,
    viewModel: AnotacaoViewModel = viewModel()
) {
    val chatSection = stringResource(R.string.support_chat)
    val faqSection = stringResource(R.string.support_faq)
    val privacySection = stringResource(R.string.support_privacy)
    val guidanceSection = "Orientações"
    var selectedSection by remember { mutableStateOf(chatSection) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(
            text = stringResource(R.string.support_title),
            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold)
        )

        Spacer(modifier = Modifier.height(16.dp))

        HorizontalMenu(
            sections = listOf(chatSection, guidanceSection, faqSection, privacySection),
            selected = selectedSection,
            onSectionSelected = { selectedSection = it }
        )

        Spacer(modifier = Modifier.height(16.dp))

        when (selectedSection) {
            chatSection -> SupportChatContent(viewModel)
            guidanceSection -> GuidanceContent(navController = navController)
            faqSection -> FaqContent()
            privacySection -> PrivacyContent()
        }
    }
}

@Composable
private fun GuidanceContent(
    navController: NavController,
    progressViewModel: ProgressViewModel = viewModel()
) {
    val state by progressViewModel.progressState.collectAsState()
    val loading by progressViewModel.isLoading.collectAsState()
    val error by progressViewModel.error.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Aviso claro
        SurfaceCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Orientações geradas por IA",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Estas orientações são informativas e não substituem o acompanhamento de um profissional de saúde mental.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        when {
            loading -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            error != null -> {
                SurfaceCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Não foi possível carregar seus dados agora.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        PrimaryButton(
                            text = stringResource(R.string.button_retry),
                            onClick = { progressViewModel.loadProgressData() }
                        )
                    }
                }
            }
            state != null -> {
                val s = state!!
                val cards = buildGuidanceFromState(s)

                if (cards.isEmpty()) {
                    SurfaceCard(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "Sem orientações para hoje. Faça um novo check-in para receber dicas personalizadas.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                PrimaryButton(
                                    text = "Registrar novo check-in",
                                    onClick = { navController.navigate("checkin") }
                                )
                                PrimaryButton(
                                    text = "Ver exercícios",
                                    onClick = { navController.navigate("exercises") }
                                )
                            }
                        }
                    }
                } else {
                    cards.forEach { card ->
                        GuidanceCard(card)
                    }
                }
            }
        }
    }
}

private data class GuidanceCardModel(
    val title: String,
    val summary: String,
    val tips: List<String>,
    val basedOn: List<String>,
    val color: Color,
    val emoji: String,
)

@Composable
private fun GuidanceCard(card: GuidanceCardModel) {
    SurfaceCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = card.emoji, style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = card.title,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = card.color
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = card.summary,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            if (card.tips.isNotEmpty()) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Práticas sugeridas",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(6.dp))
                card.tips.forEach { tip ->
                    Text(
                        text = "• $tip",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
            if (card.basedOn.isNotEmpty()) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Baseado em",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(6.dp))
                card.basedOn.forEach { src ->
                    Text(
                        text = "• $src",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

private fun buildGuidanceFromState(state: ProgressState): List<GuidanceCardModel> {
    val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
    val history = state.checkinHistory
    if (history.isEmpty()) return emptyList()
    val last = history.maxByOrNull { LocalDate.parse(it.date, formatter) } ?: return emptyList()

    val last30 = state.emotionTrends
        .sortedBy { LocalDate.parse(it.date, formatter) }
        .takeLast(30)

    val cards = mutableListOf<GuidanceCardModel>()

    // Para cada emoção do último check-in, gerar uma orientação específica
    last.emotions.sortedByDescending { it.intensity }.forEach { e ->
        val emoji = emojiForEmotion(e.name)
        val color = colorForEmotion(e.name)
        val intensityLabel = when {
            e.intensity >= 8f -> "muito alta"
            e.intensity >= 6f -> "alta"
            e.intensity >= 4f -> "moderada"
            e.intensity > 0f -> "leve"
            else -> "nula"
        }
        val basedOn = mutableListOf("Check-in de ${last.date}: ${e.name} ${"%.1f".format(e.intensity)}")
        val extraDays = last30.filter { it.emotions.any { it.name == e.name && it.intensity >= 7f } }
            .map { it.date.substring(0, 5) }
        if (extraDays.isNotEmpty()) {
            basedOn.add("Últimos 30 dias com ${e.name} elevada: ${extraDays.joinToString(", ")}")
        }

        val tips = tipsForEmotion(e.name)
        val title = "Orientações para ${e.name}"
        val summary = "Hoje sua ${e.name.lowercase()} está $intensityLabel. Considere as práticas abaixo para apoio imediato e ajuste do estilo de vida."

        cards.add(
            GuidanceCardModel(
                title = title,
                summary = summary,
                tips = tips,
                basedOn = basedOn,
                color = color,
                emoji = emoji
            )
        )
    }

    return cards
}

private fun emojiForEmotion(name: String): String = when (name) {
    "Triste" -> "😢"
    "Alegre" -> "😊"
    "Cansado" -> "😴"
    "Ansioso" -> "😰"
    "Medo" -> "😨"
    "Raiva" -> "😠"
    else -> "🙂"
}

private fun colorForEmotion(name: String): Color = when (name) {
    "Triste" -> Color(0xFF607D8B)
    "Alegre" -> Color(0xFF43A047)
    "Cansado" -> Color(0xFFF57C00)
    "Ansioso" -> Color(0xFFFFA000)
    "Medo" -> Color(0xFFB71C1C)
    "Raiva" -> Color(0xFFD32F2F)
    else -> Color(0xFF424242)
}

private fun tipsForEmotion(name: String): List<String> = when (name) {
    "Raiva" -> listOf(
        "Respiração 4-7-8 por 2–3 minutos",
        "Pausa ativa: caminhada breve ou alongamento",
        "Diário de gatilhos: anote o que provocou a raiva e alternativas de resposta"
    )
    "Ansioso" -> listOf(
        "Exercício de grounding 5-4-3-2-1",
        "Limitar cafeína e checar higiene do sono",
        "Prática breve de atenção plena (5–10 min)"
    )
    "Triste" -> listOf(
        "Ativação comportamental: uma pequena atividade prazerosa hoje",
        "Contato com alguém de confiança",
        "Exposição à luz natural e rotina de sono regular"
    )
    "Cansado" -> listOf(
        "Soneca breve (≤20 min) antes do meio da tarde",
        "Hidratação e alimentação leve",
        "Revisar horário de dormir e reduzir telas à noite"
    )
    "Medo" -> listOf(
        "Respiração lenta com foco na expiração",
        "Anotar pensamentos e verificar evidências pró/contra",
        "Exposição gradual e segura ao gatilho, se apropriado"
    )
    "Alegre" -> listOf(
        "Consolidar hábitos que funcionaram hoje",
        "Compartilhar algo positivo com alguém",
        "Registrar o que contribuiu para esse estado"
    )
    else -> listOf(
        "Respiração profunda por 2–3 minutos",
        "Breve pausa de alongamento",
        "Hidratação e contato social de apoio"
    )
}


@Composable
@Preview(showSystemUi = true)
fun SupportScreenPreview() {
    MindtekTheme {
        val navController = rememberNavController()
        SupportScreen(navController = navController)
    }
}

package br.com.fiap.mindtek.features.support.contents

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun FaqContent() {
    val faqItems = listOf(
        "Como minhas informações são protegidas?" to
                "Todas as informações compartilhadas na plataforma são criptografadas e protegidas. " +
                "Seus dados pessoais nunca são compartilhados com terceiros sem sua autorização.",

        "Quem tem acesso aos meus check-ins emocionais?" to
                "Apenas você tem acesso aos seus dados individuais. A empresa recebe apenas relatórios anônimos e agregados " +
                "que não permitem identificação individual.",

        "Como funciona o canal de escuta?" to
                "O canal de escuta conecta você a profissionais capacitados em saúde mental. Você pode escolher se comunicar " +
                "de forma anônima ou identificada, e todas as conversas são confidenciais.",

        "Com que frequência devo fazer os check-ins?" to
                "Recomendamos fazer check-ins diários, mas você pode escolher a frequência que melhor se adapta às suas necessidades. " +
                "O importante é a consistência para acompanhar seu bem-estar emocional ao longo do tempo.",

        "O app substitui terapia ou consultas médicas?" to
                "Não. O mindtek é uma ferramenta complementar para apoio ao bem-estar emocional, mas não substitui atendimento psicológico " +
                "ou médico. Em casos de necessidade, busque sempre ajuda profissional especializada."
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.background),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = "Perguntas Frequentes",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
            )

            Spacer(modifier = Modifier.height(16.dp))

            faqItems.forEach { (question, answer) ->
                Text(
                    text = question,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = answer,
                    style = MaterialTheme.typography.bodyLarge
                )
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}
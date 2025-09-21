package br.com.fiap.mindtek.features.support.contents

import androidx.compose.foundation.background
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
fun PrivacyContent() {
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
            SectionTitle("Privacidade e Segurança")

            Section(
                title = "Nosso Compromisso",
                body = "O mindtek tem como prioridade absoluta a proteção da sua privacidade e a segurança dos seus dados. " +
                        "Implementamos medidas rigorosas para garantir que suas informações pessoais e emocionais estejam sempre protegidas."
            )

            Section(
                title = "Como protegemos seus dados",
                body = "• Criptografia de ponta a ponta em todas as comunicações\n" +
                        "• Dados armazenados em servidores seguros com certificação de segurança\n" +
                        "• Acesso restrito e controlado às informações pessoais\n" +
                        "• Políticas rígidas de não compartilhamento de dados individuais\n" +
                        "• Opção de anonimato em todas as interações"
            )

            Section(
                title = "Uso de Dados Anônimos",
                body = "Para melhorar nossos serviços e ajudar as empresas a criarem ambientes de trabalho mais saudáveis, " +
                        "utilizamos dados agregados e totalmente anônimos. Estes relatórios não permitem a identificação individual " +
                        "e são usados apenas para análises estatísticas."
            )

            HighlightBox(
                message = "Você tem controle total sobre seus dados. A qualquer momento, você pode solicitar a exclusão completa de todas as suas informações de nosso sistema."
            )
        }
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
    )
    Spacer(modifier = Modifier.height(16.dp))
}

@Composable
private fun Section(title: String, body: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
        color = MaterialTheme.colorScheme.primary
     )
    Spacer(modifier = Modifier.height(8.dp))
    Text(
        text = body,
        style = MaterialTheme.typography.bodyLarge,
    )
    Spacer(modifier = Modifier.height(16.dp))
}

@Composable
private fun HighlightBox(message: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFEAF0FF), RoundedCornerShape(12.dp))
            .padding(12.dp)
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

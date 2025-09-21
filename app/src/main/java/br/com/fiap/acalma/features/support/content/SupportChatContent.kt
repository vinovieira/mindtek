package br.com.fiap.mindtek.features.support.contents

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import br.com.fiap.mindtek.components.PrimaryButton
import br.com.fiap.mindtek.features.support.components.SimpleTextField
import br.com.fiap.mindtek.viewmodel.AnotacaoViewModel

@Composable
fun SupportChatContent(viewModel: AnotacaoViewModel) {
    var message by remember { mutableStateOf("") }
    var isAnonymous by remember { mutableStateOf(false) }
    val status by viewModel.status.collectAsState()

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(MaterialTheme.colorScheme.background),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Canal de Escuta",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
            )
            Text(
                text = "Converse com profissionais preparados para ajudar. Suas mensagens são protegidas e confidenciais.",
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(16.dp))

            SimpleTextField(
                value = message,
                onValueChange = { message = it },
                modifier = Modifier
                    .height(180.dp)
                    .fillMaxWidth(),
                placeholder = "Compartilhe como você está se sentindo ou suas preocupações..."
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Switch(
                    checked = isAnonymous,
                    onCheckedChange = { isAnonymous = it }
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Modo anônimo", style = MaterialTheme.typography.bodyLarge)
            }

            Spacer(modifier = Modifier.height(16.dp))

            PrimaryButton(
                text = "Enviar Mensagem",
                onClick = {
                    viewModel.enviarMensagem(message, isAnonymous)
                    message = ""
                },
                modifier = Modifier.align(Alignment.End)
            )

            status?.let {
                Text(
                    text = it,
                    color = if (it.contains("sucesso", ignoreCase = true)) Color.Green else Color.Red,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFEAF0FF), RoundedCornerShape(12.dp))
                    .padding(12.dp)
            ) {
                Text(
                    text = "Nota: Este canal não substitui atendimento médico ou psicológico em casos de emergência. Para situações urgentes, busque ajuda especializada imediatamente.",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

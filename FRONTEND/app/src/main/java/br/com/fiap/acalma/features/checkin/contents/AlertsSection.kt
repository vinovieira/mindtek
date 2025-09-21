package br.com.fiap.mindtek.features.checkin.contents

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import br.com.fiap.mindtek.components.PrimaryButton
import br.com.fiap.mindtek.features.checkin.components.QuestionWithOptions
import br.com.fiap.mindtek.features.checkin.state.CheckInFormViewModel

@Composable
fun AlertsSection(
    viewModel: CheckInFormViewModel,
    onNext: () -> Unit
) {
    val answers = viewModel.formState.alertas

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Sinais de Alerta", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))

        QuestionWithOptions(
            question = "Você tem sentido fadiga excessiva?",
            options = listOf("Não", "Às vezes", "Frequentemente", "Sempre"),
            selectedOption = answers["fadiga"],
            onOptionSelected = { viewModel.answer("alertas", "fadiga", it) }
        )

        QuestionWithOptions(
            question = "Tem notado dificuldade de concentração?",
            options = listOf("Não", "Raramente", "Às vezes", "Sim"),
            selectedOption = answers["concentracao"],
            onOptionSelected = { viewModel.answer("alertas", "concentracao", it) }
        )

        Spacer(modifier = Modifier.height(32.dp))

        PrimaryButton(
            text = "Próximo",
            onClick = onNext,
            modifier = Modifier.fillMaxWidth()
        )
    }
}


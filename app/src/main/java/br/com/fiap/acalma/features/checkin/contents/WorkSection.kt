package br.com.fiap.mindtek.features.checkin.contents

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import br.com.fiap.mindtek.components.PrimaryButton
import br.com.fiap.mindtek.features.checkin.components.QuestionWithOptions
import br.com.fiap.mindtek.features.checkin.state.CheckInFormViewModel

@Composable
fun WorkSection(
    viewModel: CheckInFormViewModel,
    onNext: () -> Unit,

) {
    val answers = viewModel.formState.trabalho
    val scrollState = rememberScrollState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(scrollState)) {
        Text("Trabalho", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))

        QuestionWithOptions(
            question = "Como você avalia sua carga de trabalho?",
            options = listOf("Muito leve", "Leve", "Moderada", "Alta", "Muito alta"),
            selectedOption = answers["carga"],
            onOptionSelected = { viewModel.answer("trabalho", "carga", it) }
        )

        QuestionWithOptions(
            question = "Sua carga de trabalho afeta sua qualidade de vida?",
            options = listOf("Nunca", "Raramente", "Às vezes", "Frequentemente", "Sempre"),
            selectedOption = answers["impacto"],
            onOptionSelected = { viewModel.answer("trabalho", "impacto", it) }
        )

        Spacer(modifier = Modifier.height(32.dp))

        PrimaryButton(
            text = "Próximo",
            onClick = onNext,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

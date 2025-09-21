package br.com.fiap.mindtek.features.checkin.contents

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import br.com.fiap.mindtek.components.PrimaryButton
import br.com.fiap.mindtek.features.checkin.components.SliderQuestion


fun defaultSliderQuestionsFor(section: String): List<String> {
    return when (section.lowercase()) {
        "relações" -> listOf(
            "Você se sente acolhido pelas pessoas ao seu redor?",
            "Você tem com quem contar quando precisa?",
            "Você se sente parte da equipe?"
        )
        "comunicação" -> listOf(
            "Você consegue se expressar com clareza?",
            "Você sente que suas ideias são ouvidas?",
            "Você se sente confortável em dar feedback?"
        )
        "liderança" -> listOf(
            "Você sente apoio da liderança?",
            "Você recebe feedback construtivo?",
            "Você confia nas decisões da liderança?"
        )
        else -> emptyList()
    }
}

@Composable
fun SliderSection(
    sectionTitle: String,
    currentAnswers: Map<String, Int>,
    questions: List<String> = defaultSliderQuestionsFor(sectionTitle),
    onAnswer: (question: String, value: Int) -> Unit,
    onNext: () -> Unit
) {
    Column(Modifier.fillMaxSize().padding(8.dp)) {
        Text(
            text = sectionTitle,
            style = MaterialTheme.typography.headlineSmall
        )

        questions.forEach { question ->
            val value = currentAnswers[question] ?: 3
            SliderQuestion(
                question = question,
                value = value,
                onValueChange = { newValue ->
                    onAnswer(question, newValue)
                }
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        PrimaryButton(
            text = "Próximo",
            onClick = onNext,
            modifier = Modifier.fillMaxWidth()
        )
    }
}



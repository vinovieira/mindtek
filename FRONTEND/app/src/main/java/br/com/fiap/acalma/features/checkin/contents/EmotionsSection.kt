package br.com.fiap.mindtek.features.checkin.contents

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AirlineSeatFlat
import androidx.compose.material.icons.filled.Mood
import androidx.compose.material.icons.filled.MoodBad
import androidx.compose.material.icons.filled.ReportProblem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import br.com.fiap.mindtek.components.PrimaryButton
import br.com.fiap.mindtek.components.SurfaceCard
import br.com.fiap.mindtek.components.EmotionCard
import br.com.fiap.mindtek.features.checkin.state.CheckInFormViewModel
import br.com.fiap.mindtek.model.EmotionCardModel

val mockEmotions = listOf(
    EmotionCardModel("Triste", "Sensação de tristeza", Icons.Filled.MoodBad, Color(0xFFCFD8DC)),
    EmotionCardModel("Alegre", "Sentimento de bem-estar", Icons.Filled.Mood, Color(0xFFC8E6C9)),
    EmotionCardModel(
        "Cansado",
        "Sensação de fadiga",
        Icons.Filled.AirlineSeatFlat,
        Color(0xFFFFF3E0)
    ),
    EmotionCardModel(
        "Ansioso",
        "Preocupação ou nervosismo",
        Icons.Filled.ReportProblem,
        Color(0xFFFFF9C4)
    )
)

@Composable
fun EmotionsSection(
    viewModel: CheckInFormViewModel,
    onNext: () -> Unit
) {
    Text(
        text = "Como você está hoje?",
        style = MaterialTheme.typography.headlineSmall
    )
    SurfaceCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "É normal sentir emoções diferentes a cada dia. Escolha como você se sente agora.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(mockEmotions) { emotion ->
                EmotionCard(
                    model = emotion,
                    isSelected = viewModel.formState.selectedEmotions.contains(emotion.title),
                    onClick = { viewModel.toggleEmotion(emotion.title) }
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Dica do dia: Respirar fundo por 5 segundos pode ajudar a mindtekr sua mente.",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))
    }
    PrimaryButton(
        text = "Próximo",
        onClick = onNext,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
    )
}

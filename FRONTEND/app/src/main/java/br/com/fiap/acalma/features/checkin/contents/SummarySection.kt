package br.com.fiap.mindtek.features.checkin.contents

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import br.com.fiap.mindtek.components.PrimaryButton
import br.com.fiap.mindtek.features.checkin.state.CheckInFormState
import br.com.fiap.mindtek.features.checkin.utils.toFeedbackLabel
import br.com.fiap.mindtek.viewmodel.CheckInViewModel
import kotlin.math.roundToInt

fun safeMedia(values: Collection<Int>): Int =
    if (values.isNotEmpty()) values.average().roundToInt() else 3

@Composable
fun SummarySection(
    formState: CheckInFormState,
    onFinish: () -> Unit,
    viewModel: CheckInViewModel = viewModel()
) {
    val relacao = safeMedia(formState.relacoes.values)
    val comunicacao = safeMedia(formState.comunicacao.values)
    val lideranca = safeMedia(formState.lideranca.values)

    val feedback = listOf(
        "Relações" to relacao,
        "Comunicação" to comunicacao,
        "Liderança" to lideranca
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(
            text = "Resumo do Check-in",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Emoções selecionadas:", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(4.dp))
        formState.selectedEmotions.forEach {
            Text("• $it", style = MaterialTheme.typography.bodyMedium)
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text("Médias por Seção:", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))

        feedback.forEach { (label, score) ->
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFFF8F9FD),
                tonalElevation = 1.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(label, style = MaterialTheme.typography.bodyMedium)
                    Text(
                        "${score.toFeedbackLabel()} ($score/5)",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        PrimaryButton(
            text = "Finalizar Check-in",
            onClick = {
                viewModel.enviarCheckIn(
                    formState = formState,
                    onSuccess = onFinish,
                    onError = { error -> Log.e("CHECKIN_FORM", "Erro ao enviar: $error") }
                )
            },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

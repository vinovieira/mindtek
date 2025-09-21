package br.com.fiap.mindtek.features.exercises

import android.media.MediaPlayer
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import br.com.fiap.mindtek.R
import br.com.fiap.mindtek.components.PrimaryButton
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import br.com.fiap.mindtek.ui.theme.EmotionTheme
import androidx.compose.foundation.Canvas
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.Stroke

@Composable
fun FearScreen(navController: NavController) {
    val emotionName = "Medo"
    val emotionColor = EmotionTheme.color(emotionName)
    val emotionEmoji = EmotionTheme.emoji(emotionName)

    var selectedDuration by remember { mutableStateOf("5min") }
    var selectedAudio by remember { mutableStateOf("Sem Som") }
    var isSessionActive by remember { mutableStateOf(false) }
    var remainingTime by remember { mutableStateOf(0L) }
    val label = remember { mutableStateOf("Inspire") }
    val animatedSize = remember { Animatable(120f) }
    val timerOpacity = remember { Animatable(0f) }

    val context = LocalContext.current
    var mediaPlayer: MediaPlayer? by remember { mutableStateOf(null) }

    val durationInMillis = when (selectedDuration) {
        "1min" -> 60 * 1000L
        "5min" -> 5 * 60 * 1000L
        "10min" -> 10 * 60 * 1000L
        else -> 5 * 60 * 1000L
    }

    val formattedTime = remember(remainingTime) {
        val minutes = (remainingTime / 1000) / 60
        val seconds = (remainingTime / 1000) % 60
        String.format("%02d:%02d", minutes, seconds)
    }

    LaunchedEffect(isSessionActive, selectedAudio) {
        mediaPlayer?.stop()
        mediaPlayer?.release()
        mediaPlayer = null

        if (isSessionActive && selectedAudio != "Sem Som") {
            val audioResId = when (selectedAudio) {
                "Som da Floresta" -> R.raw.forest_sound
                "Som da Chuva" -> R.raw.rain_sound
                else -> null
            }
            audioResId?.let {
                try {
                    mediaPlayer = MediaPlayer.create(context, it)
                    mediaPlayer?.isLooping = true
                    mediaPlayer?.start()
                } catch (e: Exception) {
                    mediaPlayer = null
                }
            }
        }
    }

    LaunchedEffect(isSessionActive) {
        if (isSessionActive) {
            remainingTime = durationInMillis
            timerOpacity.animateTo(1f, tween(500))

            val animationJob = launch {
                while (isActive && remainingTime > 0) {
                    label.value = "Inspire"
                    animatedSize.animateTo(180f, tween(4000))
                    if (!isActive || remainingTime <= 0) break
                    label.value = "Expire"
                    animatedSize.animateTo(120f, tween(6000))
                }
            }

            val timerJob = launch {
                while (isActive && remainingTime > 0) {
                    delay(1000L)
                    remainingTime -= 1000L
                }
                isSessionActive = false
            }

            animationJob.join()
            timerJob.join()
            timerOpacity.animateTo(0f, tween(500))
        } else {
            timerOpacity.animateTo(0f, tween(500))
            animatedSize.snapTo(120f)
            label.value = "Inspire"
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            mediaPlayer?.release()
            mediaPlayer = null
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Duração:",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(8.dp))
        DurationSelectionMenu(selectedDuration) {
            if (!isSessionActive) selectedDuration = it
        }

        Spacer(Modifier.height(16.dp))
        Text(
            "Som ambiente:",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(8.dp))
        AudioSelectionDropdown(selectedAudio) {
            selectedAudio = it
        }

        Spacer(Modifier.height(24.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = emotionEmoji, style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.width(8.dp))
            Text(
                "Medo",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }
        Spacer(Modifier.height(8.dp))
        Text(
            "Vamos olhar para essa preocupação de forma prática. Use os controles abaixo e reflita em seguida.",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(16.dp))
        Text(
            text = if (isSessionActive || timerOpacity.value > 0f)
                "Tempo restante: $formattedTime" else "",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.alpha(timerOpacity.value)
        )

        Spacer(Modifier.height(8.dp))
        Box(
            modifier = Modifier.size(180.dp),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.size(animatedSize.value.dp)) {
                val radius = size.minDimension / 2f
                val center = Offset(size.width / 2f, size.height / 2f)
                drawCircle(color = emotionColor.copy(alpha = 0.25f), radius = radius, center = center)
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            emotionColor.copy(alpha = 0.5f),
                            emotionColor.copy(alpha = 0.15f),
                            Color.Transparent
                        ),
                        center = center,
                        radius = radius
                    )
                )
                drawCircle(
                    color = emotionColor.copy(alpha = 0.7f),
                    radius = radius - 1.5.dp.toPx(),
                    center = center,
                    style = Stroke(width = 3.dp.toPx())
                )
            }
            Text(
                label.value,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium
            )
        }

        Spacer(Modifier.height(16.dp))
        PrimaryButton(
            text = if (isSessionActive) "Parar" else "Começar",
            onClick = { isSessionActive = !isSessionActive }
        )

        Spacer(Modifier.height(16.dp))
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium,
            color = emotionColor.copy(alpha = 0.12f)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text("Quão provável e quão impactante?", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                var prob by remember { mutableStateOf(3f) }
                var impact by remember { mutableStateOf(5f) }
                Text("Probabilidade: ${prob.toInt()} / 10", style = MaterialTheme.typography.bodySmall)
                Slider(value = prob, onValueChange = { prob = it }, valueRange = 0f..10f, steps = 9)
                Spacer(Modifier.height(6.dp))
                Text("Impacto: ${impact.toInt()} / 10", style = MaterialTheme.typography.bodySmall)
                Slider(value = impact, onValueChange = { impact = it }, valueRange = 0f..10f, steps = 9)
                Spacer(Modifier.height(8.dp))
                val reflection = remember(prob to impact) {
                    when {
                        prob <= 3f && impact <= 4f -> "Parece pouco provável e de baixo impacto. Talvez valha seguir com o plano e apenas observar."
                        prob <= 3f && impact > 4f -> "Pouco provável, mas impactante. O que você pode preparar como plano B simples?"
                        prob > 3f && impact <= 4f -> "Mais provável, porém baixo impacto. Quais pequenos passos reduzem o incômodo hoje?"
                        else -> "Probabilidade e impacto maiores. Qual apoio imediato você pode buscar e qual primeiro passo realista fazer agora?"
                    }
                }
                Text(reflection, style = MaterialTheme.typography.bodySmall)
            }
        }

        Spacer(Modifier.height(24.dp))
        OutlinedButton(
            onClick = { navController.navigate("home") },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
            shape = MaterialTheme.shapes.medium,
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Icon(
                imageVector = Icons.Filled.ArrowBack,
                contentDescription = "Voltar",
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Voltar para a Home",
                style = MaterialTheme.typography.labelLarge
            )
        }
    }
}

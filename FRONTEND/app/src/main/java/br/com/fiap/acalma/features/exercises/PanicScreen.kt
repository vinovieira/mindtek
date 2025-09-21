package br.com.fiap.mindtek.features.exercises

import android.media.MediaPlayer
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.Canvas
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.Stroke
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

@Composable
fun DurationSelectionMenu(
    selectedDuration: String,
    onDurationSelected: (String) -> Unit
) {
    val durations = listOf("1min", "5min", "10min")
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        durations.forEach { duration ->
            val isSelected = duration == selectedDuration
            Button(
                onClick = { onDurationSelected(duration) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent,
                    contentColor = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.primary
                ),
                border = if (!isSelected) BorderStroke(
                    1.dp,
                    MaterialTheme.colorScheme.primary
                ) else null,
                elevation = ButtonDefaults.buttonElevation(0.dp),
                shape = MaterialTheme.shapes.medium
            ) {
                Text(duration)
            }
        }
    }
}

@Composable
fun AudioSelectionDropdown(
    selectedAudio: String,
    onAudioSelected: (String) -> Unit
) {
    val audios = listOf("Som da Floresta", "Som da Chuva", "Sem Som")
    var expanded by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxWidth(0.8f)
    ) {
        OutlinedTextField(
            value = selectedAudio,
            onValueChange = {},
            readOnly = true,
            trailingIcon = {
                IconButton(onClick = { expanded = true }) {
                    Icon(
                        imageVector = Icons.Default.ArrowDropDown,
                        contentDescription = "Expandir menu"
                    )
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = true }
        )
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            audios.forEach { audio ->
                DropdownMenuItem(
                    text = { Text(audio) },
                    onClick = {
                        onAudioSelected(audio)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun PanicScreen(navController: NavController) {
    val emotionName = "Pânico"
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
        "1min" -> 60_000L
        "5min" -> 5 * 60_000L
        "10min" -> 10 * 60_000L
        else -> 5 * 60_000L
    }

    val formattedTime = remember(remainingTime) {
        val minutes = (remainingTime / 1000) / 60
        val seconds = (remainingTime / 1000) % 60
        "%02d:%02d".format(minutes, seconds)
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
                mediaPlayer = MediaPlayer.create(context, it)?.apply {
                    isLooping = true
                    start()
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
                    delay(1000)
                    remainingTime -= 1000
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

        // Título com emoji e cor padronizados
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = emotionEmoji, style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                emotionName,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }

        Spacer(Modifier.height(8.dp))

        Text(
            "Respire, você está seguro. Acompanhe o círculo para guiar sua respiração.",
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface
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
                // Base preenchida suave
                drawCircle(
                    color = emotionColor.copy(alpha = 0.25f),
                    radius = radius,
                    center = center
                )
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
                // Perímetro nítido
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




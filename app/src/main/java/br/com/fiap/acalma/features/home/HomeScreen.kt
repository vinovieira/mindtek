package br.com.fiap.mindtek.features.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.SentimentDissatisfied
import androidx.compose.material.icons.outlined.SentimentNeutral
import androidx.compose.material.icons.outlined.SentimentVeryDissatisfied
import androidx.compose.material.icons.outlined.SentimentVerySatisfied
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.stringResource
import br.com.fiap.mindtek.R
import androidx.navigation.NavController
import br.com.fiap.mindtek.components.EmotionCard
import br.com.fiap.mindtek.components.PrimaryButton
import br.com.fiap.mindtek.components.SurfaceCard
import br.com.fiap.mindtek.model.EmotionCardModel
import br.com.fiap.mindtek.ui.theme.EmotionTheme
import androidx.compose.ui.text.font.FontWeight


@Composable
fun HomeScreen(navController: NavController) {
    val panicTitle = stringResource(R.string.emotion_panic)
    val anxietyTitle = stringResource(R.string.emotion_anxiety)
    val angerTitle = stringResource(R.string.emotion_anger)
    val fearTitle = stringResource(R.string.emotion_fear)
    
    val mockEmotions = listOf(
        EmotionCardModel(
            title = panicTitle,
            description = stringResource(R.string.emotion_panic_desc),
            icon = Icons.Outlined.SentimentVeryDissatisfied,
            color = EmotionTheme.color(panicTitle),
            emoji = EmotionTheme.emoji(panicTitle)
        ),
        EmotionCardModel(
            title = anxietyTitle,
            description = stringResource(R.string.emotion_anxiety_desc),
            icon = Icons.Outlined.SentimentDissatisfied,
            color = EmotionTheme.color(anxietyTitle),
            emoji = EmotionTheme.emoji(anxietyTitle)
        ),
        EmotionCardModel(
            title = angerTitle,
            description = stringResource(R.string.emotion_anger_desc),
            icon = Icons.Outlined.SentimentNeutral,
            color = EmotionTheme.color(angerTitle),
            emoji = EmotionTheme.emoji(angerTitle)
        ),
        EmotionCardModel(
            title = fearTitle,
            description = stringResource(R.string.emotion_fear_desc),
            icon = Icons.Outlined.SentimentVerySatisfied,
            color = EmotionTheme.color(fearTitle),
            emoji = EmotionTheme.emoji(fearTitle)
        )
    )
    
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 32.dp)
        ) {
            Text(
                text = stringResource(R.string.home_breathing_reminder),
                style = MaterialTheme.typography.displaySmall,
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = stringResource(R.string.home_description),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(32.dp))

            SurfaceCard(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = stringResource(R.string.home_immediate_help),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = stringResource(R.string.home_emotion_guide),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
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
                            onClick = {
                                when (emotion.title) {
                                    panicTitle -> navController.navigate("panic")
                                    anxietyTitle -> navController.navigate("anxiety")
                                    angerTitle -> navController.navigate("anger")
                                    fearTitle -> navController.navigate("fear")
                                }
                            }
                        )
                    }
                }
            }
        }
        
        // Botão flutuante de check-in no canto inferior direito
        ExtendedFloatingActionButton(
            onClick = { navController.navigate("checkin") },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(24.dp),
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            elevation = androidx.compose.material3.FloatingActionButtonDefaults.elevation(
                defaultElevation = 8.dp,
                pressedElevation = 12.dp
            )
        ) {
            Icon(
                imageVector = Icons.Filled.CheckCircle,
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Check-in",
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = FontWeight.Medium
                )
            )
        }
    }
}

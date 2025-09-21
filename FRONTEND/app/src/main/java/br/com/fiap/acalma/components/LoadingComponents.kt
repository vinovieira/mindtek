package br.com.fiap.mindtek.components

import androidx.compose.animation.core.EaseInOutCubic
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.geometry.Offset
import br.com.fiap.mindtek.R
import br.com.fiap.mindtek.ui.theme.gradientStart
import br.com.fiap.mindtek.ui.theme.gradientEnd
import br.com.fiap.mindtek.ui.theme.shadowMedium

@Composable
fun MindtekLoading(
    modifier: Modifier = Modifier,
    message: String? = null
) {
    val defaultMessage = stringResource(R.string.loading_message)
    val displayMessage = message ?: defaultMessage

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Loading spinner principal
        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            gradientStart,
                            gradientEnd
                        )
                    )
                )
                .shadow(
                    elevation = 12.dp,
                    shape = CircleShape,
                    spotColor = shadowMedium
                ),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(
                modifier = Modifier.size(60.dp),
                color = Color.White,
                strokeWidth = 4.dp,
                progress = 0.7f
            )
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Mensagem de loading
        Text(
            text = displayMessage,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface
            )
        )
    }
}

@Composable
fun PulseLoading(
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
            .size(48.dp)
            .clip(CircleShape)
            .background(
                Brush.radialGradient(
                    colors = listOf(
                        gradientStart,
                        gradientEnd
                    )
                )
            )
            .shadow(
                elevation = 8.dp,
                shape = CircleShape,
                spotColor = shadowMedium
            ),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(
            color = Color.White,
            strokeWidth = 3.dp,
            modifier = Modifier.size(32.dp)
        )
    }
}

@Composable
fun ShimmerLoading(
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(120.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant)
    )
}

@Composable
fun LoadingOverlay(
    isLoading: Boolean,
    content: @Composable () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        content()
        
        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.5f)),
                contentAlignment = Alignment.Center
            ) {
                MindtekLoading()
            }
        }
    }
}

@Composable
fun LoadingButton(
    text: String,
    onClick: () -> Unit,
    isLoading: Boolean = false,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    if (isLoading) {
        PrimaryButton(
            text = "",
            onClick = { },
            modifier = modifier,
            enabled = false,
            isLoading = true
        )
    } else {
        PrimaryButton(
            text = text,
            onClick = onClick,
            modifier = modifier,
            enabled = enabled
        )
    }
}

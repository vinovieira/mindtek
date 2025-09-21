package br.com.fiap.mindtek.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.stringResource
import br.com.fiap.mindtek.R
import br.com.fiap.mindtek.ui.theme.gradientStart
import br.com.fiap.mindtek.ui.theme.gradientEnd
import br.com.fiap.mindtek.ui.theme.gradientAccent

fun Typography.displayLargeWithMindtekGradient(): TextStyle {
    return this.displaySmall.merge(
        TextStyle(
            brush = Brush.horizontalGradient(
                colors = listOf(
                    gradientStart,
                    gradientAccent,
                    gradientEnd
                )
            ),
            fontWeight = FontWeight.Bold
        )
    )
}

@Composable
fun MindtekLogo(modifier: Modifier = Modifier, iconSize: Int = 40) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Ícone do logotipo padronizado
        Box(
            modifier = Modifier
                .size(iconSize.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Filled.SelfImprovement,
                contentDescription = "Mindtek Logo",
                tint = Color.White,
                modifier = Modifier.size((iconSize * 0.6f).dp)
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column {
            Text(
                text = "Mindtek",
                style = MaterialTheme.typography.displayLargeWithMindtekGradient()
            )

            // distância mais curta entre nome e tagline
            Spacer(modifier = Modifier.height(0.dp))

            Text(
                text = stringResource(R.string.app_tagline),
                style = MaterialTheme.typography.labelSmall.copy(
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = FontWeight.Medium
                )
            )
        }
    }
}

@Composable
fun MindtekLogoCompact(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(48.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.primary),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Filled.SelfImprovement,
            contentDescription = "Mindtek",
            tint = Color.White,
            modifier = Modifier.size(28.dp)
        )
    }
}

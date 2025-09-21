package br.com.fiap.mindtek.model

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector


data class EmotionCardModel(
    val title: String,
    val description: String = "",
    val icon: ImageVector,
    val color: Color,
    val emoji: String? = null,
)

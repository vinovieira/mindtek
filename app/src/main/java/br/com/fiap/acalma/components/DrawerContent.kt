package br.com.fiap.mindtek.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.launch
import androidx.compose.runtime.rememberCoroutineScope

@Composable
fun DrawerContent(
    navController: NavController,
    drawerState: DrawerState,
    onItemClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val iconTint = MaterialTheme.colorScheme.primary
    val scope = rememberCoroutineScope()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
            .padding(top = 12.dp, start = 16.dp, end = 16.dp, bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        DrawerHeader(
            navController = navController,
            onCloseClick = {
                scope.launch { drawerState.close() }
            }
        )

        DrawerMenuItem(
            label = "Início",
            icon = Icons.Default.Home,
            iconTint = iconTint
        ) {
            navController.navigate("home")
            onItemClick("home")
            scope.launch { drawerState.close() }
        }

        DrawerMenuItem(
            label = "Check-in",
            icon = Icons.Default.FavoriteBorder,
            iconTint = iconTint
        ) {
            navController.navigate("checkin")
            onItemClick("checkin")
            scope.launch { drawerState.close() }
        }

        DrawerMenuItem(
            label = "Progresso",
            icon = Icons.Default.BarChart,
            iconTint = iconTint
        ) {
            navController.navigate("progresso")
            onItemClick("progresso")
            scope.launch { drawerState.close() }
        }

        DrawerMenuItem(
            label = "Suporte",
            icon = Icons.AutoMirrored.Filled.Chat,
            iconTint = iconTint
        ) {
            navController.navigate("support")
            onItemClick("support")
            scope.launch { drawerState.close() }
        }

        DrawerMenuItem(
            label = "Sair",
            icon = Icons.AutoMirrored.Filled.ExitToApp,
            iconTint = iconTint
        ) {
            navController.navigate("login")
            onItemClick("login")
            scope.launch { drawerState.close() }
        }
    }
}

@Composable
private fun DrawerHeader(
    navController: NavController,
    onCloseClick: () -> Unit
) {
    Row(

        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            MindtekLogo()
            Spacer(modifier = Modifier.width(8.dp))
        }
        IconButton(onClick = {
            println("Botão de fechar clicado")
            onCloseClick()
        }) {
            Icon(
                imageVector = Icons.Default.Close,
                contentDescription = "Fechar",
                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
        }
    }
}

@Composable
private fun DrawerMenuItem(
    label: String,
    icon: ImageVector,
    iconTint: Color,
    onClick: () -> Unit
) {
    ListItem(
        headlineContent = { Text(text = label) },
        leadingContent = {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = iconTint
            )
        },
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    )
}
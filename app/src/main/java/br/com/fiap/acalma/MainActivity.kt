package br.com.fiap.mindtek

import android.annotation.SuppressLint
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.launch
import br.com.fiap.mindtek.components.AppTopBar
import br.com.fiap.mindtek.components.DrawerContent
import br.com.fiap.mindtek.navigation.AppNavigation
import br.com.fiap.mindtek.network.NetworkConfig
import br.com.fiap.mindtek.ui.theme.MindtekTheme

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Inicializar configuração de rede
        NetworkConfig.initialize(this)
        
        // Configurar para desenvolvimento (usar mock APIs)
        NetworkConfig.configureForDevelopment()
        
        enableEdgeToEdge()
        setContent {
            MindtekTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    AppWithNavigation()
                }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppWithNavigation() {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val noTopBarRoutes = listOf("login", "register", "terms")
    val currentBackStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry.value?.destination?.route

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            DrawerContent(
                navController = navController,
                drawerState = drawerState,
                onItemClick = { route ->
                    navController.navigate(route) {
                        launchSingleTop = true
                    }
                    scope.launch { drawerState.close() }
                }
            )
        }
    ) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                if (currentRoute !in noTopBarRoutes) {
                    AppTopBar(
                        title = "mindtek",
                        onMenuClick = { scope.launch { drawerState.open() } }
                    )
                }
            }
        ) { innerPadding ->
            AppNavigation(
                navController = navController,
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Preview(showBackground = true)
@Composable
fun AppWithNavigationPreview() {
    MindtekTheme {
        AppWithNavigation()
    }
}
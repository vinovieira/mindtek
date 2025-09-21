package br.com.fiap.mindtek.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import br.com.fiap.mindtek.features.exercises.AnxietyScreen
import br.com.fiap.mindtek.features.checkin.CheckInScreen
import br.com.fiap.mindtek.features.auth.LoginScreen
import br.com.fiap.mindtek.features.exercises.PanicScreen
import br.com.fiap.mindtek.features.auth.RegisterScreen
import br.com.fiap.mindtek.features.auth.TermsAndPrivacyScreen
import br.com.fiap.mindtek.features.exercises.AngerScreen
import br.com.fiap.mindtek.features.exercises.FearScreen
import br.com.fiap.mindtek.features.home.HomeScreen
import br.com.fiap.mindtek.features.progress.ProgressScreen
import br.com.fiap.mindtek.features.support.SupportScreen


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppNavigation(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = "login",
        modifier = modifier
    ) {
        composable("login") { LoginScreen(navController) }
        composable("register") { RegisterScreen(navController) }
        composable("terms") { TermsAndPrivacyScreen(navController) }
        composable("home") { HomeScreen(navController) }
        composable("support") { SupportScreen(navController) }
        composable("progresso") { ProgressScreen(navController) }
        composable("checkin") { CheckInScreen(navController) }
        composable("panic") { PanicScreen(navController) }
        composable("anxiety") { AnxietyScreen(navController) }
        composable("anger") { AngerScreen(navController) }
        composable("fear") { FearScreen(navController) }

    }
}
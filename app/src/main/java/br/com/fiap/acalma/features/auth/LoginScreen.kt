package br.com.fiap.mindtek.features.auth

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.stringResource
import br.com.fiap.mindtek.R
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import br.com.fiap.mindtek.features.auth.components.CustomTextField
import br.com.fiap.mindtek.components.MindtekLogo
import br.com.fiap.mindtek.components.PrimaryButton
import br.com.fiap.mindtek.ui.components.InlinePrompt
import br.com.fiap.mindtek.ui.theme.MindtekTheme
import br.com.fiap.mindtek.viewmodel.LoginState
import br.com.fiap.mindtek.viewmodel.LoginViewModel

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun LoginScreen(navController: NavController, viewModel: LoginViewModel = viewModel()) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val loginState by viewModel.loginState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        MindtekLogo()
        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = stringResource(R.string.login_title),
            style = MaterialTheme.typography.titleMedium,
            maxLines = 1
        )

        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = stringResource(R.string.login_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            maxLines = 1
        )

        Spacer(modifier = Modifier.height(24.dp))
        CustomTextField(
            value = email,
            onValueChange = { email = it },
            placeholder = stringResource(R.string.login_email_hint),
            leadingIcon = Icons.Filled.Person,
        )
        Spacer(modifier = Modifier.height(16.dp))
        CustomTextField(
            value = password,
            onValueChange = { password = it },
            placeholder = stringResource(R.string.login_password_hint),
            leadingIcon = Icons.Filled.Key,
            isPassword = true
        )
        Spacer(modifier = Modifier.height(24.dp))
        PrimaryButton(
            text = stringResource(R.string.login_button),
            onClick = {
                viewModel.loginUser(email, password)
            }
        )
        Spacer(modifier = Modifier.height(16.dp))
        InlinePrompt(
            text = stringResource(R.string.login_no_account) + " ",
            actionText = stringResource(R.string.login_register_link),
            onActionClick = { navController.navigate("register") }
        )

        when (val state = loginState) {
            is LoginState.Loading -> {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
            }
            is LoginState.Success -> {
                LaunchedEffect(state) {
                    navController.navigate("home") {
                        popUpTo("login") { inclusive = true }
                    }
                }
                Text("Login bem-sucedido: ${state.loginResponse.username ?: "Usuário"}")
            }
            is LoginState.Error -> {
                Text(
                    text = "Erro: ${state.message}",
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            else -> {}
        }
    }
}

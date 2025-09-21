package br.com.fiap.mindtek.features.auth

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.stringResource
import br.com.fiap.mindtek.R
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import br.com.fiap.mindtek.features.auth.components.CustomTextField
import br.com.fiap.mindtek.components.MindtekLogo
import br.com.fiap.mindtek.components.PrimaryButton
import br.com.fiap.mindtek.ui.components.InlinePrompt
import br.com.fiap.mindtek.viewmodel.RegisterViewModel

@Composable
fun RegisterScreen(
    navController: NavController,
    viewModel: RegisterViewModel = viewModel()
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var showError by remember { mutableStateOf<String?>(null) }

    val registerState by viewModel.registerState.collectAsState()
    val error by viewModel.error.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(registerState, error) {
        if (registerState != null) {
            snackbarHostState.showSnackbar("Registro bem-sucedido!")
            navController.navigate("login") {
                popUpTo(navController.graph.startDestinationId)
            }
        }
        error?.let {
            showError = it
        }
    }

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
            text = stringResource(R.string.register_title),
            style = MaterialTheme.typography.titleMedium,
            maxLines = 1
        )

        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = stringResource(R.string.register_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            maxLines = 1
        )

        Spacer(modifier = Modifier.height(24.dp))
        CustomTextField(
            value = name,
            onValueChange = { name = it },
            placeholder = stringResource(R.string.register_name_hint),
            leadingIcon = Icons.Filled.Person,
        )
        Spacer(modifier = Modifier.height(16.dp))
        CustomTextField(
            value = email,
            onValueChange = { email = it },
            placeholder = stringResource(R.string.register_email_hint),
            leadingIcon = Icons.Filled.Email,
        )
        Spacer(modifier = Modifier.height(16.dp))
        CustomTextField(
            value = password,
            onValueChange = { password = it },
            placeholder = stringResource(R.string.register_password_hint),
            leadingIcon = Icons.Filled.Key,
            isPassword = true
        )
        Spacer(modifier = Modifier.height(16.dp))
        CustomTextField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            placeholder = stringResource(R.string.register_confirm_hint),
            leadingIcon = Icons.Filled.Key,
            isPassword = true
        )

        showError?.let {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
        val passwordMismatchError = stringResource(R.string.validation_password_mismatch)
        val requiredFieldError = stringResource(R.string.validation_required_field)
        
        PrimaryButton(
            text = stringResource(R.string.register_button),
            onClick = {
                if (password != confirmPassword) {
                    showError = passwordMismatchError
                } else if (name.isBlank() || email.isBlank() || password.isBlank()) {
                    showError = requiredFieldError
                } else {
                    showError = null
                    viewModel.registerUser(name, email, password, confirmPassword)
                }
            }
        )
        Spacer(modifier = Modifier.height(16.dp))
        InlinePrompt(
            text = stringResource(R.string.register_terms) + " ",
            actionText = stringResource(R.string.register_terms_link),
            onActionClick = { navController.navigate("terms") }
        )

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}

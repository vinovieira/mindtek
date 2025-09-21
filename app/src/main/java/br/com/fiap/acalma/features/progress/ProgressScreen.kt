package br.com.fiap.mindtek.features.progress

import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.stringResource
import br.com.fiap.mindtek.R
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import br.com.fiap.mindtek.features.progress.contents.HistoryContent
import br.com.fiap.mindtek.features.progress.contents.OverviewContent
import br.com.fiap.mindtek.components.HorizontalMenu
import br.com.fiap.mindtek.viewmodel.ProgressViewModel

@Composable
fun ProgressScreen(navController: NavController) {
    val overviewTab = stringResource(R.string.progress_overview)
    val historyTab = stringResource(R.string.progress_history)
    val tabs = listOf(overviewTab, historyTab)
    var selectedTab by remember { mutableStateOf(tabs[0]) }

    val progressViewModel: ProgressViewModel = viewModel()
    val progressState by progressViewModel.progressState.collectAsState()
    val isLoading by progressViewModel.isLoading.collectAsState()
    val error by progressViewModel.error.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        HorizontalMenu(
            sections = tabs,
            selected = selectedTab,
            onSectionSelected = { selectedTab = it }
        )

        when {
            isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            error != null -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = stringResource(R.string.error_message) + ": $error")
                        Text(
                            text = stringResource(R.string.button_retry),
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }
                }
            }
            progressState != null -> {
                when (selectedTab) {
                    overviewTab -> OverviewContent(progressState!!)
                    historyTab -> HistoryContent(progressState!!)
                }
            }
        }
    }
}

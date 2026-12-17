package com.example.demoproject.ui.stats

import android.content.res.Configuration
import android.text.format.DateUtils
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.demoproject.domain.AppError
import com.example.demoproject.ui.theme.CpStatsTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatsScreen( cfHandle: String,
                 lcUsername: String,
                 modifier: Modifier = Modifier,
                 viewModel: StatsViewModel = viewModel(factory = StatsViewModel.Factory)) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    // TODO 3: val isRefreshing, collected from viewModel.isRefreshing
    val isRefreshing by viewModel.isRefreshing.collectAsStateWithLifecycle()

    LaunchedEffect(cfHandle, lcUsername) {
        viewModel.load(cfHandle, lcUsername)
    }
    PullToRefreshBox(
        isRefreshing = isRefreshing,
        onRefresh = viewModel::refreshAll,
        modifier = modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatCard(platformName = "Codeforces", username = cfHandle, state = state.codeforces, onRetry = viewModel::retryCodeforces)
            StatCard(platformName = "LeetCode", username = lcUsername, state = state.leetcode, onRetry = viewModel::retryLeetCode)
        }
    }
}

@Composable
fun StatCard(
    platformName: String,
    username: String,
    state: PlatformState,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "$platformName • $username", style = MaterialTheme.typography.titleMedium)
            when (state) {
                PlatformState.Loading -> CircularProgressIndicator()
                is PlatformState.Ready -> {
                    Text(
                        text = "${state.solved}",
                        style = MaterialTheme.typography.displayMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(text = "problems solved")
                    Text(
                        text = "Updated ${DateUtils.getRelativeTimeSpanString(state.lastUpdatedMillis)}",
                        style = MaterialTheme.typography.bodySmall
                    )
                    state.refreshError?.let { error ->
                        Text(
                            // TODO 3: the text: errorMessage(error), then ". Showing your saved number."
                            text = "${errorMessage(error)}. Showing your saved number.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
                is PlatformState.Error -> {
                    Text(text = errorMessage(state.error), color = MaterialTheme.colorScheme.error)
                    Button(onClick = onRetry) { Text("Retry") }
                }
            }
        }
    }
}

private fun errorMessage(error: AppError): String = when (error) {
    AppError.NoInternet -> "No internet connection"
    is AppError.Server -> "Server problem (${error.code})"
    AppError.Timeout -> "The server took too long to reply"
    AppError.UserNotFound -> "Username not found"
    AppError.Unexpected -> "Something went wrong"
}

@Preview(name = "Light")
@Preview(name = "Dark", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun StatCardPreview() {
    CpStatsTheme(dynamicColor = false) {
        StatCard(platformName = "Codeforces", username = "tourist", state = PlatformState.Ready(123, 0L), onRetry = {})
    }
}
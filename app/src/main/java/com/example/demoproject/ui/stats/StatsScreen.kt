package com.example.demoproject.ui.stats

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.demoproject.ui.theme.CpStatsTheme

@Composable
fun StatsScreen( cfHandle: String,
                 lcUsername: String,
                 modifier: Modifier = Modifier,
                 viewModel: StatsViewModel = viewModel(factory = StatsViewModel.Factory)) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(cfHandle) {
        viewModel.load(cfHandle)
    }
    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        StatCard(platformName = "Codeforces", username = cfHandle, solved = state.codeforcesSolved)
        StatCard(platformName = "LeetCode", username = lcUsername, solved = 456)
    }
}

@Composable
fun StatCard(platformName: String, username: String, solved: Int?, modifier: Modifier = Modifier) {
    Card(modifier = modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "$platformName • $username", style = MaterialTheme.typography.titleMedium)
            Text(
                text = solved?.toString() ?: "-",
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Text(text = "problems solved")
        }
    }
}

@Preview(name = "Light")
@Preview(name = "Dark", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun StatCardPreview() {
    CpStatsTheme(dynamicColor = false) {
        StatCard(platformName = "Codeforces", username = "tourist", solved = 123)
    }
}
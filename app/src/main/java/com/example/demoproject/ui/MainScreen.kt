package com.example.demoproject.ui

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.demoproject.ui.revision.RevisionScreen
import com.example.demoproject.ui.stats.StatsScreen

enum class AppTab { STATS, REVISION }

@Composable
fun MainScreen(cfHandle: String, lcUsername: String) {
    var selectedTab by rememberSaveable { mutableStateOf(AppTab.STATS) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = selectedTab == AppTab.STATS,
                    onClick = { selectedTab = AppTab.STATS },
                    icon = { Icon(Icons.Default.Star, contentDescription = null) },
                    label = { Text("Stats") }
                )
                NavigationBarItem(
                    selected = selectedTab == AppTab.REVISION,
                    onClick = { selectedTab = AppTab.REVISION },
                    icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = null) },
                    label = { Text("Revision") }
                )
            }
        }
    ) { innerPadding ->
        when (selectedTab) {
            AppTab.STATS -> StatsScreen(
                cfHandle = cfHandle,
                lcUsername = lcUsername,
                modifier = Modifier.padding(innerPadding)
            )
            AppTab.REVISION -> RevisionScreen(Modifier.padding(innerPadding))
        }
    }
}
package com.example.demoproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import com.example.demoproject.ui.MainScreen
import com.example.demoproject.ui.theme.CpStatsTheme
import com.example.demoproject.ui.usernames.UsernamesScreen
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.demoproject.ui.MainViewModel
import com.example.demoproject.ui.StartState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CpStatsTheme {
                val viewModel: MainViewModel = viewModel(factory = MainViewModel.Factory)
                val startState by viewModel.startState.collectAsStateWithLifecycle()

                when (val state = startState) {
                    StartState.Loading -> Surface(Modifier.fillMaxSize()) {}
                    StartState.NeedsUsernames -> UsernamesScreen(onSave = viewModel::saveUsernames)
                    is StartState.Ready -> MainScreen(
                        cfHandle = state.profile.codeforcesHandle,
                        // TODO 2: lcUsername, in the same way
                        lcUsername =  state.profile.leetcodeUsername
                    )
                }
            }
        }
    }
}

package com.example.demoproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import com.example.demoproject.ui.MainScreen
import com.example.demoproject.ui.theme.CpStatsTheme
import com.example.demoproject.ui.usernames.UsernamesScreen
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.demoproject.ui.MainViewModel
import com.example.demoproject.ui.StartState
import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CpStatsTheme {
                val viewModel: MainViewModel = viewModel(factory = MainViewModel.Factory)
                val startState by viewModel.startState.collectAsStateWithLifecycle()
                var isEditing by rememberSaveable { mutableStateOf(false) }

                when (val state = startState) {
                    StartState.Loading -> Surface(Modifier.fillMaxSize()) {}
                    StartState.NeedsUsernames -> UsernamesScreen(onSave = viewModel::saveUsernames)
                    is StartState.Ready -> if (isEditing) {
                        BackHandler { isEditing = false }
                        UsernamesScreen(
                            initialCf = state.profile.codeforcesHandle,
                            initialLc = state.profile.leetcodeUsername,
                            onSave = { cf, lc ->
                                // TODO 2: save the usernames with the viewModel
                                viewModel.saveUsernames(cf, lc)

                                // TODO 3: stop editing
                                isEditing = false
                            }
                        )
                    } else {
                        MainScreen(
                            cfHandle = state.profile.codeforcesHandle,
                            lcUsername = state.profile.leetcodeUsername,
                            onEditUsernames = { isEditing = true }
                        )
                    }
                }
            }
        }
    }
}

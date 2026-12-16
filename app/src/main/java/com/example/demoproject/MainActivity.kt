package com.example.demoproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.demoproject.ui.MainScreen
import com.example.demoproject.ui.theme.CpStatsTheme
import com.example.demoproject.ui.usernames.UsernamesScreen
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CpStatsTheme {
                var cfHandle by rememberSaveable { mutableStateOf("") }
                var lcUsername by rememberSaveable { mutableStateOf("") }

                if (cfHandle.isBlank() || lcUsername.isBlank()) {
                    UsernamesScreen(
                        onSave = { cf, lc ->
                            cfHandle = cf
                            lcUsername = lc
                            // TODO 3: save lc in the same way
                        }
                    )
                } else {
                    MainScreen()
                }
            }
        }
    }
}

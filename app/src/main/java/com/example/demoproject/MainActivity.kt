package com.example.demoproject

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.example.demoproject.domain.countSolvedProblems
import com.example.demoproject.ui.MainScreen
import com.example.demoproject.ui.theme.CpStatsTheme
import com.example.demoproject.ui.usernames.UsernamesScreen
import retrofit2.HttpException
import java.io.IOException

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
                        }
                    )
                } else {

                    MainScreen(cfHandle = cfHandle, lcUsername = lcUsername)
                }
            }
        }
    }
}

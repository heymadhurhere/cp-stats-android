package com.example.demoproject.ui.usernames

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

@Composable
fun UsernamesScreen(initialCf: String = "",
                    initialLc: String = "", onSave: (String, String) -> Unit) {
    var cf by rememberSaveable { mutableStateOf(initialCf) }
    var lc by rememberSaveable { mutableStateOf(initialLc) }

    var showErrors by rememberSaveable { mutableStateOf(false) }

    val cfError = isInvalidUsername(cf)
    val lcError = isInvalidUsername(lc)

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Your usernames", style = MaterialTheme.typography.headlineMedium)

            OutlinedTextField(
                value = cf,
                onValueChange = { cf = it },
                label = { Text("Codeforces handle") },
                singleLine = true,
                isError = showErrors && cfError,
                supportingText = { if (showErrors && cfError) Text("Enter your handle without spaces") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = lc,
                onValueChange = { lc = it },
                label = { Text("LeetCode username") },
                singleLine = true,
                isError = showErrors && lcError,
                supportingText = { if (showErrors && lcError) Text("Enter your username without spaces") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    if (cfError || lcError) {
                        showErrors = true
                    } else {
                        onSave(cf.trim(), lc.trim())
                    }
                }
            ) {
                Text("Continue")
            }
        }
    }
}

private fun isInvalidUsername(text: String): Boolean {
    val name = text.trim()
    return name.isEmpty() || name.any { it.isWhitespace() }
}
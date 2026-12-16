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
fun UsernamesScreen(onSave: (String, String) -> Unit) {
    var cf by rememberSaveable { mutableStateOf("") }
    var lc by rememberSaveable() { mutableStateOf("") }
    // TODO 1: the same line for LeetCode, named lc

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
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = lc,
                onValueChange = { lc = it },
                label = { Text("Leetcode handle") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            // TODO 2: the same field for LeetCode
            //         change three things: value, onValueChange and label

            Button(onClick = { onSave(cf.trim(), lc.trim()) }) {
                Text("Continue")
            }
        }
    }
}
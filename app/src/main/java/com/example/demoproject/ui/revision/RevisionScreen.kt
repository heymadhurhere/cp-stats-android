package com.example.demoproject.ui.revision

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.TextButton
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.core.net.toUri
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.demoproject.domain.Platform

@Composable
fun RevisionScreen(
    modifier: Modifier = Modifier,
    viewModel: RevisionViewModel = viewModel(factory = RevisionViewModel.Factory)
) {
    var input by remember { mutableStateOf("") }
    val links by viewModel.links.collectAsStateWithLifecycle()
    val inputError by viewModel.inputError.collectAsStateWithLifecycle()
    val context = LocalContext.current
    var showClearDialog by rememberSaveable { mutableStateOf(false) }

    if (showClearDialog) {
        AlertDialog(
            onDismissRequest = { showClearDialog = false },
            title = { Text("Clear all links?") },
            text = { Text("This deletes all ${links.size} saved links. You can't undo it.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        // TODO 2: delete all the links
                        viewModel.clearAll()
                        // TODO 3: close the dialog
                        showClearDialog = false
                    }
                ) {
                    Text("Delete all")
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = input,
            onValueChange = { input = it
                viewModel.clearError() },
            isError = inputError != null,
            supportingText = { inputError?.let { Text(it) } },
            label = { Text("Problem link") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(
                onClick = {
                    viewModel.addLink(input, onSaved = { input = "" })
                }
            ) {
                Text("Save")
            }
            OutlinedButton(
                onClick = { showClearDialog = true },
                enabled = links.isNotEmpty()
            ) {
                Text("Clear all")
            }
        }
        if (links.isEmpty()) {
            Text(
                // TODO 2: text = "No links yet. Paste one above to save it."
                text = "No links yet. Paste one above to save it.",
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        LazyColumn {
            items(links, key = { it.id }) { link ->
                LinkRow(
                    link = link.label,
                    platform = link.platform,
                    onOpen = { openLink(context, link.url) },
                    onDelete = { viewModel.delete(link) }
                )
            }
        }
    }
}

@Composable
fun LinkRow(link: String, platform: Platform, onOpen: () -> Unit, onDelete: () -> Unit, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth().clickable(onClick = onOpen),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        PlatformBadge(platform)
        Text(text = link, modifier = Modifier.weight(1f))
        IconButton(onClick = onDelete) {
            Icon(Icons.Default.Delete, contentDescription = "Delete $link")
        }
    }
}

@Composable
fun PlatformBadge(platform: Platform) {
    val text = when (platform) {
        Platform.CODEFORCES -> "Codeforces"
        // TODO 3: the other two platforms
        Platform.LEETCODE -> "LeetCode"
        Platform.OTHER -> "Other"
    }
    val color = when (platform) {
        Platform.CODEFORCES -> MaterialTheme.colorScheme.primaryContainer
        Platform.LEETCODE -> MaterialTheme.colorScheme.tertiaryContainer
        Platform.OTHER -> MaterialTheme.colorScheme.surfaceVariant
    }
    Surface(color = color, shape = MaterialTheme.shapes.small) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

private fun openLink(context: Context, url: String) {
    try {
        context.startActivity(Intent(Intent.ACTION_VIEW, url.toUri()))
    } catch (e: ActivityNotFoundException) {
        Toast.makeText(context, "No app can open this link", Toast.LENGTH_SHORT).show()
    }
}
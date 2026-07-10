package com.titan.ide.feature.settings

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.titan.ide.core.model.AIProvider

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AISettingsScreen(
    viewModel: AISettingsViewModel = hiltViewModel()
) {
    val providers by viewModel.providers.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("AI Providers") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { /* TODO: Show Add Provider Dialog */ }) {
                Icon(Icons.Default.Add, contentDescription = "Add Provider")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(providers) { provider ->
                AIProviderItem(
                    provider = provider,
                    onEdit = { /* TODO */ },
                    onDelete = { viewModel.deleteProvider(provider.id) }
                )
            }
        }
    }
}

@Composable
fun AIProviderItem(
    provider: AIProvider,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    OutlinedCard {
        ListItem(
            headlineContent = { Text(provider.name) },
            supportingContent = { Text("${provider.modelName} (${provider.baseUrl})") },
            trailingContent = {
                Row {
                    IconButton(onClick = onEdit) {
                        Icon(Icons.Default.Edit, contentDescription = "Edit")
                    }
                    IconButton(onClick = onDelete) {
                        Icon(Icons.Default.Delete, contentDescription = "Delete")
                    }
                }
            }
        )
    }
}

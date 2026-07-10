package com.titan.ide.feature.projectmanager

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.titan.ide.core.model.Project
import com.titan.ide.core.model.ProjectType
import java.util.*

@Composable
fun CreateProjectDialog(
    onDismiss: () -> Unit,
    onConfirm: (Project) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var path by remember { mutableStateOf("/storage/emulated/0/TitanProjects/") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Create New Project") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Project Name") }
                )
                OutlinedTextField(
                    value = path,
                    onValueChange = { path = it },
                    label = { Text("Path") }
                )
            }
        },
        confirmButton = {
            Button(onClick = {
                onConfirm(
                    Project(
                        id = UUID.randomUUID().toString(),
                        name = name,
                        path = path + name,
                        lastAccessed = System.currentTimeMillis(),
                        type = ProjectType.ANDROID
                    )
                )
            }) {
                Text("Create")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

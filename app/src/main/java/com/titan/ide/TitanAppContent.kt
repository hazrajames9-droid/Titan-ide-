package com.titan.ide

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.titan.ide.feature.editor.EditorScreen
import com.titan.ide.feature.ai.AIChatScreen
import com.titan.ide.feature.settings.AISettingsScreen
import com.titan.ide.feature.terminal.TerminalScreen
import kotlinx.coroutines.launch

import com.titan.ide.feature.filemanager.FileManagerScreen
import com.titan.ide.feature.git.GitScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TitanAppContent() {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.Folder, contentDescription = null) },
                    label = { Text("Projects") },
                    selected = false,
                    onClick = {
                        navController.navigate("project_manager")
                        scope.launch { drawerState.close() }
                    }
                )
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.List, contentDescription = null) },
                    label = { Text("File Manager") },
                    selected = false,
                    onClick = {
                        navController.navigate("file_manager")
                        scope.launch { drawerState.close() }
                    }
                )
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.Chat, contentDescription = null) },
                    label = { Text("AI Assistant") },
                    selected = false,
                    onClick = {
                        navController.navigate("ai_chat")
                        scope.launch { drawerState.close() }
                    }
                )
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.Terminal, contentDescription = null) },
                    label = { Text("Terminal") },
                    selected = false,
                    onClick = {
                        navController.navigate("terminal")
                        scope.launch { drawerState.close() }
                    }
                )
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.Settings, contentDescription = null) },
                    label = { Text("AI Settings") },
                    selected = false,
                    onClick = {
                        navController.navigate("ai_settings")
                        scope.launch { drawerState.close() }
                    }
                )
            }
        }
    ) {
        NavHost(navController = navController, startDestination = "project_manager") {
            composable("project_manager") {
                ProjectManagerScreen(
                    onProjectClick = { project ->
                        navController.navigate("editor/${project.id}")
                    }
                )
            }
            composable(
                "editor/{projectId}",
                arguments = listOf(navArgument("projectId") { type = NavType.StringType })
            ) { backStackEntry ->
                val projectId = backStackEntry.arguments?.getString("projectId") ?: ""
                EditorScreen(projectId)
            }
            composable("file_manager") {
                FileManagerScreen(onFileClick = { file ->
                    // Navigate to editor with file path
                })
            }
            composable("git/{projectId}") { backStackEntry ->
                val projectId = backStackEntry.arguments?.getString("projectId") ?: ""
                GitScreen(projectId)
            }
            composable("ai_chat") {
                AIChatScreen()
            }
            composable("terminal") {
                TerminalScreen()
            }
            composable("ai_settings") {
                AISettingsScreen()
            }
        }
    }
}

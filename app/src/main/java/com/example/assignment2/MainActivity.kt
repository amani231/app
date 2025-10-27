package com.example.assignment2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Single source of truth for tasks
                    val tasks = remember { mutableStateListOf<String>() }
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "task_list"
                    ) {
                        composable(route = "task_list") {
                            TaskListScreen(
                                tasks = tasks,
                                onFabClick = {
                                    navController.navigate("create_task")
                                }
                            )
                        }
                        composable(route = "create_task") {
                            CreateTaskScreen(
                                onSaveTask = { newTask ->
                                    if (newTask.isNotBlank()) {
                                        tasks.add(newTask)
                                    }
                                    navController.popBackStack()
                                },
                                onBackClick = {
                                    navController.popBackStack()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
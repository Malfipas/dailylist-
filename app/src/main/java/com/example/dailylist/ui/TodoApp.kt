package com.example.dailylist.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.dailylist.ui.screen.CreateTodoScreen
import com.example.dailylist.ui.screen.EditTodoScreen
import com.example.dailylist.ui.screen.MainScreen

/**
 * 应用的根 Composable 函数，负责设置整个应用的导航结构。
 */
@Composable
fun TodoApp() {
    // 用于管理导航操作
    val navController = rememberNavController()

    // 定义了应用的所有可导航目的地
    NavHost(
        navController = navController,
        startDestination = "main"   // 指定应用启动时显示的默认页面
    ) {
        // 定义一个名为 "main" 的可导航目的地，对应 MainScreen
        composable("main") { MainScreen(navController, hiltViewModel()) }
        // 定义一个名为 "create" 的可导航目的地，对应 CreateTodoScreen
        composable("create") { CreateTodoScreen(navController, hiltViewModel()) }
        // 定义一个名为 "edit/{todoId}" 的可导航目的地，对应 EditTodoScreen
        composable("edit/{todoId}") { backStackEntry ->
            val todoId = backStackEntry.arguments?.getString("todoId")?.toLongOrNull() ?: -1L
            EditTodoScreen(navController, hiltViewModel(), todoId)
        }
    }
}
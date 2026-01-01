package com.example.dailylist.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.dailylist.viewmodel.TodoViewModel

/**
 * 新建待办事项页面的 Composable 函数。
 * 提供输入框用于创建新的待办事项，并提供保存和返回功能。
 * @param navController 用于页面导航的 NavController
 * @param viewModel 用于处理业务逻辑的 TodoViewModel
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateTodoScreen(navController: NavController, viewModel: TodoViewModel) {
    // 存储用户输入的标题和描述
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            // 定义顶部栏
            TopAppBar(
                title = { Text("新建待办事项") }, // 标题文本
                // 左侧导航图标
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        // 使用自动镜像的返回箭头图标
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "返回")
                    }
                }
            )
        },
        // 定义右下角悬浮按钮
        floatingActionButton = {
            FloatingActionButton(
                // 点击事件处理
                onClick = {
                    if (title.isNotBlank()) {
                        viewModel.addTodo(title, description)
                        navController.popBackStack() // 返回主页面
                    }
                }
            ) {
                Icon(Icons.Default.Check, contentDescription = "保存")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 标题输入框
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("标题") },
                modifier = Modifier.fillMaxWidth()
            )
            // 描述输入框
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("详细描述") },
                modifier = Modifier.fillMaxWidth(),
                maxLines = 5
            )
        }
    }
}
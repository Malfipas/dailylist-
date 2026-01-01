package com.example.dailylist.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckBoxOutlineBlank
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.ui.text.style.TextDecoration
import com.example.dailylist.viewmodel.TodoViewModel
import com.example.dailylist.data.TodoItem

/**
 * 应用主页面的 Composable 函数。
 * 显示所有待办事项的列表，并提供添加新待办事项的功能。
 * @param navController 用于页面导航的 NavController
 * @param viewModel 用于处理业务逻辑和获取 UI 状态的 TodoViewModel
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navController: NavController, viewModel: TodoViewModel) {
    // 获取最新的 UI 状态
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        // 定义右下角悬浮按钮
        floatingActionButton = {
            FloatingActionButton(
                // 点击按钮导航到新建页面
                onClick = { navController.navigate("create") }
            ) {
                Icon(Icons.Default.Add, contentDescription = "添加待办")
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(16.dp)
        ) {
            // 使用 items 函数遍历 uiState.todos 列表，为每个待办事项生成一个 TodoItemCard
            items(uiState.todos) { todo ->
                TodoItemCard(
                    todo = todo,
                    onToggleCompletion = { viewModel.toggleTodoCompletion(it) },
                    onClick = { navController.navigate("edit/${it.id}") }
                )
            }
        }
    }
}

/**
 * 显示单个待办事项的卡片 Composable 函数。
 * @param todo 需要显示的 TodoItem 对象
 * @param onToggleCompletion 点击复选框时的回调函数
 * @param onClick 点击卡片时的回调函数
 */
@Composable
fun TodoItemCard(todo: TodoItem, onToggleCompletion: (TodoItem) -> Unit, onClick: (TodoItem) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick(todo) },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 点击按钮时调用 onToggleCompletion 回调
            IconButton(onClick = { onToggleCompletion(todo) }) {
                // 显示图标
                Icon(
                    imageVector = if (todo.isCompleted) Icons.Default.CheckCircle else Icons.Default.CheckBoxOutlineBlank,
                    contentDescription = if (todo.isCompleted) "已完成" else "未完成",
                    tint = if (todo.isCompleted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = todo.title,
                    style = MaterialTheme.typography.titleMedium,
                    // 如果已完成，则添加删除线装饰
                    textDecoration = if (todo.isCompleted) TextDecoration.LineThrough else null
                )
                // 如果描述不为空，则显示描述文本
                if (todo.description.isNotEmpty()) {
                    Text(
                        text = todo.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        // 如果已完成，则描述也添加删除线装饰
                        textDecoration = if (todo.isCompleted) TextDecoration.LineThrough else null
                    )
                }
            }
        }
    }
}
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
import kotlinx.coroutines.launch
import com.example.dailylist.viewmodel.TodoViewModel

/**
 * 编辑待办事项页面的 Composable 函数。
 * 显示指定待办事项的现有信息，允许用户修改并保存，或删除该待办事项。
 * @param navController 用于页面导航的 NavController
 * @param viewModel 用于处理业务逻辑的 TodoViewModel
 * @param todoId 需要编辑的待办事项的唯一标识符
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditTodoScreen(navController: NavController, viewModel: TodoViewModel, todoId: Long) {
    // 用于存储用户编辑的标题和描述
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    // 控制删除确认弹窗的显示
    var isDeleting by remember { mutableStateOf(false) }
    // 获取当前组合上下文的协程作用域，用于启动协程
    val scope = rememberCoroutineScope()

    // 监听 ViewModel 的 uiState，当 todos 更新时，尝试加载对应 ID 的待办事项
    val uiState by viewModel.uiState.collectAsState()
    LaunchedEffect(uiState.todos, todoId) { // 监听 uiState.todos 和 todoId
        uiState.todos.find { it.id == todoId }?.let { todo ->
            title = todo.title
            description = todo.description
        }
    }

    // 如果 isDeleting 为 true，则显示删除确认弹窗
    if (isDeleting) {
        AlertDialog(
            onDismissRequest = { isDeleting = false },  // 点击弹窗外部区域时关闭弹窗
            title = { Text("确认删除") },
            text = { Text("您确定要删除此待办事项吗？") },
            // 确认按钮
            confirmButton = {
                TextButton(
                    // 点击确认按钮的处理逻辑
                    onClick = {
                        scope.launch {
                            viewModel.uiState.value.todos.find { it.id == todoId }?.let { todo ->
                                viewModel.deleteTodo(todo)
                                navController.popBackStack() // 删除后返回主页面
                            }
                        }
                        isDeleting = false
                    }
                ) { Text("是") }
            },
            // 取消按钮
            dismissButton = {
                TextButton(onClick = { isDeleting = false }) { Text("否") }
            }
        )
    }

    Scaffold(
        topBar = {
            // 定义顶部栏
            TopAppBar(
                title = { Text("编辑待办事项") },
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
                        scope.launch {  // 在协程中执行数据库操作
                            viewModel.uiState.value.todos.find { it.id == todoId }?.let { originalTodo ->
                                // 创建一个更新后的待办事项对象，使用新的标题和描述
                                val updatedTodo = originalTodo.copy(title = title, description = description)
                                viewModel.updateTodo(updatedTodo)
                                navController.popBackStack() // 保存后返回主页面
                            }
                        }
                    }
                }
            ) {
                Icon(Icons.Default.Check, contentDescription ="保存")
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
            // 删除按钮区域
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start
            ) {
                // 文本按钮
                TextButton(
                    onClick = { isDeleting = true }, // 触发删除确认弹窗
                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                ) { Text("删除") }
            }
        }
    }
}
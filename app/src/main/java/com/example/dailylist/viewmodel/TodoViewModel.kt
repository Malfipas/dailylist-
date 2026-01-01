package com.example.dailylist.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.example.dailylist.repository.TodoRepository
import com.example.dailylist.data.TodoItem

@HiltViewModel
class TodoViewModel @Inject constructor(
    private val repository: TodoRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(TodoUiState())
    val uiState: StateFlow<TodoUiState> = _uiState.asStateFlow()

    init {
        loadTodos()
        startAutoCleanup() // 启动自动清理任务
    }

    private fun loadTodos() {
        viewModelScope.launch {
            repository.getAllTodos().collect { todos ->
                _uiState.update { it.copy(todos = todos) }
            }
        }
    }

    private fun startAutoCleanup() {
        viewModelScope.launch {
            // 每分钟检查一次（可根据需要调整）
            kotlinx.coroutines.delay(60000)
            repository.deleteCompletedOlderThanADay()
            // 重新加载数据以反映删除
            loadTodos()
        }
    }

    fun addTodo(title: String, description: String) {
        viewModelScope.launch {
            val newTodo = TodoItem(title = title, description = description)
            repository.insertTodo(newTodo)
        }
    }

    fun updateTodo(todo: TodoItem) {
        viewModelScope.launch {
            repository.updateTodo(todo)
        }
    }

    fun deleteTodo(todo: TodoItem) {
        viewModelScope.launch {
            repository.deleteTodo(todo)
        }
    }

    fun toggleTodoCompletion(todo: TodoItem) {
        viewModelScope.launch {
            repository.updateTodo(todo.copy(isCompleted = !todo.isCompleted))
        }
    }
}

data class TodoUiState(
    val todos: List<TodoItem> = emptyList()
)
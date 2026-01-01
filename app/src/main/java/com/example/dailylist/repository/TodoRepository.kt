package com.example.dailylist.repository

import kotlinx.coroutines.flow.Flow
import java.time.Instant
import com.example.dailylist.data.TodoItem
import com.example.dailylist.database.TodoDao

/**
 * 数据仓库类，作为数据层和业务逻辑层（ViewModel）之间的中间层。
 * @param todoDao 通过依赖注入获得的 TodoDao 实例
 */
class TodoRepository(private val todoDao: TodoDao) {

    /**
     * 获取所有待办事项的 Flow 流。
     * 当数据库中的待办事项发生变化时，观察者会自动收到更新。
     * @return 一个包含所有 TodoItem 对象的 Flow 列表
     */
    fun getAllTodos(): Flow<List<TodoItem>> = todoDao.getAllTodos()

    /**
     * 根据 ID 获取单个待办事项。
     * @param id 待查询的待办事项的唯一标识符
     * @return 对应 ID 的 TodoItem 对象，如果不存在则返回 null
     */
    suspend fun getTodoById(id: Long): TodoItem? = todoDao.getTodoById(id)

    /**
     * 向数据库插入一个新的待办事项。
     * @param todo 需要插入的 TodoItem 对象
     * @return 新插入项的 ID
     */
    suspend fun insertTodo(todo: TodoItem): Long {
        return todoDao.insertTodo(todo)
    }

    /**
     * 更新数据库中的一个待办事项。
     * 如果待办事项的状态变为已完成且其 completedAt 时间戳为 null，则会自动设置 completedAt 为当前时间戳。
     * @param todo 包含更新后信息的 TodoItem 对象
     */
    suspend fun updateTodo(todo: TodoItem) {
        if (todo.isCompleted && todo.completedAt == null) {
            // 如果是新完成的，则更新对象，设置完成时间戳，并委托给 DAO 更新
            todoDao.updateTodo(todo.copy(completedAt = Instant.now().toEpochMilli()))
        } else {
            // 如果不是新完成的，或者状态变为未完成，直接更新对象
            todoDao.updateTodo(todo)
        }
    }

    /**
     * 从数据库中删除一个待办事项。
     * @param todo 需要删除的 TodoItem 对象
     */
    suspend fun deleteTodo(todo: TodoItem) {
        todoDao.deleteTodo(todo)
    }

    /**
     * 删除数据库中已完成且完成时间超过一天的待办事项
     */
    suspend fun deleteCompletedOlderThanADay() {
        val cutoffTime = Instant.now().minusSeconds(24 * 60 * 60).toEpochMilli()
        todoDao.deleteCompletedOlderThan(cutoffTime)
    }
}
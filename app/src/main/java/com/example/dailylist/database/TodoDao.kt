package com.example.dailylist.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import com.example.dailylist.data.TodoItem

/**
 * Data Access Object (DAO) 接口，定义了对 "todo_items" 数据库表进行操作的方法。
 * Room 会根据接口中的注解和方法签名自动生成实现代码。
 */
@Dao
interface TodoDao {
    /**
     * 查询所有待办事项，并按创建时间倒序排列（最新创建的在前）。
     * 返回一个 Flow，当数据库内容更新时，观察者会自动收到新数据。
     * @return 包含所有 TodoItem 对象的 Flow 列表
     */
    @Query("SELECT * FROM todo_items ORDER BY createdAt DESC")
    fun getAllTodos(): Flow<List<TodoItem>>

    /**
     * 根据 ID 查询单个待办事项。
     * @param id 待查询的待办事项的唯一标识符
     * @return 对应 ID 的 TodoItem 对象，如果不存在则返回 null
     */
    @Query("SELECT * FROM todo_items WHERE id = :id")
    suspend fun getTodoById(id: Long): TodoItem?

    /**
     * 向数据库插入一个新的待办事项。
     * @param todo 需要插入的 TodoItem 对象
     * @return 新插入项的 ID
     */
    @Insert
    suspend fun insertTodo(todo: TodoItem): Long

    /**
     * 更新数据库中已存在的待办事项。
     * @param todo 包含更新后信息的 TodoItem 对象
     */
    @Update
    suspend fun updateTodo(todo: TodoItem)

    /**
     * 从数据库中删除一个待办事项。
     * @param todo 需要删除的 TodoItem 对象
     */
    @Delete
    suspend fun deleteTodo(todo: TodoItem)

    /**
     * 删除数据库中已完成且完成时间早于指定时间戳的待办事项。
     * 用于实现“自动删除超过一天的已完成待办事项”功能。
     * @param cutoffTime 一个时间戳，只有完成时间早于该时间戳的已完成项才会被删除
     */
    @Query("DELETE FROM todo_items WHERE isCompleted = 1 AND completedAt IS NOT NULL AND completedAt < :cutoffTime")
    suspend fun deleteCompletedOlderThan(cutoffTime: Long)
}
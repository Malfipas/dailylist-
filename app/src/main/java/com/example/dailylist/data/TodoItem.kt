package com.example.dailylist.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.Instant
import java.time.temporal.ChronoUnit

// 将 TodoItem 数据类映射到名为 "todo_items" 的数据库表
@Entity(tableName = "todo_items")
data class TodoItem(
    // 定义主键，autoGenerate = true 表示 ID 由数据库自动生成
    @PrimaryKey(autoGenerate = true)
    // 实体的唯一标识符，初始值为 0，Room 会在插入时自动生成唯一 ID
    val id: Long = 0,
    // 待办事项的标题
    val title: String,
    // 待办事项的详细描述
    val description: String,
    // 待办事项的完成状态，默认为未完成 (false)
    val isCompleted: Boolean = false,
    // 创建时间戳，以毫秒为单位，默认为当前时间
    val createdAt: Long = Instant.now().toEpochMilli(),
    // 完成时间戳，可为空 (null)，表示未完成；完成后记录时间戳
    val completedAt: Long? = null
) {
    /**
     * 判断该待办事项是否已完成且超过一天。
     * @return 如果已完成且完成时间超过一天，则返回 true；否则返回 false。
     */
    fun isCompletedAndOlderThanADay(): Boolean {
        return isCompleted && completedAt != null &&
                Instant.ofEpochMilli(completedAt).until(Instant.now(), ChronoUnit.DAYS) >= 1
    }
}
package com.example.dailylist.database

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import android.content.Context
import com.example.dailylist.data.TodoItem

/**
 * Room 数据库类，定义了应用使用的数据库结构和访问方式。
 * 它包含了数据库中的实体（TodoItem）和访问这些实体的 DAO（TodoDao）。
 */
@Database(
    entities = [TodoItem::class],
    version = 1,
    exportSchema = false
)

// 指定此数据库使用的类型转换器类
@TypeConverters(Converters::class)
abstract class TodoDatabase : RoomDatabase() {

    /**
     * 抽象方法，用于获取 TodoDao 的实例。
     */
    abstract fun todoDao(): TodoDao

    /**
     * 伴生对象，用于实现数据库的单例模式。
     * 确保在整个应用生命周期内只有一个数据库实例。
     */
    companion object {
        @Volatile
        private var INSTANCE: TodoDatabase? = null

        /**
         * 获取数据库实例的静态方法。
         * 如果实例不存在，则创建一个新的；如果存在，则返回已有的实例。
         * @param context Android 应用上下文
         * @return TodoDatabase 的单例实例
         */
        fun getDatabase(context: Context): TodoDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    TodoDatabase::class.java,
                    "todo_database"
                )
                    .fallbackToDestructiveMigration() // 简单起见，版本升级时清空数据
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}


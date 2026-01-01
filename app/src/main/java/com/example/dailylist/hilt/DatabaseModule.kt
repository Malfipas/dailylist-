package com.example.dailylist.hilt

import com.example.dailylist.database.TodoDao
import com.example.dailylist.database.TodoDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt 模块
 */
@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    /**
     * 提供 TodoDatabase 实例的 Hilt 提供方法。
     * @param context 由 Hilt 注入的应用上下文
     * @return TodoDatabase 的单例实例
     */
    @Provides
    @Singleton
    fun provideTodoDatabase(@ApplicationContext context: android.content.Context): TodoDatabase {
        return TodoDatabase.getDatabase(context)
    }

    /**
     * 提供 TodoDao 实例的 Hilt 提供方法。
     * @param database 由 Hilt 注入的 TodoDatabase 实例
     * @return 从数据库实例中获取的 TodoDao 实例
     */
    @Provides
    @Singleton
    fun provideTodoDao(database: TodoDatabase): TodoDao {
        return database.todoDao()
    }
}
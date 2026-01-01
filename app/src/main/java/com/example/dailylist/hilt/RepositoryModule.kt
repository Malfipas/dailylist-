package com.example.dailylist.hilt

import com.example.dailylist.database.TodoDao
import com.example.dailylist.repository.TodoRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt 模块，负责提供数据仓库相关的依赖项（TodoRepository）。
 * 这个仓库将作为数据层和业务逻辑层（ViewModel）之间的桥梁。
 */
@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    /**
     * 提供 TodoRepository 实例的 Hilt 提供方法。
     * @param todoDao 由 Hilt 注入的 TodoDao 实例
     * @return 使用提供的 DAO 构建的 TodoRepository 实例
     */
    @Provides
    @Singleton
    fun provideTodoRepository(todoDao: TodoDao): TodoRepository {
        return TodoRepository(todoDao)
    }
}
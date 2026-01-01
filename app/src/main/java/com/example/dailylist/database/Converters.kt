package com.example.dailylist.database

import androidx.room.TypeConverter
import java.time.Instant

/**
 * 提供类型转换方法，用于在 Room 数据库和 Kotlin 代码之间转换 Instant 和 Long 类型。
 * Room 存储 Instant 为 Long（毫秒时间戳），读取时再转换回 Instant。
 */
class Converters {
    /**
     * 将数据库中存储的 Long 类型时间戳转换为 Instant 对象。
     * @param value 从数据库读取的 Long 类型时间戳，可能为 null
     * @return 转换后的 Instant 对象，如果输入为 null 则返回 null
     */
    // 从数据库读取时调用
    @TypeConverter
    fun fromTimestamp(value: Long?): Instant? {
        // 如果 value 为 null，则整个表达式返回 null
        return value?.let { Instant.ofEpochMilli(it) }
    }

    /**
     * 将 Instant 对象转换为 Long 类型时间戳，用于存储到数据库。
     * @param date 需要转换的 Instant 对象，可能为 null
     * @return 转换后的 Long 类型时间戳，如果输入为 null 则返回 null
     */
    // 向数据库写入时调用
    @TypeConverter
    fun dateToTimestamp(date: Instant?): Long? {
        return date?.toEpochMilli()
    }
}
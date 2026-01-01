package com.example.dailylist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.dailylist.ui.TodoApp
import com.example.dailylist.ui.theme.DailyListTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * 这是应用的入口点，负责设置并显示 Compose UI。
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    /**
     * Activity 生命周期方法，在 Activity 首次创建时调用。
     * 在这里设置应用的 Compose UI 内容。
     * @param savedInstanceState 包含 Activity 上次销毁时保存的状态信息的 Bundle 对象
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DailyListTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TodoApp() // 启动 App 的 Composable
                }
            }
        }
    }
}
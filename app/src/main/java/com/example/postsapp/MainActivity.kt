package com.example.postsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.postsapp.presentation.screens.PostsScreen
import com.example.postsapp.presentation.screens.PostDetailScreen
import com.example.postsapp.presentation.viewmodel.PostsViewModel
import com.example.postsapp.presentation.viewmodel.PostsViewModelFactory
import com.example.postsapp.ui.theme.PostsAppTheme
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.lazy.rememberLazyListState

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            PostsAppTheme {

                // Создаём ViewModel и получаем актуальное состояние приложения.
                val viewModel: PostsViewModel = viewModel(
                    factory = PostsViewModelFactory()
                )

                val uiState by viewModel.uiState.collectAsState()

                // Храним ID выбранной публикации, чтобы переключаться между экранами.
                // rememberSaveable сохраняет значение при пересоздании Activity.
                var selectedPostId by rememberSaveable {
                    mutableStateOf<Int?>(null)
                }

                // Сохраняем позицию прокрутки списка при переходе к подробностям и обратно.
                val listState = rememberLazyListState()

                // Перехватываем системную кнопку "Назад", если открыт экран публикации.
                BackHandler(enabled = selectedPostId != null) {
                    selectedPostId = null
                    viewModel.clearSelectedPost()
                }

                if (selectedPostId == null) {

                    // Главный экран со списком публикаций.
                    PostsScreen(
                        posts = uiState.posts,
                        isLoading = uiState.isLoading,
                        error = uiState.error,
                        listState = listState,
                        onPostClick = { post ->
                            selectedPostId = post.id
                            viewModel.loadPost(post.id)
                        },
                        onRetry = { viewModel.loadPosts() },
                        onExit = { finish() }
                    )

                } else {

                    // Экран подробной информации о выбранной публикации.
                    PostDetailScreen(
                        post = uiState.selectedPost,
                        isLoading = uiState.isDetailLoading,
                        error = uiState.detailError,
                        onBack = {
                            selectedPostId = null
                            viewModel.clearSelectedPost()
                        },
                        onRetry = {
                            selectedPostId?.let {
                                viewModel.loadPost(it)
                            }
                        }
                    )
                }
            }
        }
    }
}
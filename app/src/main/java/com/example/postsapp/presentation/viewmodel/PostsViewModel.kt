
package com.example.postsapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.postsapp.data.repository.PostRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.Job
import kotlinx.coroutines.CancellationException
import java.net.UnknownHostException
import java.net.ConnectException
import java.net.SocketTimeoutException
import java.io.IOException
import retrofit2.HttpException

class PostsViewModel(
    private val repository: PostRepository
) : ViewModel() {

    // Приватное изменяемое состояние UI. Изменять его может только ViewModel.
    private val _uiState = MutableStateFlow(PostsUiState())

    // Храним текущие задачи загрузки, чтобы отменять предыдущие запросы.
    private var postsJob: Job? = null
    private var detailJob: Job? = null

    // Открытое для UI состояние доступно только для чтения.
    val uiState: StateFlow<PostsUiState> = _uiState

    // При создании ViewModel автоматически загружаем список публикаций.
    init {
        loadPosts()
    }

    fun loadPosts() {
        // Отменяем предыдущую загрузку списка, если она ещё выполняется.
        postsJob?.cancel()

        postsJob = viewModelScope.launch {
            _uiState.value = PostsUiState(isLoading = true)

            try {
                // Получаем список публикаций через Repository.
                val posts = repository.getPosts()

                _uiState.value = PostsUiState(
                    posts = posts,
                    isLoading = false
                )

            } catch (e: CancellationException) {
                // Не перехватываем отмену корутины как обычную ошибку.
                throw e
            } catch (e: Exception) {
                _uiState.value = PostsUiState(
                    isLoading = false,
                    error = getErrorMessage(e)
                )
            }
        }
    }

    fun loadPost(id: Int) {
        // Отменяем предыдущую загрузку подробностей, если пользователь
        // успел выбрать другую публикацию.
        detailJob?.cancel()

        detailJob = viewModelScope.launch {
            // Подготавливаем состояние экрана к загрузке выбранной публикации.
            _uiState.value = _uiState.value.copy(
                isDetailLoading = true,
                detailError = null,
                selectedPost = null
            )

            try {
                val post = repository.getPost(id)

                _uiState.value = _uiState.value.copy(
                    selectedPost = post,
                    isDetailLoading = false
                )

            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isDetailLoading = false,
                    detailError = getErrorMessage(e)
                )
            }
        }
    }

    // Сбрасываем состояние выбранной публикации при возвращении к списку.
    fun clearSelectedPost() {
        _uiState.value = _uiState.value.copy(
            selectedPost = null,
            detailError = null,
            isDetailLoading = false
        )
    }

    // Преобразуем технические ошибки сети в понятные пользователю сообщения.
    private fun getErrorMessage(e: Exception): String {
        return when (e) {
            is UnknownHostException,
            is ConnectException -> {
                "Нет подключения к интернету. Проверьте соединение и попробуйте ещё раз."
            }

            is SocketTimeoutException -> {
                "Сервер долго не отвечает. Попробуйте ещё раз позже."
            }

            is HttpException -> {
                "Не удалось получить данные с сервера. Попробуйте ещё раз позже."
            }

            is IOException -> {
                "Не удалось подключиться к серверу. Проверьте интернет-соединение."
            }

            else -> {
                "Что-то пошло не так. Попробуйте ещё раз."
            }
        }
    }
}

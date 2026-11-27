package com.example.postsapp.presentation.viewmodel

import com.example.postsapp.data.model.Post

// Хранит текущее состояние экранов списка публикаций и подробной информации.
data class PostsUiState(
    val posts: List<Post> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,

    val selectedPost: Post? = null,
    val isDetailLoading: Boolean = false,
    val detailError: String? = null
)
package com.example.postsapp.data.model

// Модель публикации, соответствующая структуре JSON-ответа сервера.
data class Post(
    val userId: Int,
    val id: Int,
    val title: String,
    val body: String
)
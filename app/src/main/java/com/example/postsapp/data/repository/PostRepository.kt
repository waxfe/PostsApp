package com.example.postsapp.data.repository

import com.example.postsapp.data.remote.PostApi
import com.example.postsapp.data.model.Post

// Посредник между ViewModel и API: предоставляет методы для получения публикаций.
class PostRepository(
    private val api: PostApi
) {

    suspend fun getPosts(): List<Post> {
        return api.getPosts()
    }

    suspend fun getPost(id: Int): Post {
        return api.getPost(id)
    }
}
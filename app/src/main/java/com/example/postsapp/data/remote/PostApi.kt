package com.example.postsapp.data.remote

import com.example.postsapp.data.model.Post
import retrofit2.http.GET
import retrofit2.http.Path

// Описывает HTTP-запросы к API JSONPlaceholder.
interface PostApi {

    @GET("posts")
    suspend fun getPosts(): List<Post>

    @GET("posts/{id}")
    suspend fun getPost(
        @Path("id") id: Int
    ): Post
}
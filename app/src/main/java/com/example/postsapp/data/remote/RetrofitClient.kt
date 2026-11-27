package com.example.postsapp.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// Создаёт и предоставляет настроенный Retrofit-клиент для работы с API.
object RetrofitClient {

    private const val BASE_URL =
        "https://jsonplaceholder.typicode.com/"

    val api: PostApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PostApi::class.java)
    }
}
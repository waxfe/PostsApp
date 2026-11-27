package com.example.postsapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.postsapp.data.remote.RetrofitClient
import com.example.postsapp.data.repository.PostRepository

class PostsViewModelFactory : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        // Создаём ViewModel и передаём ей Repository с настроенным API-клиентом.
        if (modelClass.isAssignableFrom(PostsViewModel::class.java)) {

            val repository = PostRepository(RetrofitClient.api)

            @Suppress("UNCHECKED_CAST")
            return PostsViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
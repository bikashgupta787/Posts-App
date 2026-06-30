package com.example.postapp

sealed interface PostsUiState {

    data object Loading: PostsUiState

    data class Success(
        val post: List<Post>
    ): PostsUiState

    data class Error(
        val msg: String
    ): PostsUiState
}
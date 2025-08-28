package com.example.testapp.domain.repositories

import com.example.testapp.domain.model.Post
import com.example.testapp.util.Result
import kotlinx.coroutines.flow.Flow

interface PostRepository {
    suspend fun getPosts(): Flow<Result<List<Post>>>
    suspend fun getPost(id: Int): Flow<Result<Post>>
}
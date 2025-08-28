package com.example.testapp.data.repositoriesImpl

import android.app.Application
import com.example.testapp.data.api.ApiService
import com.example.testapp.domain.model.Post
import com.example.testapp.domain.repositories.PostRepository
import  com.example.testapp.util.Result
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import timber.log.Timber
import javax.inject.Inject

class PostRepositoryImpl @Inject constructor(
    private val api: ApiService
) : PostRepository {


    override suspend fun getPosts(): Flow<Result<List<Post>>> = flow {
        emit(Result.Loading)
        try {
            val posts = api.getPosts().map { it.toDomain() }
            Timber.d("Fetched ${posts.size} posts from API")
            emit(Result.Success(posts))
        } catch (e: Exception) {
            Timber.e(e, "Error fetching posts")
            emit(Result.Error(e.localizedMessage ?: "Unknown error", e))
        }
    }


    override suspend fun getPost(id: Int): Flow<Result<Post>> = flow {
        emit(Result.Loading)
        try {
            val post = api.getPost(id).toDomain()
            Timber.d("Fetching post ${post.id} details")
            emit(Result.Success(post))
        } catch (e: Exception) {
            Timber.e(e, "Error fetching post ")
            emit(Result.Error(e.localizedMessage ?: "Unknown error", e))
        }
    }
}
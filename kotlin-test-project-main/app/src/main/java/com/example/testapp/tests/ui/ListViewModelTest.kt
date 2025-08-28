package com.example.testapp.tests.ui

import com.example.testapp.domain.model.Post
import com.example.testapp.domain.repositories.PostRepository

import com.example.testapp.ui.screens.ListScreen.ListViewModel
import com.example.testapp.util.Result
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow



private class FakeRepo : PostRepository {
    override suspend fun getPosts(): Flow<Result<List<Post>>> = flow {
        emit(Result.Loading)
        emit(Result.Success(listOf(Post(1, 1, "title", "body"))))
    }
    override suspend fun getPost(id: Int): Flow<Result<Post>> = flow {
        emit(Result.Loading)
        emit(Result.Success(Post(id, 1, "title$id", "body$id")))
    }
}

/**
class ListViewModelTest {
    @TestOnly
    fun emitsLoadingThenSuccess() = runTest {
        val vm = ListViewModel(FakeRepo())
        vm.state.test {
            assertTrue(awaitItem() is Result.Loading)
            val success = awaitItem()
            assertTrue(success is Result.Success && success.data.isNotEmpty())
        }
    }
} **/
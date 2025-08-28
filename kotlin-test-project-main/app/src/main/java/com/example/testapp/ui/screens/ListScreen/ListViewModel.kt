package com.example.testapp.ui.screens.ListScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testapp.data.repositoriesImpl.PostRepositoryImpl
import com.example.testapp.domain.model.Post
import com.example.testapp.domain.repositories.PostRepository
import com.example.testapp.util.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.example.testapp.util.Result
import timber.log.Timber

@HiltViewModel
class ListViewModel @Inject constructor(
    private val repo: PostRepository
) : ViewModel() {


    private val _state = MutableStateFlow<Result<List<Post>>>(Result.Loading)
    val state: StateFlow<Result<List<Post>>> = _state


    init { load() }


    fun load() {
        viewModelScope.launch {

            repo.getPosts().collectLatest { result ->
                Timber.d("Fetching posts")
                _state.value = result
            }
        }
    }
}
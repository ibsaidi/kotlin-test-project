package com.example.testapp.ui.screens.DetailScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testapp.domain.model.Post
import com.example.testapp.domain.repositories.PostRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import com.example.testapp.util.Result


@HiltViewModel
class DetailViewModel @Inject constructor(
    private val repo: PostRepository
) : ViewModel() {


    private val _state = MutableStateFlow<Result<Post>>(Result.Loading)
    val state: StateFlow<Result<Post>> = _state


    fun load(id: Int) {
        viewModelScope.launch {
            repo.getPost(id).collectLatest { result ->
                Timber.d("Collecting post $id result: $result")
                _state.value = result
            }
        }
    }
}
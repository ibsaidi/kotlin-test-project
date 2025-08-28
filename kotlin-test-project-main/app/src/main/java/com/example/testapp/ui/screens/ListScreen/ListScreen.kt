package com.example.testapp.ui.screens.ListScreen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.testapp.domain.model.Post
import com.example.testapp.ui.screens.ListScreen.components.PostsList

import com.example.testapp.ui.screens.components.ErrorRetry
import com.example.testapp.util.Result
@Composable
fun ListScreen(
    onPostClick: (Int) -> Unit,
    viewModel: ListViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()


    Surface (Modifier.fillMaxSize(),color = Color(0xFF6A1B9A)) {
        when (val s = state) {
            is Result.Loading -> Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    Modifier.size(40.dp)
                )
            }
            is Result.Error -> ErrorRetry (s.message) { viewModel.load() }
            is Result.Success -> PostsList(s.data, onPostClick)
        }
    }
}


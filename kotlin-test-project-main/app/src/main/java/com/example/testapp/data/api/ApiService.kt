package com.example.testapp.data.api

import com.example.testapp.data.dto.PostDto
import com.example.testapp.domain.model.Post
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("posts")
    suspend fun getPosts(): List<PostDto>


    @GET("posts/{id}")
    suspend fun getPost(@Path("id") id: Int): PostDto
}
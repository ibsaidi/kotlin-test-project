package com.example.testapp.data.dto

import com.example.testapp.domain.model.Post
import com.google.gson.annotations.SerializedName

data class PostDto(
    @SerializedName("id") val id: Int,
    @SerializedName("userId") val userId: Int,
    @SerializedName("title") val title: String,
    @SerializedName("body") val body: String,
){
    fun toDomain() = Post(
        id = id,
        title = title,
        body = body,
        userId = userId
    )
}
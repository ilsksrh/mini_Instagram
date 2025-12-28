package kz.exam.mini_instagram.network

import kz.exam.mini_instagram.data.Post
import retrofit2.http.GET

data class PostsResponse(val posts: List<Post>)

interface ApiService {
    @GET("posts")
    suspend fun getPosts(): PostsResponse
}
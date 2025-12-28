package kz.exam.mini_instagram.data

data class User(
    val id: Int,
    val username: String,
    val fullName: String,
    val bio: String,
    val avatarUrl: String,
    val postsCount: Int,
    val followers: Int,
    val following: Int
)

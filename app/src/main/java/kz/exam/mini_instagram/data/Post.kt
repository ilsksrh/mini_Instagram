package kz.exam.mini_instagram.data

data class Post(
    val id: Int,
    val title: String,
    val body: String,
    val userId: Int,
    val tags: List<String> = emptyList(),
    val imageUrl: String = "https://picsum.photos/600/800?random=$id",
    val isLiked: Boolean = false
)

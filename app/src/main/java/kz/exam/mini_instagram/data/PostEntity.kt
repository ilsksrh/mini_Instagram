package kz.exam.mini_instagram.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "posts")
data class PostEntity(
    @PrimaryKey val id: Int,
    val title: String,
    val body: String,
    val userId: Int,
    val imageUrl: String,
    val isLiked: Boolean = false
)
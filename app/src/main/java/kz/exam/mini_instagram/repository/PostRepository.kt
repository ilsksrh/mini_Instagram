package kz.exam.mini_instagram.repository

import android.content.Context
import androidx.room.Room
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import kz.exam.mini_instagram.data.*
import kz.exam.mini_instagram.network.ApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class PostRepository(context: Context) {

    private val database = Room.databaseBuilder(
        context,
        AppDatabase::class.java,
        "instagram-db"
    )
        .fallbackToDestructiveMigration(false)
        .build()
    private val api = Retrofit.Builder()
        .baseUrl("https://dummyjson.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(ApiService::class.java)

    val postsFlow: Flow<List<Post>> =
        database.postDao().getAllPosts().map { entities ->
            entities.map {
                Post(
                    id = it.id,
                    title = it.title,
                    body = it.body,
                    userId = it.userId,
                    imageUrl = it.imageUrl,
                    isLiked = it.isLiked
                )
            }
        }

    suspend fun refreshPosts() = withContext(Dispatchers.IO) {
        try {
            val response = api.getPosts()
            val entities = response.posts.map {
                PostEntity(
                    id = it.id,
                    title = it.title,
                    body = it.body,
                    userId = it.userId,
                    imageUrl = it.imageUrl,
                    isLiked = false
                )

            }
            database.postDao().insertAll(entities)


        } catch (_: Exception) {
        }
    }

    suspend fun addPost(post: Post) = withContext(Dispatchers.IO) {
        database.postDao().insert(
            PostEntity(
                id = post.id,
                title = post.title,
                body = post.body,
                userId = post.userId,
                imageUrl = post.imageUrl
            )
        )
    }

    suspend fun updatePost(post: Post) = withContext(Dispatchers.IO) {
        database.postDao().update(
            PostEntity(
                id = post.id,
                title = post.title,
                body = post.body,
                userId = post.userId,
                imageUrl = post.imageUrl
            )
        )
    }

    suspend fun deletePost(postId: Int) = withContext(Dispatchers.IO) {
        database.postDao().deleteById(postId)
    }
    suspend fun toggleLike(postId: Int, liked: Boolean) = withContext(Dispatchers.IO) {
        database.postDao().updateLike(postId, liked)
    }


}

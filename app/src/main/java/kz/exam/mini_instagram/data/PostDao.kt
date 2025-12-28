package kz.exam.mini_instagram.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface PostDao {

    @Query("SELECT * FROM posts ORDER BY id DESC")
    fun getAllPosts(): Flow<List<PostEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(post: PostEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(posts: List<PostEntity>)

    @Update
    suspend fun update(post: PostEntity)

    @Query("DELETE FROM posts WHERE id = :postId")
    suspend fun deleteById(postId: Int)

    @Query("DELETE FROM posts")
    suspend fun deleteAll()

    @Query("UPDATE posts SET isLiked = :liked WHERE id = :postId")
    suspend fun updateLike(postId: Int, liked: Boolean)

}

package kz.exam.mini_instagram.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kz.exam.mini_instagram.data.Post
import kz.exam.mini_instagram.data.User
import kz.exam.mini_instagram.repository.PostRepository

class PostViewModel(private val repository: PostRepository) : ViewModel() {

    private val _posts = MutableStateFlow<List<Post>>(emptyList())
    val posts: StateFlow<List<Post>> = _posts

    private val _loading = MutableStateFlow(true)
    val loading: StateFlow<Boolean> = _loading

    private val _batteryLevel = MutableStateFlow(0)
    val batteryLevel: StateFlow<Int> = _batteryLevel

    private val _user = MutableStateFlow(
        User(
            id = 1,
            username = "sara_dev",
            fullName = "Sara Developer",
            bio = "Android • Kotlin • Compose",
            avatarUrl = "https://i.pravatar.cc/300",
            postsCount = 0,
            followers = 312,
            following = 180
        )
    )
    val user: StateFlow<User> = _user

    init {
        viewModelScope.launch {
            repository.postsFlow.collect { list ->
                _posts.value = list
                _user.value = _user.value.copy(
                    postsCount = list.size
                )
            }
        }

        refreshData()
    }

    fun refreshData() {
        viewModelScope.launch {
            _loading.value = true
            repository.refreshPosts()
            _loading.value = false
        }
    }

    fun addPost(title: String, body: String) {
        viewModelScope.launch {
            val post = Post(
                id = System.currentTimeMillis().toInt(),
                title = title,
                body = body,
                userId = 1
            )
            repository.addPost(post)
        }
    }

    fun updatePost(post: Post) {
        viewModelScope.launch {
            repository.updatePost(post)
        }
    }

    fun deletePost(postId: Int) {
        viewModelScope.launch {
            repository.deletePost(postId)
        }
    }

    fun updateBattery(level: Int) {
        _batteryLevel.value = level
    }

    fun updateProfile(fullName: String, bio: String) {
        _user.value = _user.value.copy(
            fullName = fullName,
            bio = bio
        )
    }


    fun toggleLike(post: Post) {
        viewModelScope.launch {
            repository.toggleLike(post.id, !post.isLiked)
        }
    }



}

package kz.exam.mini_instagram.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import coil3.compose.SubcomposeAsyncImage
import kz.exam.mini_instagram.data.Post
import kz.exam.mini_instagram.viewmodel.PostViewModel
import kz.exam.mini_instagram.ui.components.LikeLottieAnimation
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: PostViewModel,
    navController: NavController
) {
    val posts by viewModel.posts.collectAsState()
    val loading by viewModel.loading.collectAsState()
    val battery by viewModel.batteryLevel.collectAsState()

    var showLikedOnly by remember { mutableStateOf(false) }

    val displayedPosts = remember(posts, showLikedOnly) {
        if (showLikedOnly) {
            posts.filter { it.isLiked }
        } else {
            posts
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (showLikedOnly) "Liked posts" else "Mini Instagram",
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                actions = {

                    Text(
                        text = "$battery%",
                        modifier = Modifier.padding(end = 12.dp),
                        style = MaterialTheme.typography.bodyMedium
                    )

                    IconButton(
                        onClick = { showLikedOnly = !showLikedOnly }
                    ) {
                        Icon(
                            imageVector = if (showLikedOnly)
                                Icons.Default.Favorite
                            else
                                Icons.Default.FavoriteBorder,
                            contentDescription = null
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate("add") }
            ) {
                Text("+")
            }
        }
    ) { paddingValues ->

        when {
            loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            displayedPosts.isEmpty() -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (showLikedOnly)
                            "No liked posts yet"
                        else
                            "No posts yet"
                    )
                }
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.padding(paddingValues)
                ) {
                    items(displayedPosts) { post ->
                        PostItem(
                            post = post,
                            onClick = {
                                navController.navigate("detail/${post.id}")
                            },
                            onLikeClick = {
                                viewModel.toggleLike(post)
                            }
                        )
                    }
                }
            }
        }
    }
}
@Composable
fun PostItem(
    post: Post,
    onClick: () -> Unit,
    onLikeClick: () -> Unit
) {
    var showLikeAnimation by remember { mutableStateOf(false) }

    Card(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(6.dp),
        modifier = Modifier
            .padding(horizontal = 12.dp, vertical = 8.dp)
            .fillMaxWidth()
    ) {
        Column {

            Box {

                SubcomposeAsyncImage(
                    model = post.imageUrl,
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1f),
                    contentScale = ContentScale.Crop
                )

                IconButton(
                    onClick = {
                        onLikeClick()
                        showLikeAnimation = true
                    },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                        .size(36.dp)
                        .background(
                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f),
                            shape = CircleShape
                        )
                ) {
                    Icon(
                        imageVector = if (post.isLiked)
                            Icons.Default.Favorite
                        else
                            Icons.Default.FavoriteBorder,
                        contentDescription = null,
                        tint = if (post.isLiked)
                            MaterialTheme.colorScheme.primary
                        else
                            MaterialTheme.colorScheme.onSurface
                    )
                }

                if (showLikeAnimation) {
                    LikeLottieAnimation(
                        modifier = Modifier.align(Alignment.Center)
                    ) {
                        showLikeAnimation = false
                    }
                }
            }

            Column(modifier = Modifier.padding(16.dp)) {
                Text(post.title, style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(6.dp))
                Text(
                    post.body,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 2,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

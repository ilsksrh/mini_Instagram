package kz.exam.mini_instagram.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kz.exam.mini_instagram.data.Post
import kz.exam.mini_instagram.viewmodel.PostViewModel

@Composable
fun EditPostScreen(
    postId: Int,
    viewModel: PostViewModel,
    navController: NavController
) {
    val posts by viewModel.posts.collectAsState()
    val post = posts.find { it.id == postId }

    if (post == null) {
        navController.popBackStack()
        return
    }

    var title by remember { mutableStateOf(post.title) }
    var body by remember { mutableStateOf(post.body) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Title") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = body,
            onValueChange = { body = it },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                viewModel.updatePost(
                    post.copy(
                        title = title,
                        body = body
                    )
                )
                navController.popBackStack()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save changes")
        }
    }
}

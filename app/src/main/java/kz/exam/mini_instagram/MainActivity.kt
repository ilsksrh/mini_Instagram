package kz.exam.mini_instagram

import android.content.BroadcastReceiver
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.navigation.compose.*
import kz.exam.mini_instagram.repository.PostRepository
import kz.exam.mini_instagram.screens.AddPostScreen
import kz.exam.mini_instagram.screens.EditPostScreen
import kz.exam.mini_instagram.screens.EditProfileScreen
import kz.exam.mini_instagram.screens.HomeScreen
import kz.exam.mini_instagram.screens.PostDetailScreen
import kz.exam.mini_instagram.screens.ProfileScreen
import kz.exam.mini_instagram.screens.SearchScreen
import kz.exam.mini_instagram.service.BatteryReceiver
import kz.exam.mini_instagram.ui.theme.Mini_InstagramTheme
import kz.exam.mini_instagram.viewmodel.PostViewModel

class MainActivity : ComponentActivity() {
    private lateinit var viewModel: PostViewModel
    private lateinit var batteryReceiver: BroadcastReceiver

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("Lifecycle", "onCreate")
        enableEdgeToEdge()

        val repository = PostRepository(this)
        viewModel = PostViewModel(repository)
        batteryReceiver = BatteryReceiver(viewModel)

        registerReceiver(
            batteryReceiver,
            IntentFilter(Intent.ACTION_BATTERY_CHANGED)
        )


        setContent {
            Mini_InstagramTheme {
                InstagramApp(viewModel = viewModel)
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("Lifecycle", "onDestroy")
        unregisterReceiver(batteryReceiver)

    }
}

@Composable
fun InstagramApp(viewModel: PostViewModel) {

    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("home") },
                    icon = { Icon(Icons.Default.Home, null) },
                    label = { Text("Home") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("search") },
                    icon = { Icon(Icons.Default.Search, null) },
                    label = { Text("Search") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("profile") },
                    icon = { Icon(Icons.Default.Person, null) },
                    label = { Text("Profile") }
                )
            }
        }
    ) { padding ->

        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(padding)
        ) {
            composable("home") {
                HomeScreen(viewModel, navController)
            }
            composable("add") {
                AddPostScreen(viewModel, navController)
            }
            composable("search") {
                SearchScreen(viewModel, navController)
            }

            composable("profile") {
                ProfileScreen(viewModel, navController)
            }

            composable("edit_profile") {
                EditProfileScreen(
                    viewModel = viewModel,
                    navController = navController
                )
            }

            composable("detail/{postId}") {
                val id = it.arguments?.getString("postId")!!.toInt()
                PostDetailScreen(id, viewModel, navController)
            }

            composable("edit/{postId}") {
                val postId = it.arguments?.getString("postId")!!.toInt()
                EditPostScreen(
                    postId = postId,
                    viewModel = viewModel,
                    navController = navController
                )
            }

        }
    }
}

package com.example.testapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.testapp.ui.screens.DetailScreen.DetailScreen
import com.example.testapp.ui.screens.HomeScreen.HomeScreen
import com.example.testapp.ui.screens.ListScreen.ListScreen

@Composable
fun AppNavHost() {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = "home") {

        composable("home") {
            HomeScreen  (onShowPostsClick = { nav.navigate("list") })
        }
        composable("list") {
            ListScreen(onPostClick = { id -> nav.navigate("detail/$id") })
        }
        composable(
            route = "detail/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStack ->
            val id = backStack.arguments?.getInt("id") ?: 0
            DetailScreen(postId = id)
        }
    }
}
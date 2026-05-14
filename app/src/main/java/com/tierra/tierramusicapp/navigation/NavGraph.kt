package com.tierra.tierramusicapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.tierra.tierramusicapp.ui.screens.DetailScreen
import com.tierra.tierramusicapp.ui.screens.HomeScreen
import com.tierra.tierramusicapp.viewmodel.PlayerViewModel

sealed class Screen(val route: String) {
    object Home : Screen("home")
    // albumId is a String (MongoDB ObjectId), URL-encoded in the route
    object Detail : Screen("detail/{albumId}") {
        fun createRoute(albumId: String) = "detail/$albumId"
    }
}

@Composable
fun NavGraph(playerViewModel: PlayerViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                navController   = navController,
                playerViewModel = playerViewModel
            )
        }

        composable(
            route = Screen.Detail.route,
            arguments = listOf(
                navArgument("albumId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val albumId = backStackEntry.arguments?.getString("albumId") ?: ""
            DetailScreen(
                albumId         = albumId,
                navController   = navController,
                playerViewModel = playerViewModel
            )
        }
    }
}

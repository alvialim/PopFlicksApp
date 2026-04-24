package com.popflicks.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.popflicks.presentation.detail.DetailScreen
import com.popflicks.presentation.home.HomeScreen
import com.popflicks.presentation.search.SearchScreen
import com.popflicks.presentation.watchlist.WatchlistScreen

sealed class Screen(val route: String, val label: String, val icon: ImageVector?) {
    object Home : Screen("home", "Home", Icons.Default.Home)
    object Search : Screen("search", "Search", Icons.Default.Search)
    object Watchlist : Screen("watchlist", "Watchlist", Icons.Default.Favorite)
    object Detail : Screen("detail/{movieId}", "Detail", null) {
        fun passMovieId(movieId: Int) = "detail/$movieId"
    }
}

@Composable
fun NavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(route = Screen.Home.route) {
            HomeScreen(
                onMovieClick = { movieId ->
                    navController.navigate(Screen.Detail.passMovieId(movieId))
                },
                onSearchClick = {
                    navController.navigate(Screen.Search.route)
                }
            )
        }
        
        composable(route = Screen.Search.route) {
            SearchScreen(
                onMovieClick = { movieId ->
                    navController.navigate(Screen.Detail.passMovieId(movieId))
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
        
        composable(
            route = Screen.Detail.route,
            arguments = listOf(navArgument("movieId") { type = NavType.IntType })
        ) {
            DetailScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onMovieClick = { movieId ->
                    navController.navigate(Screen.Detail.passMovieId(movieId)) {
                        popUpTo(Screen.Home.route)
                    }
                }
            )
        }
        
        composable(route = Screen.Watchlist.route) {
            WatchlistScreen(
                onMovieClick = { movieId ->
                    navController.navigate(Screen.Detail.passMovieId(movieId))
                }
            )
        }
    }
}

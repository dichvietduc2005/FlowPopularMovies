package com.example.map.navigation



import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.map.data.Movie
import com.example.map.screen.MovieDetailScreen
import com.example.map.screen.MovieListScreen
import com.example.map.viewmodel.MovieViewModel

@Composable
fun AppNavGraph(
    navController: NavHostController,
    vm: MovieViewModel
) {


    NavHost(
        navController = navController,
        startDestination = Screen.MovieList.route
    ) {
        composable(Screen.MovieList.route) {

            MovieListScreen(
                vm = vm,
                onMovieClick = { movie ->
                    navController.currentBackStackEntry?.savedStateHandle?.set("movie", movie)
                    navController.navigate(Screen.MovieDetail.route)
                }
            )

        }

        composable(Screen.MovieDetail.route) {
            val movie =
                navController.previousBackStackEntry?.savedStateHandle?.get<Movie>("movie")
            if (movie != null) {
                MovieDetailScreen(movie = movie) {
                    navController.popBackStack()
                }
            }
        }
    }
}

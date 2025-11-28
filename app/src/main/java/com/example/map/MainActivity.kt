package com.example.map

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.rememberNavController
import com.example.map.navigation.AppNavGraph
import com.example.map.repository.MovieRepository

import com.example.map.ui.theme.MapTheme
import com.example.map.viewmodel.MovieViewModel
import com.example.map.viewmodel.MovieViewModelFactory



class MainActivity : ComponentActivity() {
    private lateinit var vm: MovieViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val app = application as MovieApplication
        val repo = MovieRepository(app.movieService)
        vm = ViewModelProvider(this, MovieViewModelFactory(repo))[MovieViewModel::class.java]

        setContent {
            val navController = rememberNavController()
            AppNavGraph(navController = navController, vm = vm)
        }

        vm.observePopularMovies()
    }
}

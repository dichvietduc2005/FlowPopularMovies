package com.example.map.screen


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.map.data.Movie
import com.example.map.viewmodel.MovieViewModel

@Composable
fun MovieListScreen(
//    movies: List<Movie>,
    onMovieClick: (Movie) -> Unit,
    vm: MovieViewModel
) {
    val movies by vm.filteredMovies.collectAsState()
    val query by vm.searchQuery.collectAsState()
    Column {
        OutlinedTextField(
            value = query,
            onValueChange = { vm.updateSearchQuery(it) },
            label = { Text("Search movie") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        )

        LazyColumn {
            items(movies.size) { index ->
                val movie = movies[index]
                val posterUrl = movie.posterPath?.let { "https://image.tmdb.org/t/p/w500$it" }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .clickable { onMovieClick(movie) }
                ) {
                    Row(modifier = Modifier.padding(8.dp)) {
                        AsyncImage(
                            model = posterUrl,
                            contentDescription = movie.title,
                            modifier = Modifier.size(100.dp)
                        )
                        Column(modifier = Modifier.padding(start = 8.dp)) {
                            Text(movie.title, fontWeight = FontWeight.Bold)
                            Text(movie.releaseDate ?: "Unknown")
                        }
                    }
                }
            }
        }
    }
}
package com.example.map.repository

import com.example.map.data.Movie
import com.example.map.network.MovieService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class MovieRepository(private val service: MovieService) {
    suspend fun getPopularMovies(): List<Movie> =
        service.getPopularMovies()

    fun getPopularMoviesFlow(): Flow<List<Movie>> = flow {
//        while (true) {
        var movies = service.getPopularMovies()
        emit(movies)
        repeat(10) { counter ->
            delay(10_000)
            val newMovie = Movie(
                id = 9999 + counter,
                title = "Fake Movie #${counter + 1}",
                overview = "Thử Flow – lần ${counter + 1}.",
                posterPath = null
            )
            movies = movies + newMovie
            emit(movies)
        }
    }.flowOn(Dispatchers.IO)
}

package com.example.map.network

import com.example.map.data.Movie
import com.example.map.data.MovieResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class MovieService(private val client: HttpClient, private val apiKey: String) {
    suspend fun getPopularMovies(): List<Movie> {
        val resp: MovieResponse = client.get("https://api.themoviedb.org/3/movie/popular") {
            parameter("api_key", apiKey)
            parameter("language", "en-US")
            parameter("page", "1")
        }.body()
        return resp.results
    }
}

package com.example.map.data
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MovieResponse(val page: Int, val results: List<Movie>)
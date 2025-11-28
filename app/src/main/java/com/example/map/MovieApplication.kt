package com.example.map

import android.app.Application
import kotlin.getValue
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import com.example.map.network.MovieService
class MovieApplication : Application() {
    val tmdbApiKey = "825fadc08dd77148294062dc02567c8c"
    val httpClient by lazy {
        HttpClient(OkHttp) {
            install(ContentNegotiation) { json(Json { ignoreUnknownKeys = true }) }
        }
    }
    val movieService by lazy { MovieService(httpClient, tmdbApiKey) }
}

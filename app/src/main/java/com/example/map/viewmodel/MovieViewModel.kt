package com.example.map.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.map.data.Movie
import com.example.map.repository.MovieRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

class MovieViewModel(
    private val repo: MovieRepository,
    private val dispatcher: CoroutineDispatcher = Dispatchers.IO
) : ViewModel() {

    private val _popularMovies = MutableStateFlow<List<Movie>>(emptyList())
    val popularMovies: StateFlow<List<Movie>> = _popularMovies
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    val filteredMovies: StateFlow<List<Movie>> = combine(
        popularMovies, searchQuery
    ) { movies, query ->
        if (query.isBlank()) movies
        else movies.filter { it.title.contains(query, ignoreCase = true) }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun getPopularMovies() {
        viewModelScope.launch(dispatcher) {
            try {
                val movies = repo.getPopularMovies()
                _popularMovies.value = movies
            } catch (e: Exception) {
                _error.value = "An error occurred: ${e.message}"
            }
        }
    }
    fun observePopularMovies() {
        viewModelScope.launch{
            try {
                repo.getPopularMoviesFlow().collectLatest { movies ->
                    _popularMovies.value = movies
                }
            } catch (e: Exception) {
                _error.value = "An error occurred: ${e.message}"
            }
        }
    }
}

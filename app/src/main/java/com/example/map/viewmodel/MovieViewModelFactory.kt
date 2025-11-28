package com.example.map.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.map.repository.MovieRepository

class MovieViewModelFactory(
    private val repo: MovieRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MovieViewModel::class.java)) {
            return MovieViewModel(repo) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

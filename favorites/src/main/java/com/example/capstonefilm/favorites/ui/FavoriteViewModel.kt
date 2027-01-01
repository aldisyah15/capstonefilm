package com.example.capstonefilm.favorites.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.capstonefilm.core.domain.model.Movie
import com.example.capstonefilm.core.domain.usecase.MovieUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FavoriteViewModel(private val movieUseCase: MovieUseCase) : ViewModel() {

    private val _favorites = MutableStateFlow<List<Movie>>(emptyList())
    val favorites: StateFlow<List<Movie>> = _favorites

    init {
        viewModelScope.launch {
            movieUseCase.getFavoriteMovies().collect { list ->
                _favorites.value = list
            }
        }
    }

    fun removeFavorite(movie: Movie) {
        viewModelScope.launch {
            movieUseCase.removeFavorite(movie)
        }
    }
}

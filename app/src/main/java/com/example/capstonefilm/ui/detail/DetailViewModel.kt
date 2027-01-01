package com.example.capstonefilm.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.capstonefilm.core.domain.model.Movie
import com.example.capstonefilm.core.domain.usecase.MovieUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DetailViewModel(private val movieUseCase: MovieUseCase) : ViewModel() {
    private val _movie = MutableStateFlow<Movie?>(null)
    val movie: StateFlow<Movie?> = _movie
    fun getMovieDetail(movieId: Int) {
        viewModelScope.launch {
            _movie.value = movieUseCase.getMovieDetail(movieId)
        }
    }
    fun addFavorite(movie: Movie) {
        viewModelScope.launch { movieUseCase.addFavorite(movie) }
    }
    fun removeFavorite(movie: Movie) {
        viewModelScope.launch { movieUseCase.removeFavorite(movie) }
    }
}

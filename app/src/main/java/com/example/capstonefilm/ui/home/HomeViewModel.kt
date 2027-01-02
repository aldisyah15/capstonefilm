package com.example.capstonefilm.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.capstonefilm.core.domain.model.Movie
import com.example.capstonefilm.core.domain.usecase.MovieUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class HomeViewModel(private val movieUseCase: MovieUseCase) : ViewModel() {

    private val _movies = MutableStateFlow<List<Movie>>(emptyList())
    val movies: StateFlow<List<Movie>> = _movies

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    // Pesan error yang bisa ditampilkan ke pengguna, bukan force close.
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    init {
        getPopularMovies()
    }

    fun getPopularMovies() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            movieUseCase.getPopularMovies()
                .catch { e ->
                    // Offline / server error / timeout: ubah jadi state.
                    _error.value = e.message
                        ?: "Gagal memuat film. Periksa koneksi internet kamu."
                    _isLoading.value = false
                }
                .collect { list ->
                    _movies.value = list
                    _isLoading.value = false
                }
        }
    }

    fun clearError() {
        _error.value = null
    }
}

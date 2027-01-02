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

    // Status favorit dari Room, diamati secara reaktif. Tombol mengikuti
    // state ini, bukan field isFavorite dari respons API (yang selalu false).
    private val _isFavorite = MutableStateFlow(false)
    val isFavorite: StateFlow<Boolean> = _isFavorite

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    // Penanda supaya collector isFavorite tidak dipasang berulang kali
    // kalau getMovieDetail() dipanggil lagi (mis. rotasi layar),
    // karena collector lama tidak pernah berhenti.
    private var observingFavorite = false

    fun getMovieDetail(movieId: Int) {
        // Amati Room: setiap insert/delete favorit langsung mengubah tombol.
        if (!observingFavorite) {
            observingFavorite = true
            viewModelScope.launch {
                movieUseCase.isFavorite(movieId).collect { favorite ->
                    _isFavorite.value = favorite
                }
            }
        }
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                _movie.value = movieUseCase.getMovieDetail(movieId)
            } catch (e: Exception) {
                // Offline / server error: jadi state, bukan force close.
                _error.value = e.message
                    ?: "Gagal memuat detail film. Periksa koneksi internet kamu."
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun toggleFavorite() {
        val current = _movie.value ?: return
        viewModelScope.launch {
            if (_isFavorite.value) {
                movieUseCase.removeFavorite(current)
            } else {
                movieUseCase.addFavorite(current)
            }
            // _isFavorite akan berubah sendiri lewat Flow Room di atas.
        }
    }

    fun addFavorite(movie: Movie) {
        viewModelScope.launch { movieUseCase.addFavorite(movie) }
    }

    fun removeFavorite(movie: Movie) {
        viewModelScope.launch { movieUseCase.removeFavorite(movie) }
    }

    fun clearError() {
        _error.value = null
    }
}

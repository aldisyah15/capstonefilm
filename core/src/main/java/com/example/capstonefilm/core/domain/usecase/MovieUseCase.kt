package com.example.capstonefilm.core.domain.usecase

import com.example.capstonefilm.core.domain.model.Movie
import com.example.capstonefilm.core.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow

class MovieUseCase(private val repository: MovieRepository) {

    fun getPopularMovies(): Flow<List<Movie>> {
        return repository.getPopularMovies()
    }

    suspend fun getMovieDetail(movieId: Int): Movie {
        return repository.getMovieDetail(movieId)
    }

    fun getFavoriteMovies(): Flow<List<Movie>> {
        return repository.getFavoriteMovies()
    }

    suspend fun addFavorite(movie: Movie) {
        repository.addFavorite(movie)
    }

    suspend fun removeFavorite(movie: Movie) {
        repository.removeFavorite(movie)
    }

    fun isFavorite(movieId: Int): Flow<Boolean> {
        return repository.isFavorite(movieId)
    }
}

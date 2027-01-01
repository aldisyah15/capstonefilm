package com.example.capstonefilm.core.domain.repository

import com.example.capstonefilm.core.domain.model.Movie
import kotlinx.coroutines.flow.Flow

interface MovieRepository {
    fun getPopularMovies(): Flow<List<Movie>>
    suspend fun getMovieDetail(movieId: Int): Movie
    fun getFavoriteMovies(): Flow<List<Movie>>
    suspend fun addFavorite(movie: Movie)
    suspend fun removeFavorite(movie: Movie)
}
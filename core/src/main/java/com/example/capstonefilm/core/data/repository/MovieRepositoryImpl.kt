package com.example.capstonefilm.core.data.repository

import com.example.capstonefilm.core.data.local.room.MovieDao
import com.example.capstonefilm.core.data.remote.network.ApiService
import com.example.capstonefilm.core.data.utils.DataMapper
import com.example.capstonefilm.core.domain.model.Movie
import com.example.capstonefilm.core.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

class MovieRepositoryImpl(
    private val apiService: ApiService,
    private val movieDao: MovieDao
) : MovieRepository {

    private companion object {
        const val API_KEY = "0afb2baeef0ac6500403dd2113858914"
    }

    override fun getPopularMovies(): Flow<List<Movie>> = flow {
        val response = apiService.getPopularMovies(API_KEY)
        emit(DataMapper.mapResponsesToDomain(response.results))
    }

    override suspend fun getMovieDetail(movieId: Int): Movie {
        val response = apiService.getMovieDetail(movieId, API_KEY)
        val domain = DataMapper.mapResponseToDomain(response)
        // Jangan selalu false: cek Room apakah film ini sudah difavoritkan.
        val favorite = movieDao.getFavoriteById(movieId) != null
        return domain.copy(isFavorite = favorite)
    }

    override fun getFavoriteMovies(): Flow<List<Movie>> {
        return movieDao.getFavoriteMovies().map {
            DataMapper.mapEntitiesToDomain(it)
        }
    }

    override suspend fun addFavorite(movie: Movie) {
        val entity = DataMapper.mapDomainToEntity(movie.copy(isFavorite = true))
        movieDao.insertFavorite(entity)
    }

    override suspend fun removeFavorite(movie: Movie) {
        val entity = DataMapper.mapDomainToEntity(movie)
        movieDao.deleteFavorite(entity)
    }

    override fun isFavorite(movieId: Int): Flow<Boolean> {
        return movieDao.observeFavoriteById(movieId).map { it != null }
    }
}

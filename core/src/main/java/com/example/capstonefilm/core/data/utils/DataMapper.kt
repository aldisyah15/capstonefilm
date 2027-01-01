package com.example.capstonefilm.core.data.utils

import com.example.capstonefilm.core.data.local.entity.MovieEntity
import com.example.capstonefilm.core.data.remote.response.MovieResponse
import com.example.capstonefilm.core.domain.model.Movie

object DataMapper {

    fun mapResponsesToDomain(input: List<MovieResponse>): List<Movie> {
        return input.map { mapResponseToDomain(it) }
    }

    fun mapResponseToDomain(input: MovieResponse): Movie {
        return Movie(
            id = input.id,
            title = input.title,
            overview = input.overview,
            posterPath = input.posterPath,
            rating = input.rating,
            isFavorite = false
        )
    }

    fun mapEntitiesToDomain(input: List<MovieEntity>): List<Movie> {
        return input.map {
            Movie(
                id = it.id,
                title = it.title,
                overview = it.overview,
                posterPath = it.posterPath,
                rating = it.rating,
                isFavorite = it.isFavorite
            )
        }
    }

    fun mapDomainToEntity(input: Movie): MovieEntity {
        return MovieEntity(
            id = input.id,
            title = input.title,
            overview = input.overview,
            posterPath = input.posterPath,
            rating = input.rating,
            isFavorite = input.isFavorite
        )
    }
}
package com.example.capstonefilm.core.data.local.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.capstonefilm.core.data.local.entity.MovieEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MovieDao {

    @Query("SELECT * FROM movies")
    fun getFavoriteMovies(): Flow<List<MovieEntity>>

    // Dipakai sekali saat memuat detail: apakah film ini sudah favorit?
    @Query("SELECT * FROM movies WHERE id = :movieId")
    suspend fun getFavoriteById(movieId: Int): MovieEntity?

    // Sumber reaktif status favorit: berubah otomatis saat
    // insert/delete favorit, tanpa perlu memuat ulang detail.
    @Query("SELECT * FROM movies WHERE id = :movieId")
    fun observeFavoriteById(movieId: Int): Flow<MovieEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(movie: MovieEntity)

    @Delete
    suspend fun deleteFavorite(movie: MovieEntity)
}

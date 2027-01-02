package com.example.capstonefilm.core.data.local.room


import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.capstonefilm.core.data.local.entity.MovieEntity

@Database(
    entities = [MovieEntity::class],
    // v2: database kini terenkripsi SQLCipher (lihat CoreModule.kt).
    // fallbackToDestructiveMigration() menghapus DB plaintext v1 lama.
    version = 2,
    exportSchema = false
)
abstract class MovieDatabase : RoomDatabase() {
    abstract fun movieDao(): MovieDao
}
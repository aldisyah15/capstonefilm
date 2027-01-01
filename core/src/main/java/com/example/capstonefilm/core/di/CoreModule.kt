package com.example.capstonefilm.core.di
import androidx.room.Room
import com.example.capstonefilm.core.data.local.room.MovieDatabase
import com.example.capstonefilm.core.data.remote.network.ApiService
import com.example.capstonefilm.core.data.repository.MovieRepositoryImpl
import com.example.capstonefilm.core.domain.repository.MovieRepository
import com.example.capstonefilm.core.domain.usecase.MovieUseCase
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val databaseModule = module {
    single {
        Room.databaseBuilder(
            androidContext(),
            MovieDatabase::class.java,
            "Movie.db"
        ).fallbackToDestructiveMigration().build()
    }
    factory { get<MovieDatabase>().movieDao() }
}

val networkModule = module {
    single {
        Retrofit.Builder()
            .baseUrl("https://api.themoviedb.org/3/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}

val repositoryModule = module {
    single<MovieRepository> {
        MovieRepositoryImpl(get(), get())
    }
}

val useCaseModule = module {
    factory { MovieUseCase(get()) }
}
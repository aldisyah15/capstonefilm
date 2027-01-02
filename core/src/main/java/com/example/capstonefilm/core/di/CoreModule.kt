package com.example.capstonefilm.core.di
import androidx.room.Room
import com.example.capstonefilm.core.data.local.room.MovieDatabase
import com.example.capstonefilm.core.data.remote.network.ApiService
import com.example.capstonefilm.core.data.remote.network.CertificatePinning
import com.example.capstonefilm.core.data.repository.MovieRepositoryImpl
import com.example.capstonefilm.core.domain.repository.MovieRepository
import com.example.capstonefilm.core.domain.usecase.MovieUseCase
import net.sqlcipher.database.SupportFactory
import okhttp3.OkHttpClient
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val databaseModule = module {
    single {
        // Enkripsi database Room dengan SQLCipher (net.zetetic).
        // Passphrase ini hanya untuk tugas Capstone; di produksi
        // passphrase harus disimpan di Android Keystore /
        // EncryptedSharedPreferences, bukan hardcode seperti ini.
        val passphrase = "CapstoneFilm-DB-2027".toByteArray()
        val factory = SupportFactory(passphrase)
        Room.databaseBuilder(
            androidContext(),
            MovieDatabase::class.java,
            "Movie.db"
        )
            .openHelperFactory(factory)
            .fallbackToDestructiveMigration().build()
    }
    factory { get<MovieDatabase>().movieDao() }
}

val networkModule = module {
    single {
        // Certificate pinning: OkHttp hanya menerima rantai sertifikat
        // api.themoviedb.org yang cocok dengan pin di
        // CertificatePinning.kt, jadi MITM dengan sertifikat lain ditolak.
        val okHttpClient = OkHttpClient.Builder()
            .certificatePinner(CertificatePinning.certificatePinner)
            .build()
        Retrofit.Builder()
            .baseUrl("https://api.themoviedb.org/3/")
            .client(okHttpClient)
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

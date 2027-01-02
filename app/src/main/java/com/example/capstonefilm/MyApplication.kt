package com.example.capstonefilm

import android.app.Application
import android.content.Context
import com.example.capstonefilm.core.di.databaseModule
import com.example.capstonefilm.core.di.networkModule
import com.example.capstonefilm.core.di.repositoryModule
import com.example.capstonefilm.core.di.useCaseModule
import com.example.capstonefilm.di.viewModelModule
import com.google.android.play.core.splitcompat.SplitCompat
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class MyApplication : Application() {

    override fun attachBaseContext(base: Context) {
        super.attachBaseContext(base)
        // Wajib untuk dynamic feature (SplitCompat).
        SplitCompat.install(this)
    }

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@MyApplication)
            modules(
                listOf(
                    databaseModule,
                    networkModule,
                    repositoryModule,
                    useCaseModule,
                    viewModelModule
                )
            )
        }
    }
}

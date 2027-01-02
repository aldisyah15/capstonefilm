package com.example.capstonefilm.di

import com.example.capstonefilm.ui.detail.DetailViewModel
import com.example.capstonefilm.ui.home.HomeViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {
    viewModel { HomeViewModel(get()) }
    viewModel { DetailViewModel(get()) }
    // FavoriteViewModel TIDAK didaftarkan di sini lagi.
    // Modulnya ada di favorites/di/FavoriteModule.kt dan dimuat
    // oleh FavoriteFragment sendiri lewat loadKoinModules().
}

package com.example.capstonefilm.di

import com.example.capstonefilm.favorites.ui.FavoriteViewModel
import com.example.capstonefilm.ui.detail.DetailViewModel
import com.example.capstonefilm.ui.home.HomeViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {
    viewModel { HomeViewModel(get()) }
    viewModel { DetailViewModel(get()) }
    viewModel { FavoriteViewModel(get()) }
}

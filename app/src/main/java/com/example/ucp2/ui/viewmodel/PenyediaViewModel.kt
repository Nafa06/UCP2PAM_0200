package com.example.ucp2.ui.viewmodel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ucp2.TernakKuApplication

object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer {
            AuthViewModel(aplikasiTernakKu().container.ternakRepository)
        }
        initializer {
            HomeViewModel(aplikasiTernakKu().container.ternakRepository)
        }
        initializer {
            EntryViewModel(aplikasiTernakKu().container.ternakRepository)
        }
        initializer {
            DetailViewModel(
                this.createSavedStateHandle(),
                aplikasiTernakKu().container.ternakRepository
            )
        }
        initializer {
            EditViewModel(
                this.createSavedStateHandle(),
                aplikasiTernakKu().container.ternakRepository
            )
        }
    }
}

fun CreationExtras.aplikasiTernakKu(): TernakKuApplication =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as TernakKuApplication)
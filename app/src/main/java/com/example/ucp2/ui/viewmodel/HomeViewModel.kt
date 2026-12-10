package com.example.ucp2.ui.viewmodel

import com.example.ucp2.data.model.Hewan

sealed interface StatusUiHome {
    data class Success(val daftarHewan: List<Hewan>) : StatusUiHome
    data class Error(val pesan: String, val isUnauthorized: Boolean = false) : StatusUiHome
    data object Loading : StatusUiHome
}
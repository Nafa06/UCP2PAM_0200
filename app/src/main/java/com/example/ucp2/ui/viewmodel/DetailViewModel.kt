package com.example.ucp2.ui.viewmodel

import com.example.ucp2.data.model.Hewan

sealed interface StatusUiDetail {
    data class Success(val hewan: Hewan) : StatusUiDetail
    data class Error(val pesan: String) : StatusUiDetail
    data object Loading : StatusUiDetail
}
package com.example.ucp2.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.ucp2.data.model.Hewan
import com.example.ucp2.data.repository.TernakRepository
import com.example.ucp2.ui.navigation.DestinasiDetail

sealed interface StatusUiDetail {
    data class Success(val hewan: Hewan) : StatusUiDetail
    data class Error(val pesan: String) : StatusUiDetail
    data object Loading : StatusUiDetail
}

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repository: TernakRepository
) : ViewModel() {

    private val hewanId: Int = checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])

    var statusUiDetail: StatusUiDetail by mutableStateOf(StatusUiDetail.Loading)
        private set

    init {
        getHewanById()
    }
}
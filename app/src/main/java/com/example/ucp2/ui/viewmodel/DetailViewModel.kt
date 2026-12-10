package com.example.ucp2.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.data.model.Hewan
import com.example.ucp2.data.repository.TernakRepository
import com.example.ucp2.ui.navigation.DestinasiDetail
import kotlinx.coroutines.launch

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

    fun getHewanById() {
        viewModelScope.launch {
            statusUiDetail = StatusUiDetail.Loading
            val result = repository.getHewanById(hewanId)
            result.onSuccess { hewan ->
                statusUiDetail = StatusUiDetail.Success(hewan)
            }.onFailure { err ->
                statusUiDetail = StatusUiDetail.Error(err.message ?: "Data tidak ditemukan")
            }
        }
    }

    fun deleteHewan(onDeleted: () -> Unit) {
        viewModelScope.launch {
            val result = repository.deleteHewan(hewanId)
            result.onSuccess {
                onDeleted()
            }.onFailure { err ->
                statusUiDetail = StatusUiDetail.Error(err.message ?: "Gagal menghapus data")
            }
        }
    }
}
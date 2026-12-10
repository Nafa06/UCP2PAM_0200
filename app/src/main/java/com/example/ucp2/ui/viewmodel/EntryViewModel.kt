package com.example.ucp2.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.data.model.DetailHewanForm
import com.example.ucp2.data.model.UIStateHewan
import com.example.ucp2.data.model.toHewanRequest
import com.example.ucp2.data.repository.TernakRepository
import kotlinx.coroutines.launch

class EntryViewModel(private val repository: TernakRepository) : ViewModel() {

    var uiStateHewan by mutableStateOf(UIStateHewan())
        private set

    fun updateUiState(detailHewan: DetailHewanForm) {
        uiStateHewan = uiStateHewan.copy(
            detailHewan = detailHewan,
            isEntryValid = validasiInput(detailHewan),
            errorMessage = null
        )
    }

    private fun validasiInput(uiState: DetailHewanForm = uiStateHewan.detailHewan): Boolean {
        val hargaValid = (uiState.harga.toIntOrNull() ?: 0) > 0
        val tanggalValid = uiState.tanggalLahir.isBlank() ||
                Regex("^\\d{4}-\\d{2}-\\d{2}$").matches(uiState.tanggalLahir.trim())

        return uiState.nama.isNotBlank() &&
                uiState.jenis.isNotBlank() &&
                hargaValid &&
                tanggalValid
    }

    fun saveHewan(onSuccess: () -> Unit) {
        if (!validasiInput()) {
            uiStateHewan = uiStateHewan.copy(
                errorMessage = "Pastikan nama, jenis, harga (>0), dan format tanggal (YYYY-MM-DD) valid"
            )
            return
        }

        viewModelScope.launch {
            uiStateHewan = uiStateHewan.copy(isLoading = true, errorMessage = null)
            val result = repository.createHewan(uiStateHewan.detailHewan.toHewanRequest())
            result.onSuccess {
                uiStateHewan = uiStateHewan.copy(isLoading = false)
                onSuccess()
            }.onFailure { err ->
                uiStateHewan = uiStateHewan.copy(
                    isLoading = false,
                    errorMessage = err.message ?: "Gagal menyimpan data"
                )
            }
        }
    }
}
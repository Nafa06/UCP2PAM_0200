package com.example.ucp2.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.data.model.DetailHewanForm
import com.example.ucp2.data.model.UIStateHewan
import com.example.ucp2.data.model.toDetailHewanForm
import com.example.ucp2.data.repository.TernakRepository
import com.example.ucp2.ui.navigation.DestinasiEdit
import kotlinx.coroutines.launch

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repository: TernakRepository
) : ViewModel() {

    private val hewanId: Int = checkNotNull(savedStateHandle[DestinasiEdit.itemIdArg])

    var uiStateHewan by mutableStateOf(UIStateHewan(isLoading = true))
        private set

    init {
        loadExistingHewan()
    }

    private fun loadExistingHewan() {
        viewModelScope.launch {
            uiStateHewan = uiStateHewan.copy(isLoading = true, errorMessage = null)
            val result = repository.getHewanById(hewanId)
            result.onSuccess { hewan ->
                val form = hewan.toDetailHewanForm()
                uiStateHewan = UIStateHewan(
                    detailHewan = form,
                    isEntryValid = validasiInput(form),
                    isLoading = false
                )
            }.onFailure { err ->
                uiStateHewan = uiStateHewan.copy(
                    isLoading = false,
                    errorMessage = err.message ?: "Gagal memuat data"
                )
            }
        }
    }

    fun updateUiState(detailHewan: DetailHewanForm) {
        uiStateHewan = uiStateHewan.copy(
            detailHewan = detailHewan,
            isEntryValid = validasiInput(detailHewan),
            errorMessage = null
        )
    }
}
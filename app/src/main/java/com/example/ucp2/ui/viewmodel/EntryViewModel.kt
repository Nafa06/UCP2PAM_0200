package com.example.ucp2.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.ucp2.data.model.DetailHewanForm
import com.example.ucp2.data.model.UIStateHewan
import com.example.ucp2.data.repository.TernakRepository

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
}
package com.example.ucp2.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.ucp2.data.model.UIStateHewan
import com.example.ucp2.data.repository.TernakRepository
import com.example.ucp2.ui.navigation.DestinasiEdit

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
}
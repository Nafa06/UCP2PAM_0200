package com.example.ucp2.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.data.model.Hewan
import com.example.ucp2.data.repository.TernakRepository
import kotlinx.coroutines.launch

sealed interface StatusUiHome {
    data class Success(val daftarHewan: List<Hewan>) : StatusUiHome
    data class Error(val pesan: String, val isUnauthorized: Boolean = false) : StatusUiHome
    data object Loading : StatusUiHome
}

class HomeViewModel(private val repository: TernakRepository) : ViewModel() {

    var statusUiHome: StatusUiHome by mutableStateOf(StatusUiHome.Loading)
        private set

    var searchQuery by mutableStateOf("")
        private set

    var selectedStatusFilter by mutableStateOf("semua")
        private set

    private var allHewanCache: List<Hewan> = emptyList()

    val currentUsername: String
        get() = repository.getUsername()

    init {
        loadHewan()
    }

    fun loadHewan() {
        viewModelScope.launch {
            statusUiHome = StatusUiHome.Loading
            val result = repository.getAllHewan()
            result.onSuccess { list ->
                allHewanCache = list
                applyFilterAndSearch()
            }.onFailure { err ->
                val unauthorized = !repository.isLoggedIn()
                statusUiHome = StatusUiHome.Error(
                    pesan = err.message ?: "Gagal memuat data",
                    isUnauthorized = unauthorized
                )
            }
        }
    }

    fun updateSearchQuery(query: String) {
        searchQuery = query
        applyFilterAndSearch()
    }

    fun updateStatusFilter(filter: String) {
        selectedStatusFilter = filter
        applyFilterAndSearch()
    }

    private fun applyFilterAndSearch() {
        val filtered = allHewanCache.filter { hewan ->
            val cocokStatus = selectedStatusFilter == "semua" ||
                    hewan.status.equals(selectedStatusFilter, ignoreCase = true)
            val cocokQuery = searchQuery.isBlank() ||
                    hewan.nama.contains(searchQuery, ignoreCase = true) ||
                    hewan.jenis.contains(searchQuery, ignoreCase = true)
            cocokStatus && cocokQuery
        }
        statusUiHome = StatusUiHome.Success(filtered)
    }

    fun deleteHewan(id: Int) {
        viewModelScope.launch {
            val result = repository.deleteHewan(id)
            result.onSuccess {
                loadHewan()
            }.onFailure { err ->
                statusUiHome = StatusUiHome.Error(err.message ?: "Gagal menghapus data")
            }
        }
    }

    fun logout(onLoggedOut: () -> Unit) {
        repository.logout()
        onLoggedOut()
    }
}
package com.example.ucp2.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.data.repository.TernakRepository
import kotlinx.coroutines.launch

data class AuthUiState(
    val username: String = "",
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val successMessage: String? = null
)

class AuthViewModel(private val repository: TernakRepository) : ViewModel() {

    var uiState by mutableStateOf(AuthUiState())
        private set

    fun updateUsername(value: String) {
        uiState = uiState.copy(username = value, errorMessage = null)
    }

    fun updateEmail(value: String) {
        uiState = uiState.copy(email = value, errorMessage = null)
    }

    fun updatePassword(value: String) {
        uiState = uiState.copy(password = value, errorMessage = null)
    }

    fun clearMessages() {
        uiState = uiState.copy(errorMessage = null, successMessage = null)
    }

    fun login(onSuccess: () -> Unit) {
        val email = uiState.email.trim()
        val password = uiState.password

        if (email.isBlank() || password.isBlank()) {
            uiState = uiState.copy(errorMessage = "Email dan password wajib diisi")
            return
        }

        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, errorMessage = null)
            val result = repository.login(email, password)
            result.onSuccess {
                uiState = uiState.copy(isLoading = false, password = "")
                onSuccess()
            }.onFailure { err ->
                uiState = uiState.copy(
                    isLoading = false,
                    errorMessage = err.message ?: "Login gagal"
                )
            }
        }
    }

    fun register(onSuccess: () -> Unit) {
        val username = uiState.username.trim()
        val email = uiState.email.trim()
        val password = uiState.password

        when {
            username.length < 3 -> {
                uiState = uiState.copy(errorMessage = "Username minimal 3 karakter")
                return
            }
            username.contains(" ") -> {
                uiState = uiState.copy(errorMessage = "Username tidak boleh mengandung spasi")
                return
            }
            !email.contains("@") -> {
                uiState = uiState.copy(errorMessage = "Format email tidak valid")
                return
            }
            password.length < 8 -> {
                uiState = uiState.copy(errorMessage = "Password minimal 8 karakter")
                return
            }
        }

        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, errorMessage = null)
            val result = repository.register(username, email, password)
            result.onSuccess { res ->
                uiState = uiState.copy(
                    isLoading = false,
                    password = "",
                    successMessage = res.message
                )
                onSuccess()
            }.onFailure { err ->
                uiState = uiState.copy(
                    isLoading = false,
                    errorMessage = err.message ?: "Registrasi gagal"
                )
            }
        }
    }
}
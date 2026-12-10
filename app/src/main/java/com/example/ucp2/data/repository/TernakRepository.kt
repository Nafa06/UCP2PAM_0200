package com.example.ucp2.data.repository

import com.example.ucp2.data.local.SessionManager
import com.example.ucp2.data.model.ErrorResponse
import com.example.ucp2.data.model.Hewan
import com.example.ucp2.data.model.HewanRequest
import com.example.ucp2.data.model.LoginResponse
import com.example.ucp2.data.model.RegisterRequest
import com.example.ucp2.data.model.RegisterResponse
import com.example.ucp2.data.remote.TernakApiService
import com.google.gson.Gson
import retrofit2.Response

interface TernakRepository {
    suspend fun register(username: String, email: String, password: String): Result<RegisterResponse>
    suspend fun login(email: String, password: String): Result<LoginResponse>
    fun logout()
    fun isLoggedIn(): Boolean
    fun getUsername(): String

    suspend fun getAllHewan(): Result<List<Hewan>>
    suspend fun getHewanById(id: Int): Result<Hewan>
    suspend fun createHewan(request: HewanRequest): Result<Hewan>
    suspend fun updateHewan(id: Int, request: HewanRequest): Result<Hewan>
    suspend fun deleteHewan(id: Int): Result<String>
}

class NetworkTernakRepository(
    private val apiService: TernakApiService,
    private val sessionManager: SessionManager
) : TernakRepository {

    private val gson = Gson()

    private fun <T> parseErrorMessage(response: Response<T>): String {
        return try {
            val errorBody = response.errorBody()?.string()
            if (!errorBody.isNullOrBlank()) {
                val parsed = gson.fromJson(errorBody, ErrorResponse::class.java)
                val validationMsg = parsed.errors?.firstOrNull()?.msg
                validationMsg ?: parsed.message ?: "Error ${response.code()}: ${response.message()}"
            } else {
                "Error ${response.code()}: ${response.message()}"
            }
        } catch (e: Exception) {
            "Terjadi kesalahan (${response.code()})"
        }
    }

    override suspend fun register(
        username: String,
        email: String,
        password: String
    ): Result<RegisterResponse> {
        return try {
            val response = apiService.register(RegisterRequest(username, email, password))
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception(parseErrorMessage(response)))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Gagal terhubung ke server: ${e.localizedMessage}"))
        }
    }
}
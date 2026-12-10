package com.example.ucp2.data.repository

import com.example.ucp2.data.local.SessionManager
import com.example.ucp2.data.model.ErrorResponse
import com.example.ucp2.data.model.Hewan
import com.example.ucp2.data.model.HewanRequest
import com.example.ucp2.data.model.LoginRequest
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

    override suspend fun login(email: String, password: String): Result<LoginResponse> {
        return try {
            val response = apiService.login(LoginRequest(email, password))
            if (response.isSuccessful && response.body() != null) {
                val body = response.body()!!
                if (!body.token.isNullOrBlank() && body.user != null) {
                    sessionManager.saveSession(body.token, body.user.id, body.user.username)
                }
                Result.success(body)
            } else {
                Result.failure(Exception(parseErrorMessage(response)))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Gagal terhubung ke server: ${e.localizedMessage}"))
        }
    }

    override fun logout() {
        sessionManager.clearSession()
    }

    override fun isLoggedIn(): Boolean = sessionManager.isLoggedIn()

    override fun getUsername(): String = sessionManager.getUsername()

    override suspend fun getAllHewan(): Result<List<Hewan>> {
        return try {
            val response = apiService.getAllHewan()
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!.data)
            } else {
                if (response.code() == 401 || response.code() == 403) {
                    sessionManager.clearSession()
                }
                Result.failure(Exception(parseErrorMessage(response)))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Gagal memuat data ternak: ${e.localizedMessage}"))
        }
    }

    override suspend fun getHewanById(id: Int): Result<Hewan> {
        return try {
            val response = apiService.getHewanById(id)
            val data = response.body()?.data
            if (response.isSuccessful && data != null) {
                Result.success(data)
            } else {
                Result.failure(Exception(parseErrorMessage(response)))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Gagal memuat detail ternak: ${e.localizedMessage}"))
        }
    }

    override suspend fun createHewan(request: HewanRequest): Result<Hewan> {
        return try {
            val response = apiService.createHewan(request)
            val data = response.body()?.data
            if (response.isSuccessful && data != null) {
                Result.success(data)
            } else {
                Result.failure(Exception(parseErrorMessage(response)))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Gagal menambah data ternak: ${e.localizedMessage}"))
        }
    }

    override suspend fun updateHewan(id: Int, request: HewanRequest): Result<Hewan> {
        return try {
            val response = apiService.updateHewan(id, request)
            val data = response.body()?.data
            if (response.isSuccessful && data != null) {
                Result.success(data)
            } else {
                Result.failure(Exception(parseErrorMessage(response)))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Gagal memperbarui data ternak: ${e.localizedMessage}"))
        }
    }

    override suspend fun deleteHewan(id: Int): Result<String> {
        return try {
            val response = apiService.deleteHewan(id)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!.message)
            } else {
                Result.failure(Exception(parseErrorMessage(response)))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Gagal menghapus data ternak: ${e.localizedMessage}"))
        }
    }
}
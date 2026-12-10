package com.example.ucp2.data.repository

import com.example.ucp2.data.model.Hewan
import com.example.ucp2.data.model.HewanRequest
import com.example.ucp2.data.model.LoginResponse
import com.example.ucp2.data.model.RegisterResponse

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
}
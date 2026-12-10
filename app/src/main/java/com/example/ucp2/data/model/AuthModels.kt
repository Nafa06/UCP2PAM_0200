package com.example.ucp2.data.model

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    val email: String,
    val password: String
)

data class LoginResponse(
    val message: String,
    val token: String?,
    val user: UserData?
)

data class RegisterRequest(
    val username: String,
    val email: String,
    val password: String
)

data class RegisterResponse(
    val message: String,
    val data: UserData?
)

data class UserData(
    val id: String,
    val username: String,
    val email: String? = null
)

data class ValidationErrorItem(
    val msg: String,
    val path: String? = null
)

data class ErrorResponse(
    val success: Boolean? = null,
    val message: String? = null,
    val errors: List<ValidationErrorItem>? = null
)
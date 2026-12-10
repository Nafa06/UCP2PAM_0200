package com.example.ucp2.data.model

import com.google.gson.annotations.SerializedName

data class Hewan(
    val id: Int = 0,
    val nama: String = "",
    val jenis: String = "",
    @SerializedName("tanggal_lahir")
    val tanggalLahir: String? = null,
    val harga: Int = 0,
    val status: String = "tersedia",
    val createdAt: String? = null,
    val updatedAt: String? = null
)

data class HewanRequest(
    val nama: String,
    val jenis: String,
    @SerializedName("tanggal_lahir")
    val tanggalLahir: String?,
    val harga: Int,
    val status: String
)

data class HewanListResponse(
    val success: Boolean,
    val message: String,
    val data: List<Hewan> = emptyList()
)

data class HewanSingleResponse(
    val success: Boolean,
    val message: String,
    val data: Hewan? = null
)

data class DeleteResponse(
    val success: Boolean,
    val message: String
)

data class DetailHewanForm(
    val id: Int = 0,
    val nama: String = "",
    val jenis: String = "",
    val tanggalLahir: String = "",
    val harga: String = "",
    val status: String = "tersedia"
)

data class UIStateHewan(
    val detailHewan: DetailHewanForm = DetailHewanForm(),
    val isEntryValid: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

fun DetailHewanForm.toHewanRequest(): HewanRequest = HewanRequest(
    nama = nama.trim(),
    jenis = jenis.trim(),
    tanggalLahir = tanggalLahir.trim().ifBlank { null },
    harga = harga.toIntOrNull() ?: 0,
    status = status
)

fun Hewan.toDetailHewanForm(): DetailHewanForm = DetailHewanForm(
    id = id,
    nama = nama,
    jenis = jenis,
    tanggalLahir = tanggalLahir ?: "",
    harga = harga.toString(),
    status = status
)
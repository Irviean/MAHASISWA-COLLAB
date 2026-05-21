package com.example.mahasiswacollab.model

// Model data untuk menampung riwayat lamaran proyek oleh pengguna
data class ProjectApplication(
    val projectTitle: String,
    val divisionOrMajor: String,
    val ownerName: String,
    val status: String // "Pending", "Diterima", atau "Ditolak"
)
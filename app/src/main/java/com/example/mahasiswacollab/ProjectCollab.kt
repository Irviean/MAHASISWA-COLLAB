package com.example.mahasiswacollab.model

data class ProjectCollab(
    val id: String = "",
    val title: String,
    val description: String,
    val ownerName: String,
    val divisionOrMajor: String,
    val tags: List<String> = emptyList()
)
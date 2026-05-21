package com.example.mahasiswacollab

import com.example.mahasiswacollab.model.ProjectApplication

object AppGlobalData {
    // Inisialisasi list riwayat dengan data dummy agar tidak kosong/error saat dibuka
    val applicationHistory = mutableListOf<ProjectApplication>(
        ProjectApplication(
            projectTitle = "Pengembangan App Mobile Budaya Javanese",
            divisionOrMajor = "Teknologi Rekayasa Multimedia",
            ownerName = "Irviean Yoga",
            status = "Pending"
        ),
        ProjectApplication(
            projectTitle = "Website Platform Assessment UX",
            divisionOrMajor = "Teknologi Rekayasa Multimedia",
            ownerName = "Rian Mahardika",
            status = "Diterima"
        )
    )
}
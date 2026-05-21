package com.example.mahasiswacollab

import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.mahasiswacollab.model.ProjectApplication

class DetailProjectActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_project)

        // Inisialisasi View berdasarkan layout terbaru
        val tvDetailMajor = findViewById<TextView>(R.id.tvDetailMajor)
        val tvDetailTitle = findViewById<TextView>(R.id.tvDetailTitle)
        val tvDetailOwner = findViewById<TextView>(R.id.tvDetailOwner)
        val tvDetailDescription = findViewById<TextView>(R.id.tvDetailDescription)
        val btnJoinConnect = findViewById<Button>(R.id.btnJoinConnect)
        val btnBackDetail = findViewById<ImageButton>(R.id.btnBackDetail) // Tombol kembali baru

        // Ambil data dari intent
        val title = intent.getStringExtra("EXTRA_TITLE") ?: ""
        val major = intent.getStringExtra("EXTRA_MAJOR") ?: ""
        val owner = intent.getStringExtra("EXTRA_OWNER") ?: ""
        val description = intent.getStringExtra("EXTRA_DESCRIPTION") ?: ""

        // Set data ke tampilan
        tvDetailMajor.text = major
        tvDetailTitle.text = title
        tvDetailOwner.text = "Oleh: $owner"
        tvDetailDescription.text = description

        // Fungsi Tombol Kembali (Disamakan dengan Profile & Add Project)
        btnBackDetail.setOnClickListener {
            finish()
        }

        // Logika Join Project (Struktur kode asli dipertahankan)
        btnJoinConnect.setOnClickListener {
            // Cek apakah proyek ini sudah pernah dilamar agar tidak dobel
            val alreadyApplied = AppGlobalData.applicationHistory.any { it.projectTitle == title }

            if (alreadyApplied) {
                Toast.makeText(this, "Kamu sudah mengajukan bergabung ke proyek ini!", Toast.LENGTH_SHORT).show()
            } else {
                // Tambah data lamaran ke list global dengan status awal "Pending"
                val newApplication = ProjectApplication(
                    projectTitle = title,
                    divisionOrMajor = major,
                    ownerName = owner,
                    status = "Pending"
                )
                AppGlobalData.applicationHistory.add(0, newApplication)

                Toast.makeText(this, "Berhasil mengajukan lamaran bergabung!", Toast.LENGTH_LONG).show()
                finish() // Otomatis kembali ke halaman utama setelah melamar
            }
        }
    }
}
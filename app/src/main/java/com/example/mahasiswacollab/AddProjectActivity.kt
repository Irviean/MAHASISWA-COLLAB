package com.example.mahasiswacollab

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class AddProjectActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_project)

        val tvAddHeader = findViewById<TextView>(R.id.tvAddHeader)
        val etTitle = findViewById<TextInputEditText>(R.id.etTitle)
        val etMajor = findViewById<TextInputEditText>(R.id.etMajor)
        val etOwner = findViewById<TextInputEditText>(R.id.etOwner)
        val etDescription = findViewById<TextInputEditText>(R.id.etDescription)
        val btnSaveProject = findViewById<View>(R.id.btnSaveProject)

        // Inisialisasi tombol kembali yang baru ditambahkan di XML
        val btnBackAdd = findViewById<ImageButton>(R.id.btnBackAdd)

        // Logika untuk tombol kembali agar aplikasi tidak hang/error saat ditekan
        btnBackAdd.setOnClickListener {
            finish()
        }

        // Logika mode Edit (mengambil data dari intent)
        val isEdit = intent.getBooleanExtra("IS_EDIT", false)
        if (isEdit) {
            tvAddHeader?.text = "Edit Kolaborasi"
            etTitle?.setText(intent.getStringExtra("EXTRA_TITLE"))
            etMajor?.setText(intent.getStringExtra("EXTRA_MAJOR"))
            etOwner?.setText(intent.getStringExtra("EXTRA_OWNER"))
            etDescription?.setText(intent.getStringExtra("EXTRA_DESCRIPTION"))
        }

        // Logika simpan proyek
        btnSaveProject?.setOnClickListener {
            val title = etTitle?.text?.toString()?.trim() ?: ""
            val major = etMajor?.text?.toString()?.trim() ?: ""
            val owner = etOwner?.text?.toString()?.trim() ?: ""
            val description = etDescription?.text?.toString()?.trim() ?: ""

            if (title.isEmpty() || major.isEmpty() || owner.isEmpty() || description.isEmpty()) {
                Toast.makeText(this, "Harap semua kolom diisi!", Toast.LENGTH_SHORT).show()
            } else {
                val resultIntent = Intent().apply {
                    putExtra("EXTRA_TITLE", title)
                    putExtra("EXTRA_MAJOR", major)
                    putExtra("EXTRA_OWNER", owner)
                    putExtra("EXTRA_DESCRIPTION", description)
                }
                setResult(Activity.RESULT_OK, resultIntent)
                finish()
            }
        }
    }
}
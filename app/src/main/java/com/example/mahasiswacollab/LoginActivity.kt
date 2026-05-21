package com.example.mahasiswacollab

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etUsername = findViewById<TextInputEditText>(R.id.etUsername)
        val etPassword = findViewById<TextInputEditText>(R.id.etPassword)
        val btnLoginSubmit = findViewById<Button>(R.id.btnLoginSubmit)
        val tvToRegister = findViewById<TextView>(R.id.tvToRegister)

        btnLoginSubmit.setOnClickListener {
            val inputUser = etUsername.text.toString().trim()
            val inputPass = etPassword.text.toString().trim()

            // Ambil data auth yang terdaftar di SharedPreferences
            val sharedPref = getSharedPreferences("UserAuth", Context.MODE_PRIVATE)
            val savedUser = sharedPref.getString("KEY_USERNAME", null)
            val savedPass = sharedPref.getString("KEY_PASSWORD", null)

            if (inputUser.isEmpty() || inputPass.isEmpty()) {
                Toast.makeText(this, "Harap isi semua kolom!", Toast.LENGTH_SHORT).show()
            } else if (inputUser == savedUser && inputPass == savedPass) {
                // Login sukses, langsung lempar ke MainActivity
                Toast.makeText(this, "Login Berhasil!", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish() // Tutup LoginActivity agar saat di-back tidak balik ke sini
            } else {
                Toast.makeText(this, "Username atau Password salah!", Toast.LENGTH_SHORT).show()
            }
        }

        tvToRegister.setOnClickListener {
            // Pindah ke halaman pendaftaran
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }
}
package com.example.mahasiswacollab

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val etRegUsername = findViewById<TextInputEditText>(R.id.etRegUsername)
        val etRegPassword = findViewById<TextInputEditText>(R.id.etRegPassword)
        val btnRegisterSubmit = findViewById<Button>(R.id.btnRegisterSubmit)
        val tvToLogin = findViewById<TextView>(R.id.tvToLogin)

        btnRegisterSubmit.setOnClickListener {
            val username = etRegUsername.text.toString().trim()
            val password = etRegPassword.text.toString().trim()

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Username dan Password tidak boleh kosong!", Toast.LENGTH_SHORT).show()
            } else {
                // Simpan kredensial ke SharedPreferences lokal
                val sharedPref = getSharedPreferences("UserAuth", Context.MODE_PRIVATE)
                val editor = sharedPref.edit()
                editor.putString("KEY_USERNAME", username)
                editor.putString("KEY_PASSWORD", password)
                editor.apply()

                Toast.makeText(this, "Pendaftaran Berhasil! Silakan Login.", Toast.LENGTH_LONG).show()
                finish() // Tutup halaman register dan kembali ke halaman Login
            }
        }

        tvToLogin.setOnClickListener {
            finish() // Kembali ke halaman Login jika sudah punya akun
        }
    }
}
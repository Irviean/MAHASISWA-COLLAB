package com.example.mahasiswacollab

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Delay selama 2 detik (2000 milidetik)
        Handler(Looper.getMainLooper()).postDelayed({
            // Pindah ke WelcomeActivity (Halaman foto kamu)
            val intent = Intent(this, WelcomeActivity::class.java)
            startActivity(intent)
            finish() // Agar user tidak bisa balik ke splash saat tekan back
        }, 2000)
    }
}
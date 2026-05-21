package com.example.mahasiswacollab

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mahasiswacollab.model.ProjectApplication

class ProfileActivity : AppCompatActivity() {

    // Request code untuk galeri foto
    private val PICK_IMAGE_REQUEST = 100
    private lateinit var ivProfilePicture: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val tvProfileName = findViewById<TextView>(R.id.tvProfileName)
        val tvProfileDesc = findViewById<TextView>(R.id.tvProfileDesc)
        val rvApplications = findViewById<RecyclerView>(R.id.rvApplications)
        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        val btnLogout = findViewById<Button>(R.id.btnLogout)
        val btnEditProfile = findViewById<Button>(R.id.btnEditProfile)
        ivProfilePicture = findViewById(R.id.ivProfilePicture)

        // 1. Fungsi Tombol Kembali
        btnBack.setOnClickListener {
            finish()
        }

        // 2. Tampilkan Data User dari SharedPreferences
        val sharedPref = getSharedPreferences("UserAuth", Context.MODE_PRIVATE)
        val activeUser = sharedPref.getString("KEY_USERNAME", "Nadjma Khayla")
        val activeDesc = sharedPref.getString("KEY_DESCRIPTION", "Mahasiswa Multimedia")
        val imageUriString = sharedPref.getString("KEY_IMAGE_URI", null)

        tvProfileName.text = activeUser
        tvProfileDesc.text = activeDesc
        if (imageUriString != null) {
            ivProfilePicture.setImageURI(Uri.parse(imageUriString))
        }

        // 3. Fungsi Ubah Profil (Nama & Deskripsi)
        btnEditProfile.setOnClickListener {
            showEditDialog(tvProfileName, tvProfileDesc)
        }

        // 4. Fungsi Klik Foto Profil untuk Ganti Gambar
        ivProfilePicture.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK)
            intent.type = "image/*"
            startActivityForResult(intent, PICK_IMAGE_REQUEST)
        }

        // 5. Setup RecyclerView Riwayat Lamaran
        rvApplications.layoutManager = LinearLayoutManager(this)
        val adapter = ApplicationAdapter(AppGlobalData.applicationHistory)
        rvApplications.adapter = adapter

        // 6. Fungsi Tombol Logout
        btnLogout.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            Toast.makeText(this, "Berhasil keluar", Toast.LENGTH_SHORT).show()
        }
    }

    // Fungsi menampilkan Dialog Edit
    private fun showEditDialog(tvName: TextView, tvDesc: TextView) {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Edit Profil")

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(50, 20, 50, 0)

        val etName = EditText(this)
        etName.hint = "Nama Lengkap"
        etName.setText(tvName.text)
        layout.addView(etName)

        val etDesc = EditText(this)
        etDesc.hint = "Deskripsi / Jurusan"
        etDesc.setText(tvDesc.text)
        layout.addView(etDesc)

        builder.setView(layout)

        builder.setPositiveButton("Simpan") { _, _ ->
            val newName = etName.text.toString()
            val newDesc = etDesc.text.toString()

            if (newName.isNotEmpty() && newDesc.isNotEmpty()) {
                // Simpan ke SharedPreferences
                val sharedPref = getSharedPreferences("UserAuth", Context.MODE_PRIVATE)
                with(sharedPref.edit()) {
                    putString("KEY_USERNAME", newName)
                    putString("KEY_DESCRIPTION", newDesc)
                    apply()
                }
                tvName.text = newName
                tvDesc.text = newDesc
                Toast.makeText(this, "Profil diperbarui", Toast.LENGTH_SHORT).show()
            }
        }
        builder.setNegativeButton("Batal", null)
        builder.show()
    }

    // Menangani hasil pemilihan gambar dari galeri
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == Activity.RESULT_OK && data != null) {
            val selectedImageUri: Uri? = data.data
            if (selectedImageUri != null) {
                ivProfilePicture.setImageURI(selectedImageUri)

                // Simpan URI gambar ke SharedPreferences
                val sharedPref = getSharedPreferences("UserAuth", Context.MODE_PRIVATE)
                with(sharedPref.edit()) {
                    putString("KEY_IMAGE_URI", selectedImageUri.toString())
                    apply()
                }
            }
        }
    }

    // Inner Class Adapter untuk List Lamaran
    class ApplicationAdapter(private val appList: List<ProjectApplication>) :
        RecyclerView.Adapter<ApplicationAdapter.AppViewHolder>() {

        class AppViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val tvAppMajor = view.findViewById<TextView>(R.id.tvAppMajor)
            val tvAppTitle = view.findViewById<TextView>(R.id.tvAppTitle)
            val tvAppOwner = view.findViewById<TextView>(R.id.tvAppOwner)
            val tvAppStatus = view.findViewById<TextView>(R.id.tvAppStatus)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AppViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_application, parent, false)
            return AppViewHolder(view)
        }

        override fun onBindViewHolder(holder: AppViewHolder, position: Int) {
            val app = appList[position]
            holder.tvAppMajor.text = app.divisionOrMajor
            holder.tvAppTitle.text = app.projectTitle
            holder.tvAppOwner.text = "Oleh: ${app.ownerName}"
            holder.tvAppStatus.text = app.status

            when (app.status) {
                "Diterima" -> {
                    holder.tvAppStatus.setBackgroundColor(Color.parseColor("#C6F6D5"))
                    holder.tvAppStatus.setTextColor(Color.parseColor("#22543D"))
                }
                "Ditolak" -> {
                    holder.tvAppStatus.setBackgroundColor(Color.parseColor("#FED7D7"))
                    holder.tvAppStatus.setTextColor(Color.parseColor("#742A2A"))
                }
                else -> {
                    holder.tvAppStatus.setBackgroundColor(Color.parseColor("#FEFCBF"))
                    holder.tvAppStatus.setTextColor(Color.parseColor("#744210"))
                }
            }
        }

        override fun getItemCount(): Int = appList.size
    }
}
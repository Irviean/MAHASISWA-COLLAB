package com.example.mahasiswacollab

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mahasiswacollab.model.ProjectCollab
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private val projectList = mutableListOf<ProjectCollab>()
    private val filteredList = mutableListOf<ProjectCollab>()
    private lateinit var projectAdapter: SimpleProjectAdapter

    private var editPosition: Int = -1

    private val startAddProjectResult = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data: Intent? = result.data
            if (data != null) {
                val title = data.getStringExtra("EXTRA_TITLE") ?: ""
                val major = data.getStringExtra("EXTRA_MAJOR") ?: ""
                val owner = data.getStringExtra("EXTRA_OWNER") ?: ""
                val description = data.getStringExtra("EXTRA_DESCRIPTION") ?: ""

                if (editPosition == -1) {
                    val newProject = ProjectCollab(
                        title = title,
                        description = description,
                        ownerName = owner,
                        divisionOrMajor = major // Parameter wajib diisi
                    )
                    projectList.add(0, newProject)
                    Toast.makeText(this, "Proyek berhasil dibagikan!", Toast.LENGTH_SHORT).show()
                } else {
                    projectList[editPosition] = ProjectCollab(
                        title = title,
                        description = description,
                        ownerName = owner,
                        divisionOrMajor = major // Parameter wajib diisi
                    )
                    Toast.makeText(this, "Proyek berhasil diperbarui!", Toast.LENGTH_SHORT).show()
                    editPosition = -1
                }
                updateFilter("")
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etSearch = findViewById<EditText>(R.id.etSearch)
        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        val fabAddProject = findViewById<FloatingActionButton>(R.id.fabAddProject)
        val rvProjects = findViewById<RecyclerView>(R.id.rvProjects)

        // Pastikan ID ini sama dengan yang ada di activity_main.xml
        val btnMultimedia = findViewById<View>(R.id.btnMultimedia)
        val btnIT = findViewById<View>(R.id.btnIT)
        val btnDesain = findViewById<View>(R.id.btnDesain)

        projectAdapter = SimpleProjectAdapter(
            filteredList,
            onItemClick = { project ->
                val intent = Intent(this, DetailProjectActivity::class.java).apply {
                    putExtra("EXTRA_TITLE", project.title)
                    putExtra("EXTRA_MAJOR", project.divisionOrMajor)
                    putExtra("EXTRA_OWNER", project.ownerName)
                    putExtra("EXTRA_DESCRIPTION", project.description)
                }
                startActivity(intent)
            },
            onItemLongClick = { project, position ->
                showOptionsDialog(project, position)
            }
        )

        rvProjects.layoutManager = LinearLayoutManager(this)
        rvProjects.adapter = projectAdapter

        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                updateFilter(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // Logika klik katalog
        btnMultimedia?.setOnClickListener { updateFilter("Multimedia") }
        btnIT?.setOnClickListener { updateFilter("IT") }
        btnDesain?.setOnClickListener { updateFilter("Desain") }

        fabAddProject.setOnClickListener {
            editPosition = -1
            val intent = Intent(this, AddProjectActivity::class.java)
            startAddProjectResult.launch(intent)
        }

        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    rvProjects.smoothScrollToPosition(0)
                    true
                }
                R.id.nav_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                else -> false
            }
        }

        if (projectList.isEmpty()) {
            projectList.add(ProjectCollab(
                title = "App Budaya Javanese",
                divisionOrMajor = "Teknologi Rekayasa Multimedia",
                ownerName = "Nadjma Khayla",
                description = "Pengembangan App Mobile Budaya Javanese"
            ))
            projectList.add(ProjectCollab(
                title = "Website Assessment UX",
                divisionOrMajor = "Teknologi Rekayasa Multimedia",
                ownerName = "Rian Mahardika",
                description = "Proyek riset user experience untuk tugas akhir."
            ))
            updateFilter("")
        }
    }

    private fun updateFilter(query: String) {
        filteredList.clear()
        if (query.isEmpty()) {
            filteredList.addAll(projectList)
        } else {
            val result = projectList.filter {
                it.title.contains(query, ignoreCase = true) ||
                        it.divisionOrMajor.contains(query, ignoreCase = true)
            }
            if (result.isEmpty()) {
                Toast.makeText(this, "Maaf, proyek yang anda cari tidak ada", Toast.LENGTH_SHORT).show()
            } else {
                filteredList.addAll(result)
            }
        }
        projectAdapter.notifyDataSetChanged()
    }

    private fun showOptionsDialog(project: ProjectCollab, position: Int) {
        val options = arrayOf("Edit Proyek", "Hapus Proyek")
        AlertDialog.Builder(this)
            .setTitle("Opsi Proyek")
            .setItems(options) { _, which ->
                when (which) {
                    0 -> {
                        editPosition = projectList.indexOf(project)
                        val intent = Intent(this, AddProjectActivity::class.java).apply {
                            putExtra("IS_EDIT", true)
                            putExtra("EXTRA_TITLE", project.title)
                            putExtra("EXTRA_MAJOR", project.divisionOrMajor)
                            putExtra("EXTRA_OWNER", project.ownerName)
                            putExtra("EXTRA_DESCRIPTION", project.description)
                        }
                        startAddProjectResult.launch(intent)
                    }
                    1 -> {
                        projectList.remove(project)
                        updateFilter("")
                        Toast.makeText(this, "Proyek dihapus", Toast.LENGTH_SHORT).show()
                    }
                }
            }
            .show()
    }
}

class SimpleProjectAdapter(
    private val projectList: List<ProjectCollab>,
    private val onItemClick: (ProjectCollab) -> Unit,
    private val onItemLongClick: (ProjectCollab, Int) -> Unit
) : RecyclerView.Adapter<SimpleProjectAdapter.ProjectViewHolder>() {

    class ProjectViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvMajor: TextView = itemView.findViewById(R.id.tvMajor)
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvDescription: TextView = itemView.findViewById(R.id.tvDescription)
        val tvOwner: TextView = itemView.findViewById(R.id.tvOwner)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProjectViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_project, parent, false)
        return ProjectViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProjectViewHolder, position: Int) {
        val project = projectList[position]
        holder.tvMajor.text = project.divisionOrMajor
        holder.tvTitle.text = project.title
        holder.tvDescription.text = project.description
        holder.tvOwner.text = "Oleh: ${project.ownerName}"

        holder.itemView.setOnClickListener { onItemClick(project) }
        holder.itemView.setOnLongClickListener {
            onItemLongClick(project, position)
            true
        }
    }

    override fun getItemCount(): Int = projectList.size
}
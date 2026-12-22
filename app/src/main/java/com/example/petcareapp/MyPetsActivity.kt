package com.example.petcareapp

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.LinearLayout
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch

class MyPetsActivity : AppCompatActivity() {

    private val viewModel: PetViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_pets)

        val recyclerView = findViewById<RecyclerView>(R.id.rvPets)

        recyclerView.layoutManager = LinearLayoutManager(this)

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.pets.collect { pets ->
                    recyclerView.adapter = PetAdapter(pets)
                }
            }
        }

        findViewById<View>(R.id.btnBack).setOnClickListener {
            finish()
        }

        val addPetClickListener = View.OnClickListener {
            showAddPetDialog()
        }

        findViewById<View>(R.id.btnAddPet).setOnClickListener(addPetClickListener)
        findViewById<View>(R.id.btnAddAnotherPet).setOnClickListener(addPetClickListener)
    }

    private fun showAddPetDialog() {
        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 8, 48, 0)
        }

        val nameInput = EditText(this).apply {
            hint = "Pet name"
        }

        val breedInput = EditText(this).apply {
            hint = "Breed"
        }

        val ageInput = EditText(this).apply {
            hint = "Age (e.g. 2 years old)"
        }

        container.addView(nameInput)
        container.addView(breedInput)
        container.addView(ageInput)

        AlertDialog.Builder(this)
            .setTitle("Add another pet")
            .setView(container)
            .setNegativeButton("Cancel", null)
            .setPositiveButton("Add") { _, _ ->
                val name = nameInput.text.toString().trim()
                val breed = breedInput.text.toString().trim()
                val age = ageInput.text.toString().trim()

                if (name.isNotEmpty()) {
                    viewModel.addPet(
                        Pet(
                            name = name,
                            breed = breed.ifEmpty { "Unknown breed" },
                            age = age.ifEmpty { "Age not specified" },
                            image = "🐾"
                        )
                    )
                }
            }
            .show()
    }
}
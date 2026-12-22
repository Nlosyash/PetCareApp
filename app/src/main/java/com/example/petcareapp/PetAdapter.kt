package com.example.petcareapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PetAdapter(
    private val pets: List<Pet>
) : RecyclerView.Adapter<PetAdapter.PetViewHolder>() {

    class PetViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val image: TextView = itemView.findViewById(R.id.tvPetImage)
        val name: TextView = itemView.findViewById(R.id.tvPetName)
        val breed: TextView = itemView.findViewById(R.id.tvPetBreed)
        val age: TextView = itemView.findViewById(R.id.tvPetAge)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PetViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pet, parent, false)

        return PetViewHolder(view)
    }

    override fun onBindViewHolder(holder: PetViewHolder, position: Int) {
        val pet = pets[position]

        holder.image.text = pet.image
        holder.name.text = pet.name
        holder.breed.text = pet.breed
        holder.age.text = pet.age
    }

    override fun getItemCount(): Int = pets.size
}
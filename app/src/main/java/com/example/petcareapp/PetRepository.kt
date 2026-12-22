package com.example.petcareapp

class PetRepository {

    fun getPets(): List<Pet> {
        return listOf(
            Pet(
                name = "Max",
                breed = "Golden Retriever",
                age = "3 years old",
                image = "🐶"
            ),
            Pet(
                name = "Bella",
                breed = "British Shorthair",
                age = "2 years old",
                image = "🐱"
            )
        )
    }

    fun addPet(pet: Pet): List<Pet> {
        return getPets() + pet
    }
}
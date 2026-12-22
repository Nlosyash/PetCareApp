package com.example.petcareapp

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class PetViewModel : ViewModel() {

    private val repository = PetRepository()

    private val _pets = MutableStateFlow(repository.getPets())

    val pets: StateFlow<List<Pet>> = _pets.asStateFlow()

    fun addPet(pet: Pet) {
        _pets.value = _pets.value + pet
    }
}
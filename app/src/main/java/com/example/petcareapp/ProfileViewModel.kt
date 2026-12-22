package com.example.petcareapp

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ProfileViewModel : ViewModel() {

    private val repository = ProfileRepository()

    private val _menuItems =
        MutableStateFlow(repository.getProfileMenuItems())

    val menuItems: StateFlow<List<ProfileMenuItem>> =
        _menuItems.asStateFlow()
}
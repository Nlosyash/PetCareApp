package com.example.petcareapp

class ProfileRepository {

    fun getProfileMenuItems(): List<ProfileMenuItem> {
        return listOf(
            ProfileMenuItem("My pets", "🐾"),
            ProfileMenuItem("My favourites", "♡"),
            ProfileMenuItem("Add pet service", "+"),
            ProfileMenuItem("Invite friends", "♧"),
            ProfileMenuItem("Help", "?"),
            ProfileMenuItem("Settings", "⚙")
        )
    }
}
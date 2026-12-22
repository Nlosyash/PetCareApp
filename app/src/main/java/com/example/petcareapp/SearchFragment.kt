package com.example.petcareapp

import androidx.fragment.app.Fragment

class SearchFragment : Fragment() {

    override fun onCreateView(
        inflater: android.view.LayoutInflater,
        container: android.view.ViewGroup?,
        savedInstanceState: android.os.Bundle?
    ): android.view.View {
        return inflater.inflate(
            R.layout.fragment_search,
            container,
            false
        )
    }
}
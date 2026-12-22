
package com.example.petcareapp

import androidx.lifecycle.ViewModel

class SplashViewModel : ViewModel() {

    private var currentPage = 0

    fun getCurrentPage(): Int {
        return currentPage
    }

    fun setCurrentPage(position: Int) {
        currentPage = position
    }

    fun getNextPage(totalPages: Int): Int {
        return if (currentPage < totalPages - 1) {
            currentPage + 1
        } else {
            currentPage
        }
    }

    fun isLastPage(totalPages: Int): Boolean {
        return currentPage == totalPages - 1
    }
}

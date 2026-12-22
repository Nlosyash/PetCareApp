
package com.example.petcareapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2

class OnboardingActivity : AppCompatActivity() {

    private val splashViewModel: SplashViewModel by viewModels()

    private lateinit var viewPager: ViewPager2
    private lateinit var indicatorAdapter: IndicatorAdapter
    private lateinit var btnOnboarding: Button

    private val pages = listOf(
        OnboardingPage(
            title = "Welcome to Pet Care",
            description = "All types of services for your pet in one place, instantly searchable.",
            illustration = "",
            imageResId = R.drawable.onboarding_welcome
        ),
        OnboardingPage(
            title = "Proven experts",
            description = "We interview every specialist before they get to work.",
            illustration = "",
            imageResId = R.drawable.onboarding_experts
        ),
        OnboardingPage(
            title = "Reliable reviews",
            description = "A review can be left only by a user who used the service.",
            illustration = "",
            imageResId = R.drawable.onboarding_reviews
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_onboarding)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }

        viewPager = findViewById(R.id.viewPager)
        btnOnboarding = findViewById(R.id.btnOnboarding)

        val rvIndicators = findViewById<RecyclerView>(R.id.rvIndicators)
        val tvSignIn = findViewById<TextView>(R.id.tvOnboardingSignIn)

        viewPager.adapter = OnboardingAdapter(pages)

        indicatorAdapter = IndicatorAdapter(pages.size)

        rvIndicators.layoutManager = LinearLayoutManager(
            this,
            LinearLayoutManager.HORIZONTAL,
            false
        )
        rvIndicators.adapter = indicatorAdapter

        // Восстанавливаем текущую страницу из ViewModel
        viewPager.setCurrentItem(
            splashViewModel.getCurrentPage(),
            false
        )

        updateOnboardingButton()

        viewPager.registerOnPageChangeCallback(
            object : ViewPager2.OnPageChangeCallback() {
                override fun onPageSelected(position: Int) {
                    splashViewModel.setCurrentPage(position)
                    indicatorAdapter.updateSelectedPosition(position)
                    updateOnboardingButton()
                }
            }
        )

        btnOnboarding.setOnClickListener {
            if (!splashViewModel.isLastPage(pages.size)) {
                val nextPage = splashViewModel.getNextPage(pages.size)
                viewPager.currentItem = nextPage
            } else {
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }

        tvSignIn.setOnClickListener {
            startActivity(Intent(this, SignInActivity::class.java))
        }
    }

    private fun updateOnboardingButton() {
        btnOnboarding.text = if (splashViewModel.isLastPage(pages.size)) {
            "Get started"
        } else {
            "Next"
        }
    }
}

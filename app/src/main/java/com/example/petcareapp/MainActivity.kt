package com.example.petcareapp

import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Разрешаем интерфейсу занимать весь экран
        WindowCompat.setDecorFitsSystemWindows(window, false)

        // Делаем системные панели прозрачными
        window.statusBarColor = Color.TRANSPARENT
        window.navigationBarColor = Color.TRANSPARENT

        // Устанавливаем белые системные значки
        val controller = WindowInsetsControllerCompat(
            window,
            window.decorView
        )

        controller.isAppearanceLightStatusBars = false
        controller.isAppearanceLightNavigationBars = false

        // Загружаем Splash Screen
        setContentView(R.layout.activity_main)
    }
}

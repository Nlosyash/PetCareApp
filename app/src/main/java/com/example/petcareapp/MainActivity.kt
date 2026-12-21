package com.example.petcareapp

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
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

        // Загружаем Welcome Screen
        setContentView(R.layout.activity_main)

        // Переход на экран регистрации
        findViewById<Button>(R.id.btnRegister).setOnClickListener {
            startActivity(Intent(this, RegistrationActivity::class.java))
        }

        // Переход на экран входа
        findViewById<TextView>(R.id.tvSignIn).setOnClickListener {
            startActivity(Intent(this, SignInActivity::class.java))
        }
    }
}

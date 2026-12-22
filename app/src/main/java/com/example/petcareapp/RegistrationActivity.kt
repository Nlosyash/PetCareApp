package com.example.petcareapp

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RegistrationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registration)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }

        val etFullName = findViewById<EditText>(R.id.etFullName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)

        val cbRules = findViewById<CheckBox>(R.id.cbRules)
        val cbNewsletter = findViewById<CheckBox>(R.id.cbNewsletter)

        val btnSignUp = findViewById<Button>(R.id.btnSignUp)

        btnSignUp.setOnClickListener {

            val fullName = etFullName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()

            // Проверка имени
            if (fullName.isEmpty()) {
                etFullName.error = "Enter your full name"
                return@setOnClickListener
            }

            // Проверка Email
            if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.error = "Enter a valid email"
                return@setOnClickListener
            }

            // Проверка пароля
            if (password.length < 6) {
                etPassword.error = "Password must contain at least 6 characters"
                return@setOnClickListener
            }

            // Проверка согласия с правилами
            if (!cbRules.isChecked) {
                Toast.makeText(
                    this,
                    "You must agree with the rules",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            // Сохранение данных пользователя
            val sharedPreferences = getSharedPreferences(
                "PetCarePreferences",
                MODE_PRIVATE
            )

            sharedPreferences.edit()
                .putString("fullName", fullName)
                .putString("email", email)
                .putString("password", password)
                .putBoolean("newsletterEnabled", !cbNewsletter.isChecked)
                .apply()

            Toast.makeText(
                this,
                "Registration successful!",
                Toast.LENGTH_SHORT
            ).show()

            // Переход на экран входа
            val intent = Intent(this, SignInActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}

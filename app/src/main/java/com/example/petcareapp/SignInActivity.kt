
package com.example.petcareapp

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SignInActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)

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

        val etEmail = findViewById<EditText>(R.id.etLoginEmail)
        val etPassword = findViewById<EditText>(R.id.etLoginPassword)

        val btnSignIn = findViewById<Button>(R.id.btnSignIn)
        val tvRegistration = findViewById<TextView>(R.id.tvRegistration)
        val tvForgotPassword = findViewById<TextView>(R.id.tvForgotPassword)

        // Авторизация
        btnSignIn.setOnClickListener {

            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()

            if (email.isEmpty() ||
                !Patterns.EMAIL_ADDRESS.matcher(email).matches()
            ) {
                etEmail.error = "Enter a valid email"
                return@setOnClickListener
            }

            if (password.isEmpty()) {
                etPassword.error = "Enter your password"
                return@setOnClickListener
            }

            val preferences = getSharedPreferences(
                "PetCarePreferences",
                MODE_PRIVATE
            )

            val savedEmail = preferences.getString("email", null)
            val savedPassword = preferences.getString("password", null)

            if (email == savedEmail && password == savedPassword) {
                Toast.makeText(
                    this,
                    "Welcome to Pet Care!",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                Toast.makeText(
                    this,
                    "Incorrect email or password",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        // Переход на регистрацию
        tvRegistration.setOnClickListener {
            startActivity(
                Intent(this, RegistrationActivity::class.java)
            )
        }

        // Восстановление пароля
        tvForgotPassword.setOnClickListener {

            val email = etEmail.text.toString().trim()

            val preferences = getSharedPreferences(
                "PetCarePreferences",
                MODE_PRIVATE
            )

            val savedEmail = preferences.getString("email", null)

            if (email.isEmpty() || email != savedEmail) {
                Toast.makeText(
                    this,
                    "Enter your registered email first",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val passwordInput = EditText(this)
            passwordInput.hint = "New password"

            val dialog = AlertDialog.Builder(this)
                .setTitle("Reset password")
                .setMessage("Enter your new password")
                .setView(passwordInput)
                .setPositiveButton("Save", null)
                .setNegativeButton("Cancel", null)
                .create()

            dialog.setOnShowListener {
                dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                    .setOnClickListener {

                        val newPassword = passwordInput.text.toString()

                        if (newPassword.length < 6) {
                            passwordInput.error =
                                "Minimum 6 characters"
                        } else {
                            preferences.edit()
                                .putString("password", newPassword)
                                .apply()

                            Toast.makeText(
                                this,
                                "Password successfully changed",
                                Toast.LENGTH_SHORT
                            ).show()

                            dialog.dismiss()
                        }
                    }
            }

            dialog.show()
        }
    }
}

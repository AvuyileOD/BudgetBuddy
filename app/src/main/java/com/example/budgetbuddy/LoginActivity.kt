package com.example.budgetbuddy

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var etUsername: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var tvBackToRegister: TextView
    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Initialize views
        etUsername = findViewById(R.id.etUsername)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        tvBackToRegister = findViewById(R.id.tvBackToRegister)

        // Initialize SharedPreferences
        sharedPreferences = getSharedPreferences("BudgetBuddyPrefs", Context.MODE_PRIVATE)

        // Set click listeners
        btnLogin.setOnClickListener {
            loginUser()
        }

        tvBackToRegister.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun loginUser() {
        val username = etUsername.text.toString().trim()
        val password = etPassword.text.toString().trim()

        // Validate input fields
        if (username.isEmpty()) {
            Toast.makeText(this, "Please enter your username", Toast.LENGTH_SHORT).show()
            return
        }

        if (password.isEmpty()) {
            Toast.makeText(this, "Please enter your password", Toast.LENGTH_SHORT).show()
            return
        }

        // Retrieve stored password
        val storedPassword = sharedPreferences.getString(username, null)

        // Check if user exists and password matches
        if (storedPassword == null) {
            Toast.makeText(this, "Username not found. Please register first.", Toast.LENGTH_SHORT).show()
            return
        }

        if (storedPassword == password) {
            Toast.makeText(this, "Login successful! Welcome back, $username", Toast.LENGTH_SHORT).show()

            // Navigate to MainActivity (dashboard)
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra("USERNAME", username)
            startActivity(intent)
            finish()
        } else {
            Toast.makeText(this, "Invalid password. Please try again.", Toast.LENGTH_SHORT).show()
            etPassword.text.clear()
        }
    }
}
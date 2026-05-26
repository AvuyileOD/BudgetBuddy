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

class RegisterActivity : AppCompatActivity() {

    private lateinit var etRegUsername: EditText
    private lateinit var etRegPassword: EditText
    private lateinit var etConfirmPassword: EditText
    private lateinit var btnRegister: Button
    private lateinit var tvBackToLogin: TextView
    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // Initialize views
        etRegUsername = findViewById(R.id.etRegUsername)
        etRegPassword = findViewById(R.id.etRegPassword)
        etConfirmPassword = findViewById(R.id.etConfirmPassword)
        btnRegister = findViewById(R.id.btnRegister)
        tvBackToLogin = findViewById(R.id.tvBackToLogin)

        // Initialize SharedPreferences
        sharedPreferences = getSharedPreferences("BudgetBuddyPrefs", Context.MODE_PRIVATE)

        // Set click listeners
        btnRegister.setOnClickListener {
            registerUser()
        }

        tvBackToLogin.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun registerUser() {
        val username = etRegUsername.text.toString().trim()
        val password = etRegPassword.text.toString().trim()
        val confirmPassword = etConfirmPassword.text.toString().trim()

        // Validate input fields
        if (username.isEmpty()) {
            Toast.makeText(this, "Please enter a username", Toast.LENGTH_SHORT).show()
            return
        }

        if (password.isEmpty()) {
            Toast.makeText(this, "Please enter a password", Toast.LENGTH_SHORT).show()
            return
        }

        if (confirmPassword.isEmpty()) {
            Toast.makeText(this, "Please confirm your password", Toast.LENGTH_SHORT).show()
            return
        }

        // Check if passwords match
        if (password != confirmPassword) {
            Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
            return
        }

        // Validate password strength
        if (!isPasswordValid(password)) {
            Toast.makeText(
                this,
                "Password must be 8 characters long, include a capital letter, a symbol and a number",
                Toast.LENGTH_LONG
            ).show()
            return
        }

        // Check if user already exists
        val existingUser = sharedPreferences.getString(username, null)
        if (existingUser != null) {
            Toast.makeText(this, "Username already exists. Please choose a different username.", Toast.LENGTH_SHORT).show()
            return
        }

        // Save user credentials
        val editor = sharedPreferences.edit()
        editor.putString(username, password)
        editor.apply()

        Toast.makeText(this, "Registration successful! Please login.", Toast.LENGTH_SHORT).show()

        // Navigate to login screen
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
        finish()
    }

    private fun isPasswordValid(password: String): Boolean {
        // Check minimum length
        if (password.length < 8) return false

        // Check for capital letter
        var hasCapital = false
        // Check for number
        var hasNumber = false
        // Check for symbol
        var hasSymbol = false

        for (char in password) {
            when {
                char.isUpperCase() -> hasCapital = true
                char.isDigit() -> hasNumber = true
                !char.isLetterOrDigit() -> hasSymbol = true
            }
        }

        return hasCapital && hasNumber && hasSymbol
    }
}
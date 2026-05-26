package com.example.budgetbuddy

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var btnLogin: Button
    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        btnLogin = findViewById(R.id.btnLogin)

        // Initialize SharedPreferences
        sharedPreferences = getSharedPreferences("BudgetBuddyPrefs", Context.MODE_PRIVATE)

        // Set click listener for login button
        btnLogin.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }

        // Check if user is already logged in (optional feature)
        checkLoggedInUser()
    }

    private fun checkLoggedInUser() {
        // This is a simple check - you can implement "Remember Me" functionality later
        val lastUser = sharedPreferences.getString("last_logged_in_user", null)
        if (lastUser != null) {
            Toast.makeText(this, "Welcome back! Please login to continue.", Toast.LENGTH_SHORT).show()
        }
    }
}
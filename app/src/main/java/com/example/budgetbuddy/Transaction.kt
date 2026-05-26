package com.example.budgetbuddy

// Data class to hold transaction information
data class Transaction(
    var id: String? = "",      // Unique identifier for each transaction
    var title: String? = "",   // Description of the transaction
    var amount: Double? = 0.0, // Amount of money
    var type: String? = ""
)
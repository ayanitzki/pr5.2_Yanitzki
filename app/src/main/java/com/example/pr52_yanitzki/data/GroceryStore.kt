package com.example.pr52_yanitzki.data

data class GroceryStore(
    val id: Int,
    val name: String,
    val description: String,
    val address: String,
    val workingHours: String,
    val averageCheck: String,
    val hasDelivery: Boolean,
    val phoneNumber: String
)
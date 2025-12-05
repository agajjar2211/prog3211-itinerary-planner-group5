package com.example.itineraryplanner.data

data class Trip(
    val id: Int = 0,
    val name: String,
    val destination: String,
    val startDate: String,
    val endDate: String,
    val budget: Int,
    val people: Int,
    val notes: String
)

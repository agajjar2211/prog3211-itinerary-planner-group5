package com.example.itineraryplanner.viewmodel

import android.app.Application
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import com.example.itineraryplanner.data.Trip
import com.example.itineraryplanner.data.TripsDatabaseHelper

class TripViewModel(application: Application) : AndroidViewModel(application) {

    private val dbHelper = TripsDatabaseHelper(application)

    // Login user name
    val currentUserName = mutableStateOf("")

    // Form state
    val name = mutableStateOf("")
    val destination = mutableStateOf("")
    val startDate = mutableStateOf("")
    val endDate = mutableStateOf("")
    val budget = mutableStateOf("")
    val people = mutableStateOf("")
    val notes = mutableStateOf("")

    // Trip list
    val trips = mutableStateListOf<Trip>()

    // For edit
    val selectedId = mutableStateOf<Int?>(null)

    init {
        loadTrips()
    }

    fun loadTrips() {
        trips.clear()
        trips.addAll(dbHelper.getAllTrips())
    }

    fun setUserName(user: String) {
        currentUserName.value = user
    }

    fun saveTrip() {
        val budgetValue = budget.value.toIntOrNull() ?: 0
        val peopleValue = people.value.toIntOrNull() ?: 1

        if (name.value.isBlank() || destination.value.isBlank()) {
            // Simple validation; you can add Snackbar in UI
            return
        }

        if (selectedId.value == null) {
            dbHelper.insertTrip(
                name = name.value,
                destination = destination.value,
                startDate = startDate.value,
                endDate = endDate.value,
                budget = budgetValue,
                people = peopleValue,
                notes = notes.value
            )
        } else {
            dbHelper.updateTrip(
                id = selectedId.value!!,
                name = name.value,
                destination = destination.value,
                startDate = startDate.value,
                endDate = endDate.value,
                budget = budgetValue,
                people = peopleValue,
                notes = notes.value
            )
        }

        clearForm()
        selectedId.value = null
        loadTrips()
    }

    fun onTripSelected(trip: Trip) {
        selectedId.value = trip.id
        name.value = trip.name
        destination.value = trip.destination
        startDate.value = trip.startDate
        endDate.value = trip.endDate
        budget.value = trip.budget.toString()
        people.value = trip.people.toString()
        notes.value = trip.notes
    }

    fun deleteTrip(id: Int) {
        dbHelper.deleteTrip(id)
        if (selectedId.value == id) {
            selectedId.value = null
            clearForm()
        }
        loadTrips()
    }

    fun clearForm() {
        name.value = ""
        destination.value = ""
        startDate.value = ""
        endDate.value = ""
        budget.value = ""
        people.value = ""
        notes.value = ""
    }
}

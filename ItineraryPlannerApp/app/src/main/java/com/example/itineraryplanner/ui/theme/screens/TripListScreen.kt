package com.example.itineraryplanner.ui.theme.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.itineraryplanner.R
import com.example.itineraryplanner.data.Trip
import com.example.itineraryplanner.viewmodel.TripViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TripListScreen(
    viewModel: TripViewModel,
    onBack: () -> Unit,
    onAddTrip: () -> Unit,
    onEditTrip: (Trip) -> Unit
) {
    val trips = viewModel.trips

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(id = R.string.trips_title)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = onAddTrip) {
                        Icon(Icons.Default.Add, contentDescription = "Add")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            items(trips) { trip ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onEditTrip(trip) }
                        .padding(16.dp)
                ) {
                    Text(text = trip.name, style = MaterialTheme.typography.titleMedium)
                    Text(text = "${trip.destination} • ${trip.startDate} - ${trip.endDate}")
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(text = "Budget: ${trip.budget}")
                        IconButton(onClick = { viewModel.deleteTrip(trip.id) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete")
                        }
                    }
                }
                Divider()
            }
        }
    }
}

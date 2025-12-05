package com.example.itineraryplanner.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.itineraryplanner.R
import com.example.itineraryplanner.viewmodel.TripViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: TripViewModel,
    onMyTrips: () -> Unit,
    onAddTrip: () -> Unit,
    onSettings: () -> Unit,
    onLogout: () -> Unit
) {
    val userName = viewModel.currentUserName.value

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(id = R.string.home_title)) }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = stringResource(id = R.string.home_welcome, userName.ifBlank { "Traveler" }),
                style = MaterialTheme.typography.titleMedium
            )

            Button(onClick = onMyTrips, modifier = Modifier.fillMaxWidth()) {
                Text(text = stringResource(id = R.string.drawer_my_trips))
            }

            Button(onClick = onAddTrip, modifier = Modifier.fillMaxWidth()) {
                Text(text = stringResource(id = R.string.drawer_add_trip))
            }

            Button(onClick = onSettings, modifier = Modifier.fillMaxWidth()) {
                Text(text = stringResource(id = R.string.drawer_settings))
            }

            Button(onClick = onLogout, modifier = Modifier.fillMaxWidth()) {
                Text(text = stringResource(id = R.string.drawer_logout))
            }
        }
    }
}

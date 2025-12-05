package com.example.itineraryplanner.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.itineraryplanner.R
import com.example.itineraryplanner.viewmodel.TripViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TripFormScreen(
    viewModel: TripViewModel,
    onBack: () -> Unit
) {
    val isEditing = viewModel.selectedId.value != null

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(
                            id = if (isEditing) R.string.trip_form_edit_title
                            else R.string.trip_form_add_title
                        )
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            OutlinedTextField(
                value = viewModel.name.value,
                onValueChange = { viewModel.name.value = it },
                label = { Text(stringResource(id = R.string.trip_name)) },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = viewModel.destination.value,
                onValueChange = { viewModel.destination.value = it },
                label = { Text(stringResource(id = R.string.trip_destination)) },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = viewModel.startDate.value,
                onValueChange = { viewModel.startDate.value = it },
                label = { Text(stringResource(id = R.string.trip_start_date)) },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = viewModel.endDate.value,
                onValueChange = { viewModel.endDate.value = it },
                label = { Text(stringResource(id = R.string.trip_end_date)) },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = viewModel.budget.value,
                onValueChange = { viewModel.budget.value = it },
                label = { Text(stringResource(id = R.string.trip_budget)) },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = viewModel.people.value,
                onValueChange = { viewModel.people.value = it },
                label = { Text(stringResource(id = R.string.trip_people)) },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = viewModel.notes.value,
                onValueChange = { viewModel.notes.value = it },
                label = { Text(stringResource(id = R.string.trip_notes)) },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = {
                    viewModel.saveTrip()
                    onBack()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = stringResource(id = R.string.save))
            }
        }
    }
}

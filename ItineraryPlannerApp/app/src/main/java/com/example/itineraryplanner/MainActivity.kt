package com.example.itineraryplanner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.itineraryplanner.navigation.AppNavGraph
import com.example.itineraryplanner.ui.theme.ItineraryPlannerTheme
import com.example.itineraryplanner.viewmodel.TripViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ItineraryPlannerTheme {
                val vm: TripViewModel = viewModel()
                val navController = rememberNavController()

                AppNavGraph(
                    navController = navController,
                    viewModel = vm
                )
            }
        }
    }
}

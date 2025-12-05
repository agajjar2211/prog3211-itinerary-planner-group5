package com.example.itineraryplanner.navigation



import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.itineraryplanner.ui.theme.screens.*
import com.example.itineraryplanner.viewmodel.TripViewModel

@Composable
fun AppNavGraph(
    navController: NavHostController,
    viewModel: TripViewModel
) {
    NavHost(
        navController = navController,
        startDestination = NavRoutes.SPLASH
    ) {
        composable(NavRoutes.SPLASH) {
            SplashScreen(
                onFinished = {
                    navController.navigate(NavRoutes.LOGIN) {
                        popUpTo(NavRoutes.SPLASH) { inclusive = true }
                    }
                }
            )
        }

        composable(NavRoutes.LOGIN) {
            LoginScreen(
                onLogin = { name ->
                    viewModel.setUserName(name)
                    navController.navigate(NavRoutes.HOME) {
                        popUpTo(NavRoutes.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        composable(NavRoutes.HOME) {
            HomeScreen(
                viewModel = viewModel,
                onMyTrips = { navController.navigate(NavRoutes.TRIPS) },
                onAddTrip = {
                    viewModel.clearForm()
                    navController.navigate(NavRoutes.FORM)
                },
                onSettings = { navController.navigate(NavRoutes.SETTINGS) },
                onLogout = {
                    navController.navigate(NavRoutes.LOGIN) {
                        popUpTo(NavRoutes.HOME) { inclusive = true }
                    }
                }
            )
        }

        composable(NavRoutes.TRIPS) {
            TripListScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onAddTrip = {
                    viewModel.clearForm()
                    navController.navigate(NavRoutes.FORM)
                },
                onEditTrip = { trip ->
                    viewModel.onTripSelected(trip)
                    navController.navigate(NavRoutes.FORM)
                }
            )
        }

        composable(NavRoutes.FORM) {
            TripFormScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(NavRoutes.SETTINGS) {
            SettingsScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}

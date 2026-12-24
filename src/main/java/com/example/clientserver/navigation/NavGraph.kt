package com.example.clientserver.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.clientserver.presentation.screens.home.HomeScreen
import com.example.clientserver.presentation.screens.splash.SplashScreen
import com.example.clientserver.presentation.screens.welcome.WelcomeScreen
import com.example.clientserver.utils.Constants.DETAILS_ARGUMENT_KEY

@Composable
fun NavGraph(
    navController: NavHostController
) {
    NavHost(
        startDestination = Screen.Splash.route,
        navController = navController
    ) {
        composable(route = Screen.Splash.route) {
            SplashScreen(navController)
        }
        composable(route = Screen.Welcome.route) {
            WelcomeScreen(navController)
        }
        composable(route = Screen.Home.route) {
            HomeScreen()
        }
        composable(route = Screen.Search.route) {

        }
        composable(
            route = Screen.Details.route,
            arguments = listOf(navArgument(DETAILS_ARGUMENT_KEY) {
                type = NavType.IntType
            })
        ) {

        }
    }
}
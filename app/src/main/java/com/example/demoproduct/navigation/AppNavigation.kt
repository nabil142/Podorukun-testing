package com.example.demoproduct.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.demoproduct.screens.DetailScreen
import com.example.demoproduct.screens.HomeScreen
import com.example.demoproduct.screens.ImageViewerScreen
import com.example.demoproduct.screens.LoginScreen
import com.example.demoproduct.screens.ProgressDetailScreen
import com.example.demoproduct.screens.SplashScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {

        // SPLASH
        composable("splash") {

            SplashScreen(navController)
        }

        // LOGIN
        composable("login") {

            LoginScreen(navController)
        }

        // HOME
        composable("home") {

            HomeScreen(navController)
        }

        // DETAIL PROPERTY
        composable("detail") {

            DetailScreen(navController)
        }

        // DETAIL PROGRESS
        composable(
            route = "progress/{title}"
        ) {

            ProgressDetailScreen(
                navController = navController,
                title = it.arguments?.getString("title")
            )
        }

        // IMAGE VIEWER
        composable(
            route = "viewer/{image}",

            arguments = listOf(
                navArgument("image") {
                    type = NavType.StringType
                }
            )
        ) {

            val decodedUrl = Uri.decode(
                it.arguments?.getString("image")
            )

            ImageViewerScreen(
                image = decodedUrl
            )
        }
    }
}
package com.example.nammavastra.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.nammavastra.screens.*
import com.example.nammavastra.screens.SellerDashboardScreen
import com.example.nammavastra.screens.UploadProductScreen
@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "role"
    ) {

        composable("role") {
            RoleSelectionScreen(navController)
        }

        composable("customer_register") {
            CustomerRegisterScreen(navController)
        }

        composable("seller_register") {
            SellerRegisterScreen(navController)
        }

        composable("home") {
            HomeScreen()
        }
        composable("seller_dashboard") {
            SellerDashboardScreen(navController)
        }
        composable("upload_product") {
            UploadProductScreen()
        }
    }
}
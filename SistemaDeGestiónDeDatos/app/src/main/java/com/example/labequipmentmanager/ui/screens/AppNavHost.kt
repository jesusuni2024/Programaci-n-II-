package com.example.labequipmentmanager.ui.screens

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "login") {
        composable("login") { LoginScreen(navController) }
        composable("register") { RegisterScreen(navController) }
        composable("admin") { AdminScreen(navController) }
        composable("student") { StudentScreen(navController) }
        composable("catalog") { EquipmentCatalogScreen(navController) }
        composable("student_loans") { StudentLoansScreen() }
        composable("admin_loans") { AdminLoansScreen(navController) }
        composable("report") { ReportScreen() }
    }
}

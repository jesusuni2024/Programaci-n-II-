package com.example.labequipmentmanager.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun AdminScreen(navController: NavController) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Panel de Administrador", style = MaterialTheme.typography.h5)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Aquí podrás gestionar equipos y préstamos. Usa el catálogo y panel de préstamos.")
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate("admin_loans") }) { Text("Ver préstamos") }
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { navController.navigate("report") }) { Text("Generar reporte") }
    }
}

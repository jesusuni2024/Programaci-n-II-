package com.example.labequipmentmanager.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.labequipmentmanager.viewmodel.AuthViewModel
import com.example.labequipmentmanager.viewmodel.AuthState

@Composable
fun RegisterScreen(navController: NavController, authViewModel: AuthViewModel = viewModel()) {
    val state by authViewModel.state.collectAsState()
    var email by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var role by remember { mutableStateOf("student") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(modifier = Modifier.height(40.dp))
        Text(text = "Registro", style = MaterialTheme.typography.h5)
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") })
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(value = username, onValueChange = { username = it }, label = { Text("Usuario") })
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(value = password, onValueChange = { password = it }, label = { Text("Contraseña") })
        Spacer(modifier = Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Rol:")
            Spacer(modifier = Modifier.width(8.dp))
            RadioButton(selected = role == "student", onClick = { role = "student" })
            Text("Estudiante")
            Spacer(modifier = Modifier.width(8.dp))
            RadioButton(selected = role == "admin", onClick = { role = "admin" })
            Text("Administrador")
        }

        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { authViewModel.register(email.trim(), password.trim(), username.trim(), role) }, modifier = Modifier.fillMaxWidth()) {
            Text("Registrar")
        }

        Spacer(modifier = Modifier.height(8.dp))
        TextButton(onClick = { navController.navigateUp() }) { Text("Volver") }

        when (state) {
            is AuthState.Loading -> CircularProgressIndicator()
            is AuthState.Error -> Text((state as AuthState.Error).message ?: "Error", color = MaterialTheme.colors.error)
            is AuthState.Success -> {
                LaunchedEffect(Unit) {
                    val role = (state as AuthState.Success).role
                    if (role == "admin") navController.navigate("admin") else navController.navigate("student")
                }
            }
            else -> {}
        }
    }
}

package com.example.labequipmentmanager.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.labequipmentmanager.repository.FirebaseRepository

@Composable
fun ReportScreen() {
    val repo = remember { FirebaseRepository() }
    var items by remember { mutableStateOf(listOf<Map<String, Any>>()) }
    var loading by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        loading = true
        items = repo.getTopRequestedEquipments()
        loading = false
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Equipos más solicitados", style = MaterialTheme.typography.h6)
        Spacer(modifier = Modifier.height(8.dp))
        if (loading) CircularProgressIndicator() else {
            LazyColumn {
                items(items) { it ->
                    Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(it["name"] as? String ?: "")
                            Text("Solicitudes: ${it["requestsCount"] ?: 0}")
                        }
                    }
                }
            }
        }
    }
}

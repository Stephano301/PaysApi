package com.sfcoders.paysapp.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.sfcoders.paysapp.model.Pays
import com.sfcoders.paysapp.viewmodel.PaysViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListePaysScreen(navController: NavController, viewModel: PaysViewModel) {
    val paysList by viewModel.paysList.collectAsState()
    val loading by viewModel.loading.collectAsState()
    val succes by viewModel.succes.collectAsState()
    var recherche by remember { mutableStateOf("") }

    val paysFiltres = paysList.filter {
        it.nom.contains(recherche, ignoreCase = true) ||
                it.capitale.contains(recherche, ignoreCase = true)
    }

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(succes) {
        succes?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearSucces()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pays", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1A237E),
                    titleContentColor = Color.White
                ),
                actions = {
                    IconButton(onClick = { navController.navigate("ajouter") }) {
                        Icon(Icons.Default.Add, contentDescription = "Ajouter",
                            tint = Color.White)
                    }
                }
            )
        },
        snackbarHost = {
            SnackbarHost(snackbarHostState) { data ->
                Snackbar(
                    containerColor = Color(0xFF2E7D32),
                    contentColor = Color.White,
                    action = {
                        TextButton(onClick = { data.dismiss() }) {
                            Text("OK", color = Color.White)
                        }
                    }
                ) { Text(data.visuals.message) }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            // Barre de recherche
            OutlinedTextField(
                value = recherche,
                onValueChange = { recherche = it },
                placeholder = { Text("Rechercher un pays...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                singleLine = true
            )

            if (loading) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = Color(0xFF1A237E))
                }
            } else {
                LazyColumn {
                    items(paysFiltres) { pays ->
                        PaysItem(
                            pays = pays,
                            onClick = { navController.navigate("detail/${pays.id}") }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PaysItem(pays: Pays, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 4.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Emoji drapeau placeholder
            Text(
                text = "🏳",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(end = 12.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(pays.nom, fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleMedium)
                Text(pays.capitale, style = MaterialTheme.typography.bodyMedium)
                Text("Population: ${"%,d".format(pays.population)}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray)
            }
            Text(
                pays.continent,
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFF1A237E),
                fontWeight = FontWeight.Bold
            )
        }
    }
}
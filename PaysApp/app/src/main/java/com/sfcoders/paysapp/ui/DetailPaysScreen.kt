package com.sfcoders.paysapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.sfcoders.paysapp.viewmodel.PaysViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailPaysScreen(
    navController: NavController,
    viewModel: PaysViewModel,
    paysId: Int
) {
    val paysList by viewModel.paysList.collectAsState()
    val pays = paysList.find { it.id == paysId }
    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Détail du Pays", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Retour",
                            tint = Color.White)
                    }
                },
                actions = {
                    IconButton(onClick = { navController.navigate("modifier/$paysId") }) {
                        Icon(Icons.Default.Edit, contentDescription = "Modifier",
                            tint = Color.White)
                    }
                    IconButton(onClick = { showDialog = true }) {
                        Icon(Icons.Default.Delete, contentDescription = "Supprimer",
                            tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1A237E),
                    titleContentColor = Color.White
                )
            )
        }
    ) { padding ->
        pays?.let {
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(16.dp))

                // Drapeau
                Text(text = "🏳", fontSize = 80.sp)

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = it.nom,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Infos
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        InfoItem(label = "Capitale", value = it.capitale)
                        Divider(modifier = Modifier.padding(vertical = 8.dp))
                        InfoItem(label = "Population",
                            value = "%,d".format(it.population))
                        Divider(modifier = Modifier.padding(vertical = 8.dp))
                        InfoItem(label = "Superficie",
                            value = "${it.superficie_km2} km²")
                        Divider(modifier = Modifier.padding(vertical = 8.dp))
                        InfoItem(label = "Continent", value = it.continent)
                    }
                }
            }
        }
    }

    // Dialog confirmation suppression
    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            icon = {
                Icon(Icons.Default.Delete, contentDescription = null,
                    tint = Color.Red, modifier = Modifier.size(48.dp))
            },
            title = { Text("Supprimer ce pays ?") },
            text = { Text("Êtes-vous sûr de vouloir supprimer ce pays ? Cette action est irréversible.") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.supprimerPays(paysId)
                    showDialog = false
                    navController.popBackStack()
                }) {
                    Text("SUPPRIMER", color = Color.Red, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("ANNULER")
                }
            }
        )
    }
}

@Composable
fun InfoItem(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, color = Color.Gray, style = MaterialTheme.typography.bodyMedium)
        Text(value, fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.bodyMedium)
    }
}
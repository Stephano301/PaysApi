package com.sfcoders.paysapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.sfcoders.paysapp.model.Pays
import com.sfcoders.paysapp.viewmodel.PaysViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModifierPaysScreen(
    navController: NavController,
    viewModel: PaysViewModel,
    paysId: Int
) {
    val paysList by viewModel.paysList.collectAsState()
    val pays = paysList.find { it.id == paysId }

    var nom by remember { mutableStateOf(pays?.nom ?: "") }
    var capitale by remember { mutableStateOf(pays?.capitale ?: "") }
    var population by remember { mutableStateOf(pays?.population?.toString() ?: "") }
    var superficie by remember { mutableStateOf(pays?.superficie_km2?.toString() ?: "") }
    var continentSelectionne by remember { mutableStateOf(pays?.continent ?: "") }
    var expanded by remember { mutableStateOf(false) }

    val continents = listOf("Afrique", "Amérique du Nord", "Amérique du Sud",
        "Asie", "Europe", "Océanie", "Antarctique")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Modifier le Pays", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Retour",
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
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = nom,
                onValueChange = { nom = it },
                label = { Text("Nom du pays *") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = capitale,
                onValueChange = { capitale = it },
                label = { Text("Capitale *") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = population,
                onValueChange = { population = it },
                label = { Text("Population *") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = superficie,
                onValueChange = { superficie = it },
                label = { Text("Superficie (km²) *") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = continentSelectionne,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Continent *") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
                    modifier = Modifier.fillMaxWidth().menuAnchor()
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    continents.forEach { continent ->
                        DropdownMenuItem(
                            text = { Text(continent) },
                            onClick = {
                                continentSelectionne = continent
                                expanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    viewModel.modifierPays(
                        paysId,
                        Pays(
                            id = paysId,
                            nom = nom,
                            capitale = capitale,
                            population = population.toLongOrNull() ?: 0,
                            superficie_km2 = superficie.toDoubleOrNull() ?: 0.0,
                            continent = continentSelectionne
                        )
                    ) { navController.popBackStack() }
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1A237E))
            ) {
                Text("METTRE À JOUR", fontWeight = FontWeight.Bold)
            }
        }
    }
}
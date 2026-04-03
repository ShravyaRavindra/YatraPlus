package com.yatraplus.app

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaceEntryScreen(navController: NavHostController) {

    var place by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Search a Place / City 🌍", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(24.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center
        ) {

            OutlinedTextField(
                value = place,
                onValueChange = {
                    place = it
                    error = ""
                },
                label = { Text("Enter City / Place") },
                modifier = Modifier.fillMaxWidth()
            )

            if (error.isNotBlank()) {
                Spacer(Modifier.height(8.dp))
                Text(error, color = Color.Red)
            }

            Spacer(Modifier.height(20.dp))

            Button(
                onClick = {
                    if (place.isBlank()) {
                        error = "Please enter a place name"
                        return@Button
                    }

                    isLoading = true
                    scope.launch {
                        try {
                            val response = GeoCoderService.instance.getCoordinates(place)
                            val result = response.results.firstOrNull()

                            if (result != null) {
                                val lat = result.lat
                                val lon = result.lon
                                navController.navigate("place_details/${lat}/${lon}/${place}")
                            } else {
                                error = "Place not found. Try another city."
                            }

                        } catch (e: Exception) {
                            error = "Error: ${e.message}"
                        }

                        isLoading = false
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp)
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        color = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                } else {
                    Text("Search", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

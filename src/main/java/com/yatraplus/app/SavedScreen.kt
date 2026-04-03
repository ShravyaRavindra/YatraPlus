package com.yatraplus.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SavedScreen(
    onBack: () -> Unit
) {
    // Correct mutable state
    var savedPlaces by remember { mutableStateOf<List<Destination>>(emptyList()) }

    // TEMP example data (remove later when real data is used)
    LaunchedEffect(Unit) {
        savedPlaces = listOf(
            Destination("Jog Falls", "Nature", "Beautiful waterfalls"),
            Destination("Gokarna", "Beach", "Beach + temple town")
        )
    }

    // Offline AI recommendation
    val userInterests = listOf("Nature", "Beach", "Temple")
    val recommended = remember(savedPlaces) {
        recommendDestinations(userInterests, savedPlaces.map { it.name })
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Saved Places") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            // Saved places section
            Text(
                text = "Your saved places",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            if (savedPlaces.isEmpty()) {
                Text("No saved places yet", color = Color.Gray)
            } else {
                savedPlaces.forEach { place ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(place.name, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            Text(place.category, fontSize = 14.sp, color = Color.Gray)
                            Text(place.description, fontSize = 14.sp)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Recommendations
            Text(
                text = "Recommended for you ✨",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            if (recommended.isEmpty()) {
                Text("No recommendations found", color = Color.Gray)
            } else {
                recommended.forEach { dest ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(dest.name, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            Text(dest.category, fontSize = 14.sp, color = Color.Gray)
                        }
                    }
                }
            }
        }
    }
}

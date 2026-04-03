package com.yatraplus.app

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaceDetailsScreen(
    navController: NavHostController,
    place: String,
    lat: Double,
    lon: Double
) {

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(place, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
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
                .padding(20.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                "Explore $place",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            // TEMPLE / WORSHIP PLACES
            Button(
                onClick = {
                    navController.navigate("temple_booking/$lat/$lon/$place")
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Temple / Worship Places 🛕") }

            // HOTELS NEARBY
            Button(
                onClick = {
                    navController.navigate("nearby_hotels/$lat/$lon/$place")
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Hotels Nearby 🏨") }

            // CABS (future)
            Button(
                onClick = { navController.navigate("cab/$lat/$lon/$place") },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Book a Cab 🚖") }


            // TOURIST SPOTS
            Button(
                onClick = {
                    navController.navigate("nearby_places/$lat/$lon/$place")
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Tourist Spots 📍") }

            // AI GUIDE


        }
    }
}

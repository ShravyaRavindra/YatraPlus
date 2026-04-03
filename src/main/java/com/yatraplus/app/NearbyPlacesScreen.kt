package com.yatraplus.app

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.rememberAsyncImagePainter
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NearbyPlacesScreen(
    navController: NavHostController,
    lat: Double,
    lon: Double,
    place: String
) {

    var places by remember { mutableStateOf<List<Feature>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf<String?>(null) }

    val scope = rememberCoroutineScope()

    // 🔥 Now using dynamic LAT & LON
    LaunchedEffect(lat, lon) {
        scope.launch {
            try {
                val response = GeoapifyService.instance.getNearbyPlaces(
                    categories = "tourism.attraction",
                    filter = "circle:$lon,$lat,5000",
                    bias = "proximity:$lon,$lat"
                )
                places = response.features
            } catch (e: Exception) {
                error = e.localizedMessage
            } finally {
                isLoading = false
            }
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Tourist Spots near $place 📍", fontWeight = FontWeight.Bold) },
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
                    containerColor = Color(0xFF1565C0),
                    titleContentColor = Color.White
                )
            )
        },
        containerColor = Color(0xFFF4F7FB)
    ) { innerPadding ->

        when {
            isLoading -> {
                Box(
                    modifier = Modifier
                        .padding(innerPadding)
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            error != null -> {
                Text(
                    text = "Error: ${error}",
                    modifier = Modifier.padding(24.dp),
                    color = Color.Red
                )
            }

            places.isEmpty() -> {
                Text(
                    text = "No places found near $place ❌",
                    modifier = Modifier.padding(24.dp)
                )
            }

            else -> {
                LazyColumn(
                    modifier = Modifier
                        .padding(innerPadding)
                        .padding(16.dp)
                ) {
                    items(places) { feature ->

                        val p = feature.properties

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            elevation = CardDefaults.cardElevation(6.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {

                                Image(
                                    painter = rememberAsyncImagePainter(
                                        "https://maps.geoapify.com/v1/staticmap?style=osm-carto&width=800&height=400&center=lonlat:${p.lon},${p.lat}&zoom=15&apiKey=${Config.GEOAPIFY_API_KEY}"
                                    ),
                                    contentDescription = p.name ?: "Place",
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(180.dp)
                                        .clip(RoundedCornerShape(12.dp)),
                                    contentScale = ContentScale.Crop
                                )

                                Spacer(Modifier.height(12.dp))

                                Text(
                                    p.name ?: "Unknown Place",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp,
                                    color = Color(0xFF0D47A1)
                                )

                                Text(
                                    p.formatted ?: "",
                                    fontSize = 14.sp,
                                    color = Color.DarkGray
                                )

                                Spacer(Modifier.height(6.dp))

                                Text(
                                    "${p.distance?.toInt() ?: 0} meters away",
                                    fontSize = 13.sp,
                                    color = Color.Gray
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

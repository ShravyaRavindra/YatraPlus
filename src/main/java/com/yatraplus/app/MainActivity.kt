package com.yatraplus.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.yatraplus.app.ui.theme.YatraPlusTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize Firebase
        AuthManager.initialize(this)

        setContent {
            YatraPlusTheme {
                AppContent()
            }
        }
    }
}

@Composable
fun AppContent() {
    var isLoggedIn by remember {
        mutableStateOf(AuthManager.getCurrentUser() != null)
    }

    if (isLoggedIn) {
        MainNavigation(onLogout = { isLoggedIn = false })
    } else {
        LoginScreen(onLoginSuccess = { isLoggedIn = true })
    }
}

@Composable
fun MainNavigation(onLogout: () -> Unit) {

    val navController = rememberNavController()

    Scaffold(
        bottomBar = { BottomNavigationBar(navController) }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {

            // Home Screen
            composable("home") {
                HomeScreen(navController, onLogout)
            }

            // Saved
            composable("saved") {
                SavedScreen(
                    onBack = { navController.popBackStack() }
                )
            }


            // Profile
            composable("profile") {
                ProfileScreen(onLogout)
            }

            // Place Entry
            composable("place_entry") {
                PlaceEntryScreen(navController)
            }

            // Place Details
            composable("place_details/{lat}/{lon}/{place}") { entry ->
                PlaceDetailsScreen(
                    navController,
                    entry.arguments?.getString("place")!!,
                    entry.arguments?.getString("lat")!!.toDouble(),
                    entry.arguments?.getString("lon")!!.toDouble()
                )
            }

            // Temples Nearby
            composable("temple_booking/{lat}/{lon}/{place}") { entry ->
                TempleBookingScreen(
                    navController,
                    entry.arguments?.getString("lat")!!.toDouble(),
                    entry.arguments?.getString("lon")!!.toDouble(),
                    entry.arguments?.getString("place")!!
                )
            }

            // Nearby Places
            composable("nearby_places/{lat}/{lon}/{place}") { entry ->
                NearbyPlacesScreen(
                    navController,
                    entry.arguments?.getString("lat")!!.toDouble(),
                    entry.arguments?.getString("lon")!!.toDouble(),
                    entry.arguments?.getString("place")!!
                )
            }

            // Nearby Hotels
            composable("nearby_hotels/{lat}/{lon}/{place}") { entry ->
                NearbyHotelsScreen(
                    navController,
                    entry.arguments?.getString("lat")!!.toDouble(),
                    entry.arguments?.getString("lon")!!.toDouble(),
                    entry.arguments?.getString("place")!!
                )
            }

            // Cab Booking
            composable("cab/{lat}/{lon}/{place}") { entry ->
                CabBookingScreen(
                    navController,
                    entry.arguments?.getString("lat")!!.toDouble(),
                    entry.arguments?.getString("lon")!!.toDouble(),
                    entry.arguments?.getString("place")!!
                )
            }
        }
    }
}

@Composable
fun BottomNavigationBar(navController: NavHostController) {
    NavigationBar {

        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("home") },
            label = { Text("Home") },
            icon = { Icon(Icons.Filled.Home, contentDescription = "Home") }
        )

        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("saved") },
            label = { Text("Saved") },
            icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = "Saved") }
        )

        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("profile") },
            label = { Text("Profile") },
            icon = { Icon(Icons.Filled.Person, contentDescription = "Profile") }
        )
    }
}

@Composable
fun LoginScreen(onLoginSuccess: () -> Unit) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            "Login to YatraPlus",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = {
                AuthManager.login(email, password) { success, error ->
                    if (success) onLoginSuccess()
                    else message = error ?: "Login failed"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Login")
        }

        Spacer(Modifier.height(8.dp))

        Button(
            onClick = {
                AuthManager.signup(email, password) { success, error ->
                    if (success) onLoginSuccess()
                    else message = error ?: "Signup failed"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Sign Up")
        }

        if (message.isNotEmpty()) {
            Spacer(Modifier.height(16.dp))
            Text(
                message,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}

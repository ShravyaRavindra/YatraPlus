package com.yatraplus.app

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.firebase.auth.FirebaseAuth

@Composable
fun ProfileScreen(onLogout: () -> Unit) {
    val user = FirebaseAuth.getInstance().currentUser

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Profile", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))
        Text("Email: ${user?.email ?: "Unknown"}")
        Spacer(Modifier.height(16.dp))
        Button(onClick = {
            AuthManager.logout()
            onLogout()
        }, modifier = Modifier.fillMaxWidth()) {
            Text("Logout")
        }
    }
}

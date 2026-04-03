package com.yatraplus.app

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.yatraplus.app.ui.theme.PrimaryBlue
import com.yatraplus.app.ui.theme.SecondaryBlue
import com.yatraplus.app.ui.theme.TextDark

// IMPORT AI ENGINE
import com.yatraplus.app.recommendDestinations
import com.yatraplus.app.destinations


@Composable
fun HomeScreen(navController: NavController, onLogout: () -> Unit) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F9FE))
            .padding(20.dp)
    ) {

        // Top App Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { onLogout() }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back")
            }

            Text(
                text = "Welcome to",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryBlue,
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        Text(
            text = "YatraPlus ✨",
            fontSize = 32.sp,
            fontWeight = FontWeight.ExtraBold,
            color = SecondaryBlue,
            modifier = Modifier.padding(start = 16.dp, top = 2.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Your unified travel platform",
            fontSize = 16.sp,
            color = TextDark.copy(alpha = 0.7f),
            modifier = Modifier.padding(start = 16.dp)
        )

        Spacer(modifier = Modifier.height(25.dp))

        // Grid of travel options
        TravelOption("Temple / Worship Places", "🛕") {
            navController.navigate("place_entry")
        }




        // -----------------------------------------------------
        // ⭐ AI RECOMMENDATION SECTION (OFFLINE MODEL)
        // -----------------------------------------------------

        Spacer(modifier = Modifier.height(25.dp))

        // User preferences (you can later make this dynamic)
        val userInterest = listOf("Nature", "Temple", "Beach")
        val saved = listOf("Jog Falls", "Gokarna")

        val recommended = remember { recommendDestinations(userInterest, saved) }

        Text(
            text = "Recommended for you ✨",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = PrimaryBlue,
            modifier = Modifier.padding(start = 8.dp, bottom = 8.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White, RoundedCornerShape(12.dp))
                .padding(16.dp)
        ) {

            recommended.forEach { place ->
                Text(
                    text = "• ${place.name} (${place.category})",
                    fontSize = 16.sp,
                    color = TextDark,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }

            if (recommended.isEmpty()) {
                Text(
                    text = "No recommendations yet",
                    fontSize = 16.sp,
                    color = Color.Gray
                )
            }
        }
    }
}


@Composable
fun TravelOption(title: String, emoji: String, onClick: () -> Unit) {

    Button(
        onClick = onClick,
        shape = RoundedCornerShape(25.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
        contentPadding = PaddingValues(),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .height(60.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        listOf(PrimaryBlue, SecondaryBlue)
                    ),
                    shape = RoundedCornerShape(25.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "$title  $emoji",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

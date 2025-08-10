package com.example.travelbuddy.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.travelbuddy.model.Place
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState

@Composable
fun DetailsScreen(navController: NavController, place: Place) {
    val gradient = Brush.verticalGradient(
        listOf(Color(0xFF0F2027), Color(0xFF203A43), Color(0xFF2C5364))
    )
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
            .padding(16.dp)
            .verticalScroll(scrollState)  // <-- add scroll here
    ) {
        Image(
            painter = painterResource(id = place.imageRes),
            contentDescription = place.name,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .clip(RoundedCornerShape(16.dp))
        )
        val context = LocalContext.current

        Spacer(modifier = Modifier.height(16.dp))

        Text(place.name, fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Color(0xFFB8E0FF))
        Text(place.location, fontSize = 18.sp, color = Color(0xFF99CCFF))

        Spacer(modifier = Modifier.height(12.dp))

        Text(place.description, fontSize = 16.sp, color = Color.White.copy(alpha = 0.8f))

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                val geoUri = Uri.parse("geo:${place.latitude},${place.longitude}?q=${Uri.encode(place.name)}")
                val mapIntent = Intent(Intent.ACTION_VIEW, geoUri)
                mapIntent.setPackage("com.google.android.apps.maps") // Optional: open in Google Maps
                if (mapIntent.resolveActivity(context.packageManager) != null) {
                    context.startActivity(mapIntent)
                } else {
                    val genericMapIntent = Intent(Intent.ACTION_VIEW, geoUri)
                    context.startActivity(genericMapIntent)
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0x5500FFA3))
        ) {
            Text("View on Map", color = Color.White)
        }
    }
}


package com.example.fpp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.text.font.Weight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

@Composable
fun starter(navController: NavHostController) {
    val gradientColors = listOf(
        Color(0xFFC364D3),
        Color(0xFFA124B6),
        Color(0xFF812691),
        Color(0xFF391479),
        Color(0xFF0A001B)
    )

    val fontfam = FontFamily(
        Font(R.font.arvo_bold, FontWeight.Bold),
        Font(R.font.arvo_italic, FontWeight.Thin),
        Font(R.font.arvo_regular, FontWeight.Normal),
    )
    val introfam = FontFamily(
        Font(R.font.honk_regular, FontWeight.Medium)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GradientBG(true, gradientColors))
            .padding(horizontal = 16.dp), // Added side padding
        verticalArrangement = Arrangement.Center, // Changed to Center for landscape balance
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Rules",
            color = Color(0xFF050100),
            fontFamily = introfam,
            fontSize = 40.sp // Slightly smaller for landscape height
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Flip two cards of the same pair",
            fontFamily = fontfam,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = Color.White
        )

        Text(
            text = "Make sure and confirm the correct pair by \n double clicking the last card to match",
            fontFamily = fontfam,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            textAlign = TextAlign.Center,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Difficulty: Easy ★ 10min | Medium ★ ★ 5min | Hard ★ ★ ★ 3min",
            fontFamily = fontfam,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Color.LightGray,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Buttons Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center, // Centers the group of buttons
            verticalAlignment = Alignment.CenterVertically
        ) {
            // "Lets Go" Button
            Button(
                onClick = { navController.navigate("menu") },
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6E31D8)),
                modifier = Modifier
                    .height(50.dp) // Slightly shorter for landscape
                    .width(160.dp),
            ) {
                Text(
                    text = "Lets Go",
                    fontFamily = fontfam,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.width(20.dp)) // Reasonable gap between buttons

            // "Credits" Button (The visible one!)
            Button(
                onClick = { navController.navigate("creator") },
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF812691)),
                modifier = Modifier
                    .height(50.dp)
                    .width(160.dp),
            ) {
                Text(
                    text = "Credits",
                    fontFamily = fontfam,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}
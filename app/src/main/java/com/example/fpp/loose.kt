package com.example.fpp

import android.content.Context
import android.media.MediaPlayer
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun Perdi(navController: NavController) {
    val context = LocalContext.current
    var mediaPlayer by remember { mutableStateOf<MediaPlayer?>(null) }

    DisposableEffect(Unit) {
        mediaPlayer = MediaPlayer.create(context, R.raw.lose).apply {
            isLooping = true
            start()
        }

        onDispose {
            mediaPlayer?.stop()
            mediaPlayer?.release()
            mediaPlayer = null
        }
    }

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
        Font(R.font.arvo_regular, FontWeight.Normal)
    )
    val introfam = FontFamily(
        Font(R.font.honk_regular, FontWeight.Medium)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GradientBG(true, gradientColors)),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.paul),
            contentDescription = "Image",
            modifier = Modifier
                .padding(60.dp)
                .fillMaxWidth()
        )
    }

    Column(
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()
    ) {
        Text(
            text = "  YOU LOSE \uD83D\uDE1D\n",
            color = Color.White,
            fontSize = 40.sp,
            fontFamily = introfam,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(170.dp))
        Row {
            Spacer(modifier = Modifier.width(630.dp))
            Button(
                onClick = {
                    mediaPlayer?.stop()
                    mediaPlayer?.release()
                    mediaPlayer = null
                    navController.navigate("menu")
                },
                modifier = Modifier.size(width = 300.dp, height = 300.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                content = {
                    Image(
                        painter = painterResource(id = R.drawable.idol),
                        contentDescription = null
                    )
                    Text(text = "")
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PerdiPreview() {
    val navController = rememberNavController()
    Perdi(navController = navController)
}

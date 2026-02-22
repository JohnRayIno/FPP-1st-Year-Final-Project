package com.example.fpp

import MusicViewModel
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun creator(navController: NavController, musicViewModel: MusicViewModel = viewModel()){
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        musicViewModel.startMusic(context, R.raw.gengz)
    }

    val fontfam = FontFamily(
        Font(R.font.arvo_bold, FontWeight.Bold),
        Font(R.font.arvo_italic, FontWeight.Thin),
        Font(R.font.arvo_regular, FontWeight.Normal),
    )
    val introfam = FontFamily(
        Font(R.font.honk_regular, FontWeight.Medium)
    )

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFF5722))
    ) {
        Text(text = "CLE PROJECT",
            fontFamily = introfam,
            fontSize = 50.sp
            )
        Spacer(modifier = Modifier.height(10.dp))
        Text(text = "Jayson Libaton \uD83D\uDE0E\n",
            fontFamily = fontfam, fontWeight = FontWeight.Bold,
            fontSize = 17.sp)
        Text(text = "John Paul Eupalan \uD83E\uDD11\n",
            fontFamily = fontfam, fontWeight = FontWeight.Bold,
            fontSize = 17.sp)
        Text(text = "John Ray Inocencio \uD83E\uDDD0\n",
            fontFamily = fontfam, fontWeight = FontWeight.Bold,
            fontSize = 17.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCreds() {
    val navController = rememberNavController()
    creator(navController = navController)
}
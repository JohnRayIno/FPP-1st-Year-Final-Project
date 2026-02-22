package com.example.fpp

import Game
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.fpp.ui.theme.FPPTheme
import menu

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Enforce landscape orientation
        requestedOrientation = android.content.pm.ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE

        setContent {
            FPPTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FPP("")
                }
            }
        }
    }
}

@Composable
fun FPP(name: String, modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "starter") {
        composable("menu") {
            menu(navController = navController)
        }
        composable("game?timer={timer}") {
            val timer = it.arguments?.getString("timer") ?: ""
            Game(timer, navController = navController)
        }
        composable("result") {
            result(navController = navController)
        }
        composable("perdi") {
            Perdi(navController = navController)
        }
        composable("starter") {
            starter(navController = navController)
        }
        composable("creator"){
            creator(navController = navController)
        }
    }
}

fun GradientBG(
    isVerticalGradient: Boolean,
    colors: List<androidx.compose.ui.graphics.Color>
): Brush {
    val endOffset = if (isVerticalGradient) {
        Offset(0f, Float.POSITIVE_INFINITY)
    } else {
        Offset(Float.POSITIVE_INFINITY, 0f)
    }

    return Brush.linearGradient(
        colors = colors,
        start = Offset.Zero,
        end = endOffset
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    FPPTheme {
        FPP("")
    }
}

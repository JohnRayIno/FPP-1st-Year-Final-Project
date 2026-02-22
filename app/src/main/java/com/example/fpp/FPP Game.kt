import android.media.MediaPlayer
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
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
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.fpp.R
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun Game(timer: String, navController: NavController, musicViewModel: MusicViewModel = viewModel()) {
    val context = LocalContext.current

    // Start the music when the Game composable is first displayed
    LaunchedEffect(Unit) {
        musicViewModel.startMusic(context, R.raw.game)
    }

    // Define the list of pairs
    val pairs = mapOf(
        1 to 2, 2 to 1,
        3 to 4, 4 to 3,
        5 to 6, 6 to 5,
        7 to 8, 8 to 7,
        9 to 10, 10 to 9,
        11 to 12, 12 to 11,
        13 to 14, 14 to 13,
        15 to 16, 16 to 15,
        17 to 18, 18 to 17,
        19 to 20, 20 to 19,
        21 to 22, 22 to 21,
        23 to 24, 24 to 23,
        25 to 26, 26 to 25,
        27 to 28, 28 to 27,
        29 to 30, 30 to 29,
        31 to 32, 32 to 31,
        33 to 34, 34 to 33,
        35 to 36, 36 to 35
    )

    var cards by remember {
        mutableStateOf((1..36).toList().shuffled()) // Shuffle the list of numbers from 1 to 36
    }
    val flippedCards = remember {
        mutableStateOf<Set<Int>>(emptySet())
    }
    val matchedCards = remember {
        mutableStateOf<Set<Int>>(emptySet())
    }
    val score = remember {
        mutableStateOf(0)
    }
    var lastClickedCard by remember {
        mutableStateOf<Int?>(null)
    }
    var isChecking by remember {
        mutableStateOf(false)
    } // State to check if a pair is being processed

    val fontfam = FontFamily(
        Font(R.font.arvo_bold, FontWeight.Bold),
        Font(R.font.arvo_italic, FontWeight.Thin),
        Font(R.font.arvo_regular, FontWeight.Normal),
    )
    val introfam = FontFamily(
        Font(R.font.honk_regular, FontWeight.Medium)
    )

    var timerjob: Job? by remember {
        mutableStateOf(null)
    }
    var isActive by remember {
        mutableStateOf(false)
    }
    val coroutineScope = rememberCoroutineScope()
    var time by remember {
        mutableStateOf(timer.toInt() )
    }

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFB79AE9))
    ) {
        val hour = time / 3600
        val min = (time % 3600) / 60
        val sec = time % 60
        Row {
            Text(
                text = "%02d:%02d:%02d".format(hour, min, sec),
                fontSize = 40.sp,
                fontFamily = introfam
            )
            Spacer(modifier = Modifier.width(90.dp))
            Button(
                onClick = {
                    isActive = !isActive
                    if (isActive) {
                        timerjob?.cancel() // Cancel any existing job
                        timerjob = coroutineScope.launch {
                            while (time > 0) {
                                delay(1000)
                                time -= 1 // Decrement the time
                            }
                        }
                    } else {
                        timerjob?.cancel() // Cancel the job when button is clicked again to stop the timer
                    }

                },
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5A1EC2)),
                modifier = Modifier
                    .height(40.dp)
                    .width(130.dp),
            ) {
                Text(
                    text = if (isActive) "STOP" else "START",
                    fontFamily = fontfam,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        LazyVerticalGrid(columns = GridCells.Fixed(6)) {
            items(cards) { card ->
                Button(
                    onClick = {
                        // Prevent actions if currently checking a pair of cards
                        if (isChecking) return@Button

                        // If the same card is clicked again, reset it
                        if (lastClickedCard == card) {
                            flippedCards.value = flippedCards.value - card
                            lastClickedCard = null
                        } else {
                            // Flip the card
                            if (!flippedCards.value.contains(card) && !matchedCards.value.contains(card)) {
                                flippedCards.value = flippedCards.value + card
                                lastClickedCard = card
                                if (flippedCards.value.size == 2) {
                                    isChecking = true // Set checking state
                                    val (firstCard, secondCard) = flippedCards.value.toList()
                                    if (pairs[firstCard] == secondCard) {
                                        // Cards are matched
                                        matchedCards.value += firstCard
                                        matchedCards.value += secondCard
                                        score.value += 10 // Increase score
                                        flippedCards.value = emptySet() // Reset flipped cards
                                        isChecking = false // Reset checking state
                                    } else {
                                        // Cards are not matched, flip them back after a delay
                                        GlobalScope.launch {
                                            delay(1000) // Changed delay to 1000ms (1 second) for better UX
                                            flippedCards.value = flippedCards.value - firstCard
                                            flippedCards.value = flippedCards.value - secondCard
                                            isChecking = false // Reset checking state
                                        }
                                    }
                                }
                            }
                        }
                    },
                    enabled = isActive && time > 0,
                    modifier = Modifier
                        .padding(4.dp)
                        .size(52.dp, 42.dp)
                        .background(
                            when {
                                flippedCards.value.contains(card) -> Color.Green
                                matchedCards.value.contains(card) -> Color.Red
                                else -> Color.Transparent
                            }
                        ), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF31027C))
                ) {
                    if (flippedCards.value.contains(card) || matchedCards.value.contains(card)) {
                        Image(
                            painter = painterResource(id = getImageRaw(card)),
                            contentDescription = "Card $card",
                            modifier = Modifier.size(70.dp, 70.dp)
                        )
                    } else {
                        Image(
                            painter = painterResource(id = R.drawable.def),
                            contentDescription = "",
                            modifier = Modifier.size(100.dp, 100.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        if(matchedCards.value.size == cards.size){
            time = 0
            navController.navigate("result")
            musicViewModel.stopMusic()
        }
        else if(time == 0){
            navController.navigate("perdi")
            musicViewModel.stopMusic()
        }
    }
}

@Composable
fun getImageRaw(card: Int): Int {
    return when(card) {
        1 -> R.drawable.luffy
        2 -> R.drawable.luffy
        3 -> R.drawable.ace
        4 -> R.drawable.ace
        5 -> R.drawable.brook
        6 -> R.drawable.brook
        7 -> R.drawable.chopper
        8 -> R.drawable.chopper
        9 -> R.drawable.franky
        10 -> R.drawable.franky
        11 -> R.drawable.ice
        12 -> R.drawable.ice
        13 -> R.drawable.itsuki
        14 -> R.drawable.itsuki
        15 -> R.drawable.jimbie
        16 -> R.drawable.jimbie
        17 -> R.drawable.marin
        18 -> R.drawable.marin
        19 -> R.drawable.miku
        20 -> R.drawable.miku
        21 -> R.drawable.nami
        22 -> R.drawable.nami
        23 -> R.drawable.robin
        24 -> R.drawable.robin
        25 -> R.drawable.sabo
        26 -> R.drawable.sabo
        27 -> R.drawable.sanji
        28 -> R.drawable.sanji
        29 -> R.drawable.snake
        30 -> R.drawable.snake
        31 -> R.drawable.tf
        32 -> R.drawable.tf
        33 -> R.drawable.usopp
        34 -> R.drawable.usopp
        35 -> R.drawable.zoro
        36 -> R.drawable.zoro
        else -> R.drawable.def
    }
}

@Preview
@Composable
fun GamePreview() {
    // Create a mock NavController
    val navController = rememberNavController()
    Game(timer = "3600", navController = navController)
}

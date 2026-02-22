import android.graphics.Paint.Style
import android.media.MediaPlayer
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.fpp.GradientBG
import com.example.fpp.R



@Composable
fun menu(navController: NavController) {
    // Define your gradient colors
    val gradientColors = listOf(
        Color(0xFFC364D3),
        Color(0xFFA124B6),
        Color(0xFF812691),
        Color(0xFF391479),
        Color(0xFF0A001B)
    )

    //music
    val mContext = LocalContext.current
    val mPlayer = MediaPlayer.create(mContext, R.raw.audio)
    val musicGame = MediaPlayer.create(mContext, R.raw.game).apply {
        isLooping = true
        pause()
    }
    //music




    var isPlaying by remember{
        mutableStateOf(false)
    }

    val fontfam = FontFamily(
        Font(R.font.arvo_bold, FontWeight.Bold),
        Font(R.font.arvo_italic, FontWeight.Thin),
        Font(R.font.arvo_regular, FontWeight.Normal),
    )
    val introfam = FontFamily(
        Font(R.font.honk_regular, FontWeight.Medium)
    )

    var timer by remember {
        mutableStateOf(10)
    }

    // Apply gradient background
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GradientBG(true, gradientColors)),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = " Face Pair " +
                    "Puzzle",
            color = Color(0xFF050100),
            fontSize = 40.sp,
            fontFamily = introfam,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 16.dp)
        )

        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize()
        ) {
            Button(
                modifier = Modifier
                    .height(50.dp)
                    .width(140.dp),
                onClick = { navController.navigate("game?timer=$timer")
                          mPlayer.stop() },
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors( containerColor = Color(0xFFB79AE9))
            ) {
                Text(text = "Start",
                    color = Color.Black,
                    fontSize = 18.sp,
                    fontFamily = fontfam,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                modifier = Modifier
                    .height(50.dp)
                    .width(140.dp),
                onClick = {},
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors( containerColor = Color(0xFFB79AE9))
            ) {
                Text(text = "Difficulty",
                    color = Color.Black,
                    fontSize = 18.sp,
                    fontFamily = fontfam,
                    fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row {
                Button(onClick = { timer = 600 },
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors( containerColor = Color(0xFF6E31D8)),
                    modifier = Modifier
                        .height(80.dp)
                        .width(60.dp),
                    ) {
                    Text(text = "★")
                }
                Spacer(modifier = Modifier.width(10.dp))
                Button(onClick = { timer = 300 },
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors( containerColor = Color(0xFF4E09C7)),
                    modifier = Modifier
                        .height(80.dp)
                        .width(60.dp),
                    ) {
                    Text(text = "★★")
                }
                Spacer(modifier = Modifier.width(10.dp))
                Button(onClick = { timer = 180 },
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors( containerColor = Color(0xFF5A1EC2)),
                    modifier = Modifier
                        .height(80.dp)
                        .width(60.dp),
                    ) {
                    Text(text = "★★★")
                }
            }
//            Button(onClick = { navController.navigate("result")}) {
//                Text(text = "Result")
//            }
//            Button(onClick = { navController.navigate("perdi") }) {
//                Text(text = "Lose")
//            }
        }
    }


    Column (
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.End,
        modifier = Modifier.fillMaxSize()
    ){
        Row {
            Button(onClick = { navController.navigate("starter") },
                modifier = Modifier.size(width = 50.dp, height = 50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                ) {
                Text(text = "")
            }
            Spacer(modifier = Modifier.width(650.dp))
            IconButton(onClick = {
                if(isPlaying){mPlayer.pause()
                }else{
                    mPlayer.start()
                }
                isPlaying = !isPlaying
            }) {
                Icon(painter = painterResource(id = R.drawable.ic_play), contentDescription = "",Modifier.size(50.dp)
                )
            }
            Text(text = "1.2.11",
                color = Color.White,
                fontFamily = fontfam
            )
        }
    }
}

// Assume you have the GradientBG function as defined earlier in your code

@Preview(showBackground = true)
@Composable
fun PreviewMenu() {
    // For preview purpose
    val dummyNavController = rememberNavController()
    menu(navController = dummyNavController)
}
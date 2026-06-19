package app.flashcardquizapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.flashcardquizapp.ui.theme.FlashcardQuizAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            FlashcardQuizAppTheme {
                QuizScreen()
            }
        }
    }
}

@Composable
fun QuizScreen() {

    val questions = listOf(
        Pair("India is in Asia", true),
        Pair("Sun revolves around Earth", false),
        Pair("2 + 2 = 4", true)
    )

    var currentQuestion by remember { mutableStateOf(0) }
    var score by remember { mutableStateOf(0) }
    var showResult by remember { mutableStateOf(false) }

    if (showResult) {

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Quiz Finished!",
                fontSize = 30.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Your Score: $score / ${questions.size}",
                fontSize = 24.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(onClick = {
                currentQuestion = 0
                score = 0
                showResult = false
            }) {
                Text("Restart Quiz")
            }
        }

        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = questions[currentQuestion].first,
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(30.dp))

        Button(onClick = {

            if (questions[currentQuestion].second)
                score++

            if (currentQuestion < questions.size - 1)
                currentQuestion++
            else
                showResult = true

        }) {
            Text("True")
        }

        Spacer(modifier = Modifier.height(15.dp))

        Button(onClick = {

            if (!questions[currentQuestion].second)
                score++

            if (currentQuestion < questions.size - 1)
                currentQuestion++
            else
                showResult = true

        }) {
            Text("False")
        }
    }
}
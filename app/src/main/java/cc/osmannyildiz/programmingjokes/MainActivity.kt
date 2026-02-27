package cc.osmannyildiz.programmingjokes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import cc.osmannyildiz.programmingjokes.model.Flags
import cc.osmannyildiz.programmingjokes.model.Joke
import cc.osmannyildiz.programmingjokes.ui.theme.ProgrammingJokesTheme
import cc.osmannyildiz.programmingjokes.viewmodel.JokeViewModel
import kotlin.getValue
import cc.osmannyildiz.programmingjokes.view.JokeList
import cc.osmannyildiz.programmingjokes.view.ListScreen

class MainActivity : ComponentActivity() {
    private val viewModel by viewModels<JokeViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProgrammingJokesTheme {
                ListScreen(viewModel)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ProgrammingJokesTheme {
        JokeList(
            listOf(
                Joke(
                    error = false,
                    category = "Programming",
                    type = "single",
                    joke = "Two SQL tables sit at the bar. A query approaches and asks \"Can I join you?\"",
                    flags = Flags(
                        nsfw = false,
                        religious = false,
                        political = false,
                        racist = false,
                        sexist = false,
                        explicit = false
                    ),
                    id = 221,
                    safe = true,
                    lang = "en"
                ),
                Joke(
                    error = false,
                    category = "Programming",
                    type = "twopart",
                    setup = "How do you generate a random string?",
                    delivery = "Put a Windows user in front of Vim and tell them to exit.",
                    flags = Flags(
                        nsfw = false,
                        religious = false,
                        political = false,
                        racist = false,
                        sexist = false,
                        explicit = false
                    ),
                    id = 127,
                    safe = true,
                    lang = "en"
                )
            )
        )
    }
}
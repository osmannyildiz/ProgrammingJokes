package cc.osmannyildiz.programmingjokes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cc.osmannyildiz.programmingjokes.model.Flags
import cc.osmannyildiz.programmingjokes.model.Joke
import cc.osmannyildiz.programmingjokes.ui.theme.ProgrammingJokesTheme
import cc.osmannyildiz.programmingjokes.viewmodel.JokeViewModel
import kotlin.getValue

class MainActivity : ComponentActivity() {
    private val viewModel by viewModels<JokeViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProgrammingJokesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(Modifier.fillMaxSize().padding(innerPadding)) {
                        JokeList(viewModel.jokes)
                    }
                }
            }
        }

        viewModel.fetchJokes()
    }
}

@Composable
fun JokeList(jokes: List<Joke>) {
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(8.dp)) {
        itemsIndexed(jokes) { index, item ->
            JokeCard(item)
            if (index < jokes.lastIndex)
                Spacer(Modifier.padding(4.dp))
        }
    }
}

@Composable
fun JokeCard(joke: Joke) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            when (joke.type) {
                "single" -> {
                    Text(
                        text = "🤡 " + joke.joke!!,
                    )
                }
                "twopart" -> {
                    Text(
                        text = "🤔 " + joke.setup!!,
                    )
                    Spacer(Modifier.padding(4.dp))
                    Text(
                        text = "👉 " + joke.delivery!!,
                    )
                }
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
package cc.osmannyildiz.programmingjokes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import dev.chrisbanes.haze.hazeEffect
import dev.chrisbanes.haze.hazeSource
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cc.osmannyildiz.programmingjokes.model.Flags
import cc.osmannyildiz.programmingjokes.model.Joke
import cc.osmannyildiz.programmingjokes.ui.theme.ProgrammingJokesTheme
import cc.osmannyildiz.programmingjokes.viewmodel.JokeViewModel
import kotlin.getValue
import androidx.core.graphics.toColorInt
import dev.chrisbanes.haze.materials.ExperimentalHazeMaterialsApi
import dev.chrisbanes.haze.materials.HazeMaterials
import dev.chrisbanes.haze.rememberHazeState

class MainActivity : ComponentActivity() {
    private val viewModel by viewModels<JokeViewModel>()

    @OptIn(ExperimentalMaterial3Api::class, ExperimentalHazeMaterialsApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProgrammingJokesTheme {
                val hazeState = rememberHazeState()

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopAppBar(
                            title = { Text("Programming Jokes") },
                            colors = TopAppBarDefaults.topAppBarColors(Color.Transparent),
                            modifier = Modifier.hazeEffect(state = hazeState, style = HazeMaterials.ultraThin())
                        )
                    }
                ) { innerPadding ->
                    Box(Modifier.fillMaxSize().hazeSource(state = hazeState)) {
                        JokeList(viewModel.jokes, innerPadding)
                    }
                }
            }
        }

        viewModel.fetchJokes()
    }
}

@Composable
fun JokeList(jokes: List<Joke>, extraContentPadding: PaddingValues = PaddingValues()) {
    val colors = arrayOf("#ffadad", "#ffd6a5", "#fdffb6", "#caffbf", "#9bf6ff", "#a0c4ff", "#bdb2ff", "#ffc6ff")

    if (jokes.isEmpty()) {
        Column(
            Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CircularProgressIndicator()
        }
    } else {
        LazyColumn(
            Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = 8.dp + extraContentPadding.calculateTopPadding(),
                bottom = 8.dp + extraContentPadding.calculateBottomPadding(),
                start = 8.dp + extraContentPadding.calculateStartPadding(LocalLayoutDirection.current),
                end = 8.dp + extraContentPadding.calculateEndPadding(LocalLayoutDirection.current)
            )
        ) {
            itemsIndexed(jokes) { index, item ->
                JokeCard(item, Color(colors[index % colors.size].toColorInt()))
                if (index < jokes.lastIndex)
                    Spacer(Modifier.padding(4.dp))
            }
        }
    }
}

@Composable
fun JokeCard(joke: Joke, color: Color = Color.Unspecified) {
    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = color)) {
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
package cc.osmannyildiz.programmingjokes.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.dp
import androidx.core.graphics.toColorInt
import cc.osmannyildiz.programmingjokes.model.Joke
import cc.osmannyildiz.programmingjokes.viewmodel.JokeViewModel
import dev.chrisbanes.haze.hazeEffect
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.materials.ExperimentalHazeMaterialsApi
import dev.chrisbanes.haze.materials.HazeMaterials
import dev.chrisbanes.haze.rememberHazeState

@OptIn(ExperimentalMaterial3Api::class, ExperimentalHazeMaterialsApi::class)
@Composable
fun ListScreen(viewModel: JokeViewModel) {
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
    Card(
        Modifier.fillMaxWidth().border(BorderStroke(1.dp, Color.LightGray), CardDefaults.shape),
        colors = CardDefaults.cardColors(containerColor = color)
    ) {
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
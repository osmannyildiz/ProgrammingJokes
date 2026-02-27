package cc.osmannyildiz.programmingjokes.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cc.osmannyildiz.programmingjokes.model.Joke
import cc.osmannyildiz.programmingjokes.service.ProgrammingJokesApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class JokeViewModel() : ViewModel() {
    private val BASE_URL = "https://raw.githubusercontent.com/atilsamancioglu/ProgrammingJokesJSON/refs/heads/main/"
    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(ProgrammingJokesApi::class.java)

    val jokes = mutableStateListOf<Joke>()

    init {
        fetchJokes()
    }

    fun fetchJokes() {
        viewModelScope.launch(Dispatchers.IO) {
            jokes.clear()
            jokes.addAll(retrofit.getJokes())
        }
    }
}
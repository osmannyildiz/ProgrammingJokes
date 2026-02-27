package cc.osmannyildiz.programmingjokes.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cc.osmannyildiz.programmingjokes.model.Joke
import cc.osmannyildiz.programmingjokes.service.ProgrammingJokesApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class JokeViewModel() : ViewModel() {
    private val service = ProgrammingJokesApi.create()

    private val _jokes = mutableStateListOf<Joke>()
    val jokes: List<Joke> get() = _jokes

    init {
        fetchJokes()
    }

    fun fetchJokes() {
        viewModelScope.launch(Dispatchers.IO) {
            _jokes.clear()
            _jokes.addAll(service.getJokes())
        }
    }
}
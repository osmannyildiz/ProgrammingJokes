package cc.osmannyildiz.programmingjokes.viewmodel

import android.app.Application
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import cc.osmannyildiz.programmingjokes.model.Joke
import cc.osmannyildiz.programmingjokes.service.ProgrammingJokesApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class JokeViewModel(application: Application) : AndroidViewModel(application) {
    private val BASE_URL = "https://raw.githubusercontent.com/atilsamancioglu/ProgrammingJokesJSON/refs/heads/main/"
    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(ProgrammingJokesApi::class.java)

    val jokes = mutableStateListOf<Joke>()

    fun fetchJokes() {
        viewModelScope.launch(Dispatchers.IO) {
            val response = retrofit.getJokes()

            withContext(Dispatchers.Main) {
                if (response.isSuccessful) {
                    response.body()?.let {
                        jokes.clear()
                        jokes.addAll(it)
                    }
                }
            }
        }
    }
}
package cc.osmannyildiz.programmingjokes.service

import cc.osmannyildiz.programmingjokes.model.Joke
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface ProgrammingJokesApi {
    @GET("jokes.json")
    suspend fun getJokes(): List<Joke>

    companion object {
        private const val BASE_URL =
            "https://raw.githubusercontent.com/atilsamancioglu/ProgrammingJokesJSON/refs/heads/main/"

        private val instance by lazy {
            Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(ProgrammingJokesApi::class.java)
        }

        fun create(): ProgrammingJokesApi = instance
    }
}
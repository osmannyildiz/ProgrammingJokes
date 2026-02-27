package cc.osmannyildiz.programmingjokes.service

import cc.osmannyildiz.programmingjokes.model.Joke
import retrofit2.Response
import retrofit2.http.GET

interface ProgrammingJokesApi {
    @GET("jokes.json")
    suspend fun getJokes(): Response<List<Joke>>
}
package apodaca.saul.mipokedex_compose_apodacasaul.model.data.retrofit

import apodaca.saul.mipokedex_compose_apodacasaul.model.data.dtos.PokemonListElementDTO
import apodaca.saul.mipokedex_compose_apodacasaul.model.domain.Pokemon
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService{
    @GET("pokemon/{id}")
    suspend fun getPokemon(@Path("id") pokemonNumber: Int): Response<Pokemon>

    @GET("pokemon")
    suspend fun getPokemons(): Response<List<PokemonListElementDTO>>
}

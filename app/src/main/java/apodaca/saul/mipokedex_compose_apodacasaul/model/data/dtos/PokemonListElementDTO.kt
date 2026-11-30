package apodaca.saul.mipokedex_compose_apodacasaul.model.data.dtos

import kotlinx.serialization.Serializable

@Serializable
data class PokemonListElementDTO(
    val name: String,
    val url: String
)
package com.example.pokemon


data class PokemonList(
    val name: String,
    val imageUrl: String,
    val url: String
)

data class PokemonResponse(
    val results: List<PokemonResult>
)

data class PokemonResult(
    val name: String,
    val url: String
)

data class PokemonSavedList(
    val name: String,
    val imageUrl: String,
    val url: String
)

data class PokemonDetailResponse(
    val imageUrl: String,
    val id: Int?,
    val name: String?,
    val height: Int?,
    val weight: Int?,
    val sprites: Sprites?,
    val types: List<TypeSlot>?,
    val abilities: List<AbilitySlot>?,
    val stats: List<StatSlot>?
)


data class Sprites(
    val front_default: String?
)

data class TypeSlot(
    val slot: Int,
    val type: Type
)

data class Type(
    val name: String
)

data class AbilitySlot(
    val ability: Ability,
    val is_hidden: Boolean
)

data class Ability(
    val name: String
)

data class StatSlot(
    val base_stat: Int,
    val stat: Stat
)

data class Stat(
    val name: String
)
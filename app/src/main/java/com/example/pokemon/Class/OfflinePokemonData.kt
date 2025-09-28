package com.example.pokemon.data

import com.example.pokemon.*

object OfflinePokemonData {

    fun getPokemonDetail(name: String): PokemonDetailResponse {
        return when (name.lowercase()) {

            "pikachu" -> PokemonDetailResponse(
                id = 25,
                name = "Pikachu",
                height = 4,
                weight = 60,
                sprites = Sprites("https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/25.png"),
                types = listOf(TypeSlot(1, Type("electric"))),
                abilities = listOf(
                    AbilitySlot(Ability("static"), false),
                    AbilitySlot(Ability("lightning-rod"), true)
                ),
                stats = listOf(
                    StatSlot(35, Stat("hp")),
                    StatSlot(55, Stat("attack")),
                    StatSlot(40, Stat("defense")),
                    StatSlot(90, Stat("speed"))
                ),
                imageUrl = ""
            )

            "charmander" -> PokemonDetailResponse(
                id = 4,
                name = "Charmander",
                height = 6,
                weight = 85,
                sprites = Sprites("https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/4.png"),
                types = listOf(TypeSlot(1, Type("fire"))),
                abilities = listOf(
                    AbilitySlot(Ability("blaze"), false),
                    AbilitySlot(Ability("solar-power"), true)
                ),
                stats = listOf(
                    StatSlot(39, Stat("hp")),
                    StatSlot(52, Stat("attack")),
                    StatSlot(43, Stat("defense")),
                    StatSlot(65, Stat("speed"))
                ),
                imageUrl = ""
            )

            "bulbasaur" -> PokemonDetailResponse(
                id = 1,
                name = "Bulbasaur",
                height = 7,
                weight = 69,
                sprites = Sprites("https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/1.png"),
                types = listOf(
                    TypeSlot(1, Type("grass")),
                    TypeSlot(2, Type("poison"))
                ),
                abilities = listOf(
                    AbilitySlot(Ability("overgrow"), false),
                    AbilitySlot(Ability("chlorophyll"), true)
                ),
                stats = listOf(
                    StatSlot(45, Stat("hp")),
                    StatSlot(49, Stat("attack")),
                    StatSlot(49, Stat("defense")),
                    StatSlot(45, Stat("speed"))
                ),
                imageUrl = ""
            )

            "squirtle" -> PokemonDetailResponse(
                id = 7,
                name = "Squirtle",
                height = 5,
                weight = 90,
                sprites = Sprites("https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/7.png"),
                types = listOf(TypeSlot(1, Type("water"))),
                abilities = listOf(
                    AbilitySlot(Ability("torrent"), false),
                    AbilitySlot(Ability("rain-dish"), true)
                ),
                stats = listOf(
                    StatSlot(44, Stat("hp")),
                    StatSlot(48, Stat("attack")),
                    StatSlot(65, Stat("defense")),
                    StatSlot(43, Stat("speed"))
                ),
                imageUrl = ""
            )

            "eevee" -> PokemonDetailResponse(
                id = 133,
                name = "Eevee",
                height = 3,
                weight = 65,
                sprites = Sprites("https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/133.png"),
                types = listOf(TypeSlot(1, Type("normal"))),
                abilities = listOf(
                    AbilitySlot(Ability("run-away"), false),
                    AbilitySlot(Ability("adaptability"), false),
                    AbilitySlot(Ability("anticipation"), true)
                ),
                stats = listOf(
                    StatSlot(55, Stat("hp")),
                    StatSlot(55, Stat("attack")),
                    StatSlot(50, Stat("defense")),
                    StatSlot(55, Stat("speed"))
                ),
                imageUrl = ""
            )

            "jigglypuff" -> PokemonDetailResponse(
                id = 39,
                name = "Jigglypuff",
                height = 5,
                weight = 55,
                sprites = Sprites("https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/39.png"),
                types = listOf(
                    TypeSlot(1, Type("normal")),
                    TypeSlot(2, Type("fairy"))
                ),
                abilities = listOf(
                    AbilitySlot(Ability("cute-charm"), false),
                    AbilitySlot(Ability("competitive"), false),
                    AbilitySlot(Ability("friend-guard"), true)
                ),
                stats = listOf(
                    StatSlot(115, Stat("hp")),
                    StatSlot(45, Stat("attack")),
                    StatSlot(20, Stat("defense")),
                    StatSlot(20, Stat("speed"))
                ),
                imageUrl = ""
            )

            "meowth" -> PokemonDetailResponse(
                id = 52,
                name = "Meowth",
                height = 4,
                weight = 42,
                sprites = Sprites("https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/52.png"),
                types = listOf(TypeSlot(1, Type("normal"))),
                abilities = listOf(
                    AbilitySlot(Ability("pickup"), false),
                    AbilitySlot(Ability("technician"), false),
                    AbilitySlot(Ability("unnerve"), true)
                ),
                stats = listOf(
                    StatSlot(40, Stat("hp")),
                    StatSlot(45, Stat("attack")),
                    StatSlot(35, Stat("defense")),
                    StatSlot(90, Stat("speed"))
                ),
                imageUrl = ""
            )

            "psyduck" -> PokemonDetailResponse(
                id = 54,
                name = "Psyduck",
                height = 8,
                weight = 196,
                sprites = Sprites("https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/54.png"),
                types = listOf(TypeSlot(1, Type("water"))),
                abilities = listOf(
                    AbilitySlot(Ability("damp"), false),
                    AbilitySlot(Ability("cloud-nine"), false),
                    AbilitySlot(Ability("swift-swim"), true)
                ),
                stats = listOf(
                    StatSlot(50, Stat("hp")),
                    StatSlot(52, Stat("attack")),
                    StatSlot(48, Stat("defense")),
                    StatSlot(55, Stat("speed"))
                ),
                imageUrl = ""
            )

            "snorlax" -> PokemonDetailResponse(
                id = 143,
                name = "Snorlax",
                height = 21,
                weight = 4600,
                sprites = Sprites("https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/143.png"),
                types = listOf(TypeSlot(1, Type("normal"))),
                abilities = listOf(
                    AbilitySlot(Ability("immunity"), false),
                    AbilitySlot(Ability("thick-fat"), false),
                    AbilitySlot(Ability("gluttony"), true)
                ),
                stats = listOf(
                    StatSlot(160, Stat("hp")),
                    StatSlot(110, Stat("attack")),
                    StatSlot(65, Stat("defense")),
                    StatSlot(30, Stat("speed"))
                ),
                imageUrl = ""
            )

            "gengar" -> PokemonDetailResponse(
                id = 94,
                name = "Gengar",
                height = 15,
                weight = 405,
                sprites = Sprites("https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/94.png"),
                types = listOf(
                    TypeSlot(1, Type("ghost")),
                    TypeSlot(2, Type("poison"))
                ),
                abilities = listOf(
                    AbilitySlot(Ability("cursed-body"), false)
                ),
                stats = listOf(
                    StatSlot(60, Stat("hp")),
                    StatSlot(65, Stat("attack")),
                    StatSlot(60, Stat("defense")),
                    StatSlot(110, Stat("speed"))
                ),
                imageUrl = ""
            )

            else -> PokemonDetailResponse(
                id = null,
                name = name,
                height = null,
                weight = null,
                sprites = Sprites(""),
                types = emptyList(),
                abilities = emptyList(),
                stats = emptyList(),
                imageUrl = ""
            )
        }
    }

    fun getPokemonList(): List<PokemonList> {
        return listOf(
            PokemonList(
                name = "Pikachu",
                imageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/25.png",
                url = "https://pokeapi.co/api/v2/pokemon/25/"
            ),
            PokemonList(
                name = "Charmander",
                imageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/4.png",
                url = "https://pokeapi.co/api/v2/pokemon/4/"
            ),
            PokemonList(
                name = "Bulbasaur",
                imageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/1.png",
                url = "https://pokeapi.co/api/v2/pokemon/1/"
            ),
            PokemonList(
                name = "Squirtle",
                imageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/7.png",
                url = "https://pokeapi.co/api/v2/pokemon/7/"
            ),
            PokemonList(
                name = "Eevee",
                imageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/133.png",
                url = "https://pokeapi.co/api/v2/pokemon/133/"
            ),
            PokemonList(
                name = "Jigglypuff",
                imageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/39.png",
                url = "https://pokeapi.co/api/v2/pokemon/39/"
            ),
            PokemonList(
                name = "Meowth",
                imageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/52.png",
                url = "https://pokeapi.co/api/v2/pokemon/52/"
            ),
            PokemonList(
                name = "Psyduck",
                imageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/54.png",
                url = "https://pokeapi.co/api/v2/pokemon/54/"
            ),
            PokemonList(
                name = "Snorlax",
                imageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/143.png",
                url = "https://pokeapi.co/api/v2/pokemon/143/"
            ),
            PokemonList(
                name = "Gengar",
                imageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/94.png",
                url = "https://pokeapi.co/api/v2/pokemon/94/"
            )
        )
    }

}

package com.example.myapplication.data
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
val PAGE_SIZE = 10
val PokemonSpeciesQueryStringPaging = $$"""
    query SearchBKM($keyword: String!, $offset: Int!) {
      pokemonspecies(where: {name: {_ilike: $keyword}}, limit: 10, offset: $offset) {
        id
        name
        capture_rate
        pokemoncolor {
          id
          name
        }
        pokemons {
          id
          name
          pokemonabilities {
            id
            ability {
              name
            }
          }
        }
      }
    }
""".trimIndent()

val PokemonSpeciesQueryString = $$"""
    query SearchBKM($keyword: String!) {
      pokemonspecies(where: {name: {_ilike: $keyword}}) {
        id
        name
        capture_rate
        pokemoncolor {
          id
          name
        }
        pokemons {
          id
          name
          pokemonabilities {
            id
            ability {
              name
            }
          }
        }
      }
    }
""".trimIndent()

@Serializable
data class PokemonSpeciesGraphQLRequest(
    val query: String,
    val variables: Map<String, String>
)
@Serializable
data class PokemonSpeciesGraphQlResponse(
    val data: Data? = null
)

@Serializable
data class Data(
    @SerialName("pokemonspecies")
    val pokemonSpecies: List<PokemonSpecie>? = null
)
@Serializable
data class PokemonSpecie(
    val id: Int,
    val name: String,
    @SerialName("capture_rate")
    val captureRate: Int,
    @SerialName("pokemoncolor")
    val pokemonColor: PokemonColor? = null,
    val pokemons: List<Pokemon>? = null
)
@Serializable
data class PokemonColor(
    val id: Int,
    val name: String
)
@Serializable
data class Pokemon(
    val id: Int,
    val name: String,
    @SerialName("pokemonabilities")
    val pokemonAbilities: List<PokemonAbility>? = null
)
@Serializable
data class PokemonAbility(
    val id: Int,
    val ability: Ability? = null
)
@Serializable
data class Ability(
    val name: String
)

fun generateFuzzyRequest(searchKey: String): PokemonSpeciesGraphQLRequest {
    return PokemonSpeciesGraphQLRequest(PokemonSpeciesQueryString, mapOf("keyword" to "%${searchKey}%"))
}

/***
 *{
 *   "data": {
 *     "pokemonspecies": [
 *       {
 *         "id": 25,
 *         "name": "pikachu",
 *         "capture_rate": 190,
 *         "pokemoncolor": {
 *           "id": 10,
 *           "name": "yellow"
 *         },
 *         "pokemons": [
 *           {
 *             "id": 25,
 *             "name": "pikachu",
 *             "pokemonabilities": [
 *               {
 *                 "id": 54,
 *                 "ability": {
 *                   "name": "static"
 *                 }
 *               },
 *               {
 *                 "id": 55,
 *                 "ability": {
 *                   "name": "lightning-rod"
 *                 }
 *               }
 *             ]
 *           },
 *           {
 *             "id": 10080,
 *             "name": "pikachu-rock-star",
 *             "pokemonabilities": [
 *               {
 *                 "id": 2511,
 *                 "ability": {
 *                   "name": "static"
 *                 }
 *               },
 *               {
 *                 "id": 2512,
 *                 "ability": {
 *                   "name": "lightning-rod"
 *                 }
 *               }
 *             ]
 *           },
 *           {
 *             "id": 10081,
 *             "name": "pikachu-belle",
 *             "pokemonabilities": [
 *               {
 *                 "id": 2513,
 *                 "ability": {
 *                   "name": "static"
 *                 }
 *               },
 *               {
 *                 "id": 2514,
 *                 "ability": {
 *                   "name": "lightning-rod"
 *                 }
 *               }
 *             ]
 *           },
 *           {
 *             "id": 10082,
 *             "name": "pikachu-pop-star",
 *             "pokemonabilities": [
 *               {
 *                 "id": 2515,
 *                 "ability": {
 *                   "name": "static"
 *                 }
 *               },
 *               {
 *                 "id": 2516,
 *                 "ability": {
 *                   "name": "lightning-rod"
 *                 }
 *               }
 *             ]
 *           },
 *           {
 *             "id": 10083,
 *             "name": "pikachu-phd",
 *             "pokemonabilities": [
 *               {
 *                 "id": 2517,
 *                 "ability": {
 *                   "name": "static"
 *                 }
 *               },
 *               {
 *                 "id": 2518,
 *                 "ability": {
 *                   "name": "lightning-rod"
 *                 }
 *               }
 *             ]
 *           },
 *           {
 *             "id": 10084,
 *             "name": "pikachu-libre",
 *             "pokemonabilities": [
 *               {
 *                 "id": 2519,
 *                 "ability": {
 *                   "name": "static"
 *                 }
 *               },
 *               {
 *                 "id": 2520,
 *                 "ability": {
 *                   "name": "lightning-rod"
 *                 }
 *               }
 *             ]
 *           },
 *           {
 *             "id": 10085,
 *             "name": "pikachu-cosplay",
 *             "pokemonabilities": [
 *               {
 *                 "id": 2521,
 *                 "ability": {
 *                   "name": "static"
 *                 }
 *               },
 *               {
 *                 "id": 2522,
 *                 "ability": {
 *                   "name": "lightning-rod"
 *                 }
 *               }
 *             ]
 *           },
 *           {
 *             "id": 10094,
 *             "name": "pikachu-original-cap",
 *             "pokemonabilities": [
 *               {
 *                 "id": 2537,
 *                 "ability": {
 *                   "name": "static"
 *                 }
 *               },
 *               {
 *                 "id": 2538,
 *                 "ability": {
 *                   "name": "lightning-rod"
 *                 }
 *               }
 *             ]
 *           },
 *           {
 *             "id": 10095,
 *             "name": "pikachu-hoenn-cap",
 *             "pokemonabilities": [
 *               {
 *                 "id": 2539,
 *                 "ability": {
 *                   "name": "static"
 *                 }
 *               },
 *               {
 *                 "id": 2540,
 *                 "ability": {
 *                   "name": "lightning-rod"
 *                 }
 *               }
 *             ]
 *           },
 *           {
 *             "id": 10096,
 *             "name": "pikachu-sinnoh-cap",
 *             "pokemonabilities": [
 *               {
 *                 "id": 2541,
 *                 "ability": {
 *                   "name": "static"
 *                 }
 *               },
 *               {
 *                 "id": 2542,
 *                 "ability": {
 *                   "name": "lightning-rod"
 *                 }
 *               }
 *             ]
 *           },
 *           {
 *             "id": 10097,
 *             "name": "pikachu-unova-cap",
 *             "pokemonabilities": [
 *               {
 *                 "id": 2543,
 *                 "ability": {
 *                   "name": "static"
 *                 }
 *               },
 *               {
 *                 "id": 2544,
 *                 "ability": {
 *                   "name": "lightning-rod"
 *                 }
 *               }
 *             ]
 *           },
 *           {
 *             "id": 10098,
 *             "name": "pikachu-kalos-cap",
 *             "pokemonabilities": [
 *               {
 *                 "id": 2545,
 *                 "ability": {
 *                   "name": "static"
 *                 }
 *               },
 *               {
 *                 "id": 2546,
 *                 "ability": {
 *                   "name": "lightning-rod"
 *                 }
 *               }
 *             ]
 *           },
 *           {
 *             "id": 10099,
 *             "name": "pikachu-alola-cap",
 *             "pokemonabilities": [
 *               {
 *                 "id": 2547,
 *                 "ability": {
 *                   "name": "static"
 *                 }
 *               },
 *               {
 *                 "id": 2548,
 *                 "ability": {
 *                   "name": "lightning-rod"
 *                 }
 *               }
 *             ]
 *           },
 *           {
 *             "id": 10148,
 *             "name": "pikachu-partner-cap",
 *             "pokemonabilities": [
 *               {
 *                 "id": 2630,
 *                 "ability": {
 *                   "name": "static"
 *                 }
 *               },
 *               {
 *                 "id": 2631,
 *                 "ability": {
 *                   "name": "lightning-rod"
 *                 }
 *               }
 *             ]
 *           },
 *           {
 *             "id": 10158,
 *             "name": "pikachu-starter",
 *             "pokemonabilities": [
 *               {
 *                 "id": 2648,
 *                 "ability": {
 *                   "name": "static"
 *                 }
 *               },
 *               {
 *                 "id": 2649,
 *                 "ability": {
 *                   "name": "lightning-rod"
 *                 }
 *               }
 *             ]
 *           },
 *           {
 *             "id": 10160,
 *             "name": "pikachu-world-cap",
 *             "pokemonabilities": [
 *               {
 *                 "id": 2653,
 *                 "ability": {
 *                   "name": "static"
 *                 }
 *               },
 *               {
 *                 "id": 2654,
 *                 "ability": {
 *                   "name": "lightning-rod"
 *                 }
 *               }
 *             ]
 *           },
 *           {
 *             "id": 10199,
 *             "name": "pikachu-gmax",
 *             "pokemonabilities": [
 *               {
 *                 "id": 2726,
 *                 "ability": {
 *                   "name": "static"
 *                 }
 *               },
 *               {
 *                 "id": 2727,
 *                 "ability": {
 *                   "name": "lightning-rod"
 *                 }
 *               }
 *             ]
 *           }
 *         ]
 *       },
 *       {
 *         "id": 731,
 *         "name": "pikipek",
 *         "capture_rate": 255,
 *         "pokemoncolor": {
 *           "id": 1,
 *           "name": "black"
 *         },
 *         "pokemons": [
 *           {
 *             "id": 731,
 *             "name": "pikipek",
 *             "pokemonabilities": [
 *               {
 *                 "id": 1786,
 *                 "ability": {
 *                   "name": "keen-eye"
 *                 }
 *               },
 *               {
 *                 "id": 1787,
 *                 "ability": {
 *                   "name": "skill-link"
 *                 }
 *               },
 *               {
 *                 "id": 1788,
 *                 "ability": {
 *                   "name": "pickup"
 *                 }
 *               }
 *             ]
 *           }
 *         ]
 *       }
 *     ]
 *   }
 * }
 */
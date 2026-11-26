package com.example.auzudex

import android.util.Base64
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.engine.android.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.client.request.forms.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope

// --- Modèles de réponse Spotify ---
@Serializable
data class SpotifyTokenResponse(
    @SerialName("access_token") val accessToken: String,
    @SerialName("token_type") val tokenType: String,
    @SerialName("expires_in") val expiresIn: Int
)

@Serializable
data class SpotifySearchResponse(
    val artists: SpotifyArtistsPaging? = null
)

@Serializable
data class SpotifyArtistsPaging(
    val items: List<SpotifyArtistItem> = emptyList()
)

@Serializable
data class SpotifyArtistItem(
    val id: String,
    val name: String,
    val genres: List<String> = emptyList(),
    val images: List<SpotifyImage> = emptyList(),
    val popularity: Int? = null,
    val followers: SpotifyFollowers? = null
)

@Serializable
data class SpotifyFollowers(
    val total: Int? = null
)

@Serializable
data class SpotifyImage(
    val url: String
)

// --- Service d'appel réseau ---
object SpotifyService {
    private const val CLIENT_ID = "0d5390dfbafa4e65b560d6bc7bc04daf"
    private const val CLIENT_SECRET = "cb6f217aaacc4b05b434a60b3a403f26"

    private var jetonEnCache: String? = null
    private var expirationJeton: Long = 0

    val client = HttpClient(Android) {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                isLenient = true
            })
        }
    }

    // Récupération automatique du token via le flux Client Credentials
    private suspend fun obtenirToken(): String {
        val maintenant = System.currentTimeMillis()
        if (jetonEnCache != null && maintenant < expirationJeton) {
            return jetonEnCache!!
        }

        val identifiants = "$CLIENT_ID:$CLIENT_SECRET"
        val basicAuth = Base64.encodeToString(identifiants.toByteArray(), Base64.NO_WRAP)

        val reponse: SpotifyTokenResponse = client.post("https://accounts.spotify.com/api/token") {
            header(HttpHeaders.Authorization, "Basic $basicAuth")
            contentType(ContentType.Application.FormUrlEncoded)
            setBody(
                FormDataContent(
                    Parameters.build {
                        append("grant_type", "client_credentials")
                    }
                )
            )
        }.body()

        jetonEnCache = reponse.accessToken
        expirationJeton = maintenant + (reponse.expiresIn - 60) * 1000L
        return reponse.accessToken
    }

    // Recherche d'artistes en direct sur Spotify
    suspend fun chercherArtistes(nom: String): List<Artiste> {
        if (nom.isBlank()) return emptyList()

        return try {
            val token = obtenirToken()
            val reponse: SpotifySearchResponse = client.get("https://api.spotify.com/v1/search") {
                header(HttpHeaders.Authorization, "Bearer $token")
                parameter("q", nom)
                parameter("type", "artist")
                parameter("limit", "10")
            }.body()

            val items = reponse.artists?.items ?: emptyList()

            coroutineScope {
                items.map { item ->
                    async {
                        val nomArtiste = item.name
                        
                        val itunesDeferred = async { fetchITunesGenre(nomArtiste) }
                        
                        val genreItunes = itunesDeferred.await()
                        val genreFinal = genreItunes ?: "Style musical inconnu"
                        
                        val descriptionFinale = "Artiste incontournable de la scène $genreFinal. Retrouve ses meilleurs morceaux et toute sa discographie directement sur Spotify."

                        Artiste(
                            id = item.id,
                            nom = nomArtiste,
                            photoUrl = item.images.firstOrNull()?.url ?: "",
                            genre = genreFinal,
                            description = descriptionFinale
                        )
                    }
                }.awaitAll()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }

    private suspend fun fetchITunesGenre(nom: String): String? {
        return try {
            val reponse = client.get("https://itunes.apple.com/search") {
                parameter("term", nom)
                parameter("entity", "musicArtist")
                parameter("limit", "1")
            }.body<JsonObject>()
            
            val results = reponse["results"]?.jsonArray
            results?.firstOrNull()?.jsonObject?.get("primaryGenreName")?.jsonPrimitive?.content
        } catch (e: Exception) {
            null
        }
    }
}

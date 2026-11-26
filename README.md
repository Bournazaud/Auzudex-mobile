# Auzudex

Application Android en **Kotlin** et **Jetpack Compose** permettant de constituer un Pokédex d'artistes via l'API Spotify et de gérer des festivals / soirées avec leur line-up.

## Fonctionnalités

- Recherche d'artistes en direct sur l'API Spotify (`SpotifyService`).
- Ajout et suppression d'artistes dans le Pokédex local (`Room`).
- Cartes artistes retournables au clic (`ArtisteCarte`) affichant les informations de l'artiste au verso.
- Ajout manuel de soirées / festivals (`EcranFestivals` et `EcranCreerFestival`) avec recherche Spotify pour composer le line-up.
- Affichage de la carte de l'artiste au clic sur un nom dans le line-up (`EcranDetailFestival`).

## Stack technique

- Kotlin, Jetpack Compose, Material 3, Navigation Compose
- Room (persistance locale)
- Ktor Client & Kotlinx Serialization (API Spotify)
- Coil (`AsyncImage`)

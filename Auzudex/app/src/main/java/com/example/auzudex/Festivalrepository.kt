package com.example.auzudex

import androidx.compose.runtime.mutableStateListOf

object FestivalRepository {
    // Liste unique observable par toute l'application
    val festivals = mutableStateListOf<Festival>().apply {
        addAll(listeFestivalsDemo)
    }

    fun ajouterFestival(festival: Festival) {
        festivals.add(0, festival) // Ajouté directement en tête
    }

    fun trouverParId(id: String?): Festival? {
        return festivals.find { it.id == id }
    }
}

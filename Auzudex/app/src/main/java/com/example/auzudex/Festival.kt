package com.example.auzudex

data class Festival(
    val id: String,
    val nom: String,
    val lieu: String,
    val date: String,
    val photoUrl: String,
    val description: String,
    val headliners: List<Artiste>,
    val prixEstime: String
)

val listeFestivalsDemo = listOf(
    Festival(
        id = "defqon1",
        nom = "Defqon.1 Festival",
        lieu = "Biddinghuizen, Pays-Bas",
        date = "25 - 28 Juin",
        photoUrl = "https://images.unsplash.com/photo-1514525253161-7a46d19cd819?w=800",
        description = "",
        headliners = emptyList(),
        prixEstime = "265 €"
    ),
    Festival(
        id = "thunderdome",
        nom = "Thunderdome",
        lieu = "Jaarbeurs Utrecht, Pays-Bas",
        date = "11 - 12 Décembre",
        photoUrl = "https://images.unsplash.com/photo-1470225620780-dba8ba36b745?w=800",
        description = "",
        headliners = emptyList(),
        prixEstime = "95 €"
    ),
    Festival(
        id = "decibel",
        nom = "Decibel Outdoor",
        lieu = "Beekse Bergen, Pays-Bas",
        date = "14 - 16 Août",
        photoUrl = "https://images.unsplash.com/photo-1516450360452-9312f5e86fc7?w=800",
        description = "",
        headliners = emptyList(),
        prixEstime = "215 €"
    ),
    Festival(
        id = "arena_toulouse",
        nom = "Soirée Rave @ Arena",
        lieu = "Toulouse, France",
        date = "À venir",
        photoUrl = "https://images.unsplash.com/photo-1508700115892-45ecd05ae2ad?w=800",
        description = "",
        headliners = emptyList(),
        prixEstime = "25 €"
    )
)

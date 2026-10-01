package com.example.auzudex

data class Festival(
    val id: String,
    val nom: String,
    val lieu: String,
    val date: String,
    val photoUrl: String,
    val description: String,
    val headliners: List<String>,
    val prixEstime: String
)

val listeFestivalsDemo = listOf(
    Festival(
        id = "defqon1",
        nom = "Defqon.1 Festival",
        lieu = "Biddinghuizen, Pays-Bas",
        date = "25 - 28 Juin",
        photoUrl = "https://images.unsplash.com/photo-1514525253161-7a46d19cd819?w=800",
        description = "Le sanctuaire mondial des Harder Styles. 4 jours de pure folie, le rassemblement de la Weekend Warriors Tribe, l'incontournable Endshow et le mythique POWER HOUR sur la Red Stage.",
        headliners = listOf("Sub Zero Project", "Rebelion", "Sefa", "D-Sturb", "Angerfist"),
        prixEstime = "265 € Weekend"
    ),
    Festival(
        id = "thunderdome",
        nom = "Thunderdome",
        lieu = "Jaarbeurs Utrecht, Pays-Bas",
        date = "11 - 12 Décembre",
        photoUrl = "https://images.unsplash.com/photo-1470225620780-dba8ba36b745?w=800",
        description = "La messe suprême du Hardcore et de la culture Gabber depuis 1992. BPMs destructeurs, ambiance sombre, Early, Uptempo et Mainstream sur plusieurs hangars colossaux.",
        headliners = listOf("Angerfist", "Mad Dog", "Partyraiser", "Dimitri K", "Miss K8"),
        prixEstime = "95 € Pass Nuit"
    ),
    Festival(
        id = "decibel",
        nom = "Decibel Outdoor",
        lieu = "Beekse Bergen, Pays-Bas",
        date = "14 - 16 Août",
        photoUrl = "https://images.unsplash.com/photo-1516450360452-9312f5e86fc7?w=800",
        description = "The Loudest City on Earth. Un cadre au bord du lac avec plus de 30 scènes représentant tout le spectre : Euphoric, Rawstyle, Hardcore, Uptempo, Terror et Frenchcore.",
        headliners = listOf("Warface", "Rooler", "Deadly Guns", "Paul Elstak", "Sickmode"),
        prixEstime = "215 € Weekend"
    ),
    Festival(
        id = "arena_toulouse",
        nom = "Soirée Rave @ Arena",
        lieu = "Toulouse, France",
        date = "Dates régulières",
        photoUrl = "https://images.unsplash.com/photo-1508700115892-45ecd05ae2ad?w=800",
        description = "Le temple des nuits électroniques et hard music du Sud-Ouest. Soundsystem L-Acoustics massif, light show immersif et programmation pointue accueillant les plus gros collectifs et pointures européennes.",
        headliners = listOf("Hysta", "Billx", "N-Vitral", "Radical Redemption"),
        prixEstime = "25 € Entrée"
    )
)
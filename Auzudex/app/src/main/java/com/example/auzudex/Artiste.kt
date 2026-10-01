package com.example.auzudex

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity (tableName = "artistes_auzudex")
data class Artiste(
    @PrimaryKey val id: String,
    val nom: String,
    val photoUrl: String,
    val genre: String,
    val description: String,
    val soireeVues: Int = 1
)
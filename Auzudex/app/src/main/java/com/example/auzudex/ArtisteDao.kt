package com.example.auzudex

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ArtisteDao {
    @Query("SELECT * FROM artistes_auzudex ORDER BY nom ASC")
    fun observerTousLesArtistes(): Flow<List<Artiste>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insererArtiste(artiste: Artiste)

    @Delete
    suspend fun supprimerArtiste(artiste: Artiste)
}

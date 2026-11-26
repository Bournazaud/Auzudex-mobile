package com.example.auzudex

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import kotlinx.coroutines.delay
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EcranCreerFestival(
    onFestivalCree: (Festival) -> Unit,
    onRetour: () -> Unit
) {
    var nom by remember { mutableStateOf("") }
    var lieu by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var prix by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    val lineUp = remember { mutableStateListOf<Artiste>() }

    var queryDJ by remember { mutableStateOf("") }
    var resultatsDJs by remember { mutableStateOf<List<Artiste>>(emptyList()) }
    var chargementSpotify by remember { mutableStateOf(false) }

    LaunchedEffect(queryDJ) {
        if (queryDJ.isNotBlank()) {
            chargementSpotify = true
            delay(350)
            resultatsDJs = SpotifyService.chercherArtistes(queryDJ)
            chargementSpotify = false
        } else {
            resultatsDJs = emptyList()
            chargementSpotify = false
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("CRÉER UNE SOIRÉE", fontWeight = FontWeight.Black, color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onRetour) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Retour", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF09090B))
            )
        },
        containerColor = Color(0xFF09090B)
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .imePadding()
                .padding(16.dp),
            contentPadding = PaddingValues(bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                OutlinedTextField(
                    value = nom,
                    onValueChange = { nom = it },
                    label = { Text("Nom de la soirée ou du festival") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = champsCouleurs(),
                    singleLine = true
                )
            }

            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = lieu,
                        onValueChange = { lieu = it },
                        label = { Text("Lieu / Ville") },
                        modifier = Modifier.weight(1f),
                        colors = champsCouleurs(),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = date,
                        onValueChange = { date = it },
                        label = { Text("Date") },
                        modifier = Modifier.weight(1f),
                        colors = champsCouleurs(),
                        singleLine = true
                    )
                }
            }

            item {
                OutlinedTextField(
                    value = prix,
                    onValueChange = { prix = it },
                    label = { Text("Prix estimé") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = champsCouleurs(),
                    singleLine = true
                )
            }

            item {
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Description") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = champsCouleurs(),
                    minLines = 2
                )
            }

            item {
                Spacer(modifier = Modifier.height(4.dp))
                Text("LINE-UP (${lineUp.size})", fontWeight = FontWeight.Bold, color = Color(0xFFFF6B00))
                Spacer(modifier = Modifier.height(4.dp))

                if (lineUp.isNotEmpty()) {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(lineUp, key = { it.id }) { artiste ->
                            Surface(
                                color = Color(0xFF1E1E24),
                                shape = RoundedCornerShape(20.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                ) {
                                    if (artiste.photoUrl.isNotBlank()) {
                                        AsyncImage(
                                            model = artiste.photoUrl,
                                            contentDescription = artiste.nom,
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier
                                                .size(22.dp)
                                                .clip(CircleShape)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                    }
                                    Text(artiste.nom, color = Color.White, fontWeight = FontWeight.Bold)
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Icon(
                                        Icons.Default.Close,
                                        contentDescription = "Supprimer",
                                        tint = Color.Gray,
                                        modifier = Modifier
                                            .size(16.dp)
                                            .clickable { lineUp.remove(artiste) }
                                    )
                                }
                            }
                        }
                    }
                } else {
                    Text(
                        "Cherche un artiste sur Spotify pour l'ajouter au line-up.",
                        color = Color.Gray,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            item {
                OutlinedTextField(
                    value = queryDJ,
                    onValueChange = { queryDJ = it },
                    placeholder = { Text("Chercher un artiste sur Spotify...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Color(0xFFFF6B00)) },
                    trailingIcon = {
                        if (queryDJ.isNotEmpty()) {
                            IconButton(onClick = { queryDJ = "" }) {
                                Icon(Icons.Default.Close, contentDescription = "Effacer", tint = Color.Gray)
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = champsCouleurs(),
                    singleLine = true
                )
            }

            if (chargementSpotify) {
                item {
                    Box(modifier = Modifier.fillMaxWidth().padding(8.dp), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = Color(0xFFFF6B00), modifier = Modifier.size(24.dp))
                    }
                }
            } else {
                items(resultatsDJs, key = { it.id }) { artiste ->
                    val dejaPresent = lineUp.any { it.id == artiste.id }
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = !dejaPresent) {
                                lineUp.add(artiste)
                                queryDJ = ""
                            },
                        color = Color(0xFF141417),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f)
                            ) {
                                if (artiste.photoUrl.isNotBlank()) {
                                    AsyncImage(
                                        model = artiste.photoUrl,
                                        contentDescription = artiste.nom,
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier
                                            .size(44.dp)
                                            .clip(CircleShape)
                                    )
                                    Spacer(modifier = Modifier.width(12.dp))
                                }
                                Column {
                                    Text(artiste.nom, color = Color.White, fontWeight = FontWeight.Bold)
                                    if (artiste.genre.isNotBlank()) {
                                        Text(artiste.genre, color = Color.Gray, style = MaterialTheme.typography.bodySmall)
                                    }
                                }
                            }
                            if (dejaPresent) {
                                Icon(Icons.Default.Check, contentDescription = "Ajouté", tint = Color(0xFF22C55E))
                            } else {
                                Icon(Icons.Default.Add, contentDescription = "Ajouter au line-up", tint = Color(0xFFFF6B00))
                            }
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = {
                        val photoFestival = lineUp.firstOrNull { it.photoUrl.isNotBlank() }?.photoUrl
                            ?: "https://images.unsplash.com/photo-1516450360452-9312f5e86fc7?w=800"
                        val nouveauFestival = Festival(
                            id = UUID.randomUUID().toString(),
                            nom = nom.trim().ifBlank { "Soirée" },
                            lieu = lieu.trim(),
                            date = date.trim(),
                            prixEstime = prix.trim().ifBlank { "N/C" },
                            description = description.trim(),
                            photoUrl = photoFestival,
                            headliners = lineUp.toList()
                        )
                        onFestivalCree(nouveauFestival)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6B00))
                ) {
                    Text("ENREGISTRER LA SOIRÉE", fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }
    }
}

@Composable
private fun champsCouleurs() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = Color(0xFFFF6B00),
    unfocusedBorderColor = Color(0xFF27272A),
    focusedTextColor = Color.White,
    unfocusedTextColor = Color.White,
    focusedContainerColor = Color(0xFF141417),
    unfocusedContainerColor = Color(0xFF141417)
)

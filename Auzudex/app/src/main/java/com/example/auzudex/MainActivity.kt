package com.example.auzudex

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AuzudexApp()
        }
    }
}

@Composable
fun AuzudexApp() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val database = remember { AppDatabase.getInstance(context) }
    val scope = rememberCoroutineScope()

    val pokedexArtistes by database.artisteDao().observerTousLesArtistes().collectAsState(initial = emptyList())

    MaterialTheme(
        colorScheme = darkColorScheme(
            background = Color(0xFF09090B),
            surface = Color(0xFF141417),
            primary = Color(0xFFFF6B00)
        )
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFF09090B)
        ) {
            NavHost(navController = navController, startDestination = "acceuil") {
                composable("acceuil") {
                    EcranAcceuil(
                        pokedexActuel = pokedexArtistes,
                        onNaviguerAuzudex = { navController.navigate("auzudex") },
                        onNaviguerInscription = { navController.navigate("inscription") },
                        onNaviguerFestivals = { navController.navigate("festivals") },
                        onNaviguerCreerFestival = { navController.navigate("creer_festival") },
                        onSelectionnerFestival = { festivalId: String ->
                            navController.navigate("festival_detail/$festivalId")
                        },
                        onAjouterAuPokedex = { artiste: Artiste ->
                            scope.launch {
                                database.artisteDao().insererArtiste(artiste)
                            }
                        }
                    )
                }

                composable("auzudex") {
                    EcranAuzudex(
                        artistes = pokedexArtistes,
                        onSupprimerArtiste = { artiste: Artiste ->
                            scope.launch {
                                database.artisteDao().supprimerArtiste(artiste)
                            }
                        },
                        onRetour = { navController.popBackStack() }
                    )
                }

                composable("inscription") {
                    EcranInscription(
                        onInscriptionReussie = { navController.popBackStack() },
                        onRetour = { navController.popBackStack() }
                    )
                }

                composable("festivals") {
                    EcranFestivals(
                        festivals = FestivalRepository.festivals,
                        onSelectionnerFestival = { festivalId: String ->
                            navController.navigate("festival_detail/$festivalId")
                        },
                        onNaviguerCreerFestival = { navController.navigate("creer_festival") },
                        onRetour = { navController.popBackStack() }
                    )
                }

                composable("creer_festival") {
                    EcranCreerFestival(
                        onFestivalCree = { nouveauFestival: Festival ->
                            FestivalRepository.ajouterFestival(nouveauFestival)
                            navController.popBackStack()
                        },
                        onRetour = { navController.popBackStack() }
                    )
                }

                composable("festival_detail/{festivalId}") { backStackEntry ->
                    val festivalId = backStackEntry.arguments?.getString("festivalId")
                    EcranDetailFestival(
                        festivalId = festivalId,
                        pokedexActuel = pokedexArtistes,
                        onAjouterAuPokedex = { artiste: Artiste ->
                            scope.launch {
                                database.artisteDao().insererArtiste(artiste)
                            }
                        },
                        onRetour = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}

@Composable
fun EcranAcceuil(
    pokedexActuel: List<Artiste>,
    onNaviguerAuzudex: () -> Unit,
    onNaviguerInscription: () -> Unit,
    onNaviguerFestivals: () -> Unit,
    onNaviguerCreerFestival: () -> Unit,
    onSelectionnerFestival: (String) -> Unit,
    onAjouterAuPokedex: (Artiste) -> Unit
) {
    var query by remember { mutableStateOf("") }
    var filtreSelectionne by remember { mutableStateOf("DJs") }

    var artistesSpotify by remember { mutableStateOf<List<Artiste>>(emptyList()) }
    var chargementSpotify by remember { mutableStateOf(false) }

    LaunchedEffect(query, filtreSelectionne) {
        if (filtreSelectionne == "DJs" && query.isNotBlank()) {
            chargementSpotify = true
            delay(400)
            artistesSpotify = SpotifyService.chercherArtistes(query)
            chargementSpotify = false
        } else {
            artistesSpotify = emptyList()
            chargementSpotify = false
        }
    }

    val festivalsDisponibles = FestivalRepository.festivals
    val soireesFiltrees = remember(query, festivalsDisponibles.size) {
        if (query.isBlank()) festivalsDisponibles.toList()
        else festivalsDisponibles.filter {
            it.nom.contains(query, ignoreCase = true) || it.lieu.contains(query, ignoreCase = true)
        }
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNaviguerCreerFestival,
                containerColor = Color(0xFFFF6B00),
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Créer une soirée")
            }
        },
        containerColor = Color.Transparent
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(paddingValues)
                .padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
            text = "⚡ AUZUDEX",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Black,
            color = Color(0xFFFF6B00)
        )
        Text(
            text = "CHOPE TA SOIRÉE, CRÉE TON POKÉDEX",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFFA1A1AA)
        )

        Spacer(modifier = Modifier.height(18.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Button(
                onClick = onNaviguerAuzudex,
                modifier = Modifier
                    .weight(1.2f)
                    .height(48.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6B00)),
                contentPadding = PaddingValues(horizontal = 8.dp)
            ) {
                Text(
                    text = "🎴 POKÉDEX (${pokedexActuel.size})",
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    style = MaterialTheme.typography.labelLarge
                )
            }

            OutlinedButton(
                onClick = onNaviguerInscription,
                modifier = Modifier
                    .weight(0.9f)
                    .height(48.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                contentPadding = PaddingValues(horizontal = 8.dp)
            ) {
                Text(
                    text = "S'INSCRIRE",
                    fontWeight = FontWeight.SemiBold,
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Chercher un DJ, une soirée...", color = Color(0xFF71717A)) },
            leadingIcon = {
                Icon(Icons.Default.Search, contentDescription = null, tint = Color(0xFFFF6B00))
            },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    Icon(
                        Icons.Default.Clear,
                        contentDescription = "Effacer",
                        tint = Color.Gray,
                        modifier = Modifier.clickable { query = "" }
                    )
                }
            },
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFFFF6B00),
                unfocusedBorderColor = Color(0xFF27272A),
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedContainerColor = Color(0xFF141417),
                unfocusedContainerColor = Color(0xFF141417)
            ),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = (filtreSelectionne == "DJs"),
                onClick = { filtreSelectionne = "DJs" },
                label = { Text("🎧 DJs") },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Color(0xFFFF6B00),
                    selectedLabelColor = Color.White
                )
            )
            FilterChip(
                selected = (filtreSelectionne == "Soirées"),
                onClick = { filtreSelectionne = "Soirées" },
                label = { Text("🎟️ Soirées") },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Color(0xFFFF6B00),
                    selectedLabelColor = Color.White
                )
            )

            Spacer(modifier = Modifier.weight(1f))

            TextButton(
                onClick = onNaviguerFestivals,
                contentPadding = PaddingValues(horizontal = 4.dp)
            ) {
                Text("Tout voir", color = Color(0xFFFF6B00), style = MaterialTheme.typography.labelMedium)
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        if (query.isNotBlank() || filtreSelectionne == "Soirées") {
            Text(
                text = if (filtreSelectionne == "DJs") "RÉSULTATS SPOTIFY EN DIRECT" else "ÉVÉNEMENTS",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = Color.Gray,
                modifier = Modifier.align(Alignment.Start)
            )
            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (filtreSelectionne == "DJs") {
                    if (chargementSpotify) {
                        item {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(32.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator(color = Color(0xFFFF6B00))
                            }
                        }
                    } else if (artistesSpotify.isEmpty()) {
                        item {
                            Text(
                                text = "Aucun DJ trouvé.",
                                color = Color.Gray,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    } else {
                        items(artistesSpotify) { artiste ->
                            val dejaCapture = pokedexActuel.any { it.id == artiste.id }
                            ElementResultat(
                                titre = artiste.nom,
                                sousTitre = artiste.genre,
                                onAction = { onAjouterAuPokedex(artiste) },
                                iconeBouton = if (dejaCapture) Icons.Default.Check else Icons.Default.Add,
                                iconeCouleur = if (dejaCapture) Color(0xFF22C55E) else Color(0xFFFF6B00)
                            )
                        }
                    }
                } else {
                    if (soireesFiltrees.isEmpty()) {
                        item {
                            Text(
                                text = "Aucun événement trouvé.",
                                color = Color.Gray,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    } else {
                        items(soireesFiltrees, key = { it.id }) { festival ->
                            ElementResultat(
                                titre = festival.nom,
                                sousTitre = "${festival.lieu} • ${festival.date}",
                                onAction = { onSelectionnerFestival(festival.id) },
                                iconeBouton = Icons.Default.Search,
                                iconeCouleur = Color(0xFFFF6B00)
                            )
                        }
                    }
                }
            }
        } else {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("🎧", style = MaterialTheme.typography.displayMedium)
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Tape le nom d'un DJ ou d'un festival",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFFA1A1AA)
                    )
                }
            }
        }
    }
    }
}

@Composable
fun ElementResultat(
    titre: String,
    sousTitre: String,
    onAction: () -> Unit,
    iconeBouton: androidx.compose.ui.graphics.vector.ImageVector,
    iconeCouleur: Color = Color(0xFFFF6B00)
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onAction() },
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF141417))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = titre,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = sousTitre,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }
            IconButton(onClick = onAction) {
                Icon(
                    imageVector = iconeBouton,
                    contentDescription = null,
                    tint = iconeCouleur
                )
            }
        }
    }
}

@Composable
fun EcranAuzudex(
    artistes: List<Artiste>,
    onSupprimerArtiste: (Artiste) -> Unit,
    onRetour: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "🎴 MON POKÉDEX (${artistes.size})",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Black,
                color = Color.White
            )
            TextButton(onClick = onRetour) {
                Text("RETOUR", color = Color(0xFFFF6B00), fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (artistes.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("🎴", style = MaterialTheme.typography.displayMedium)
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Ton Pokédex est encore vide !",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Cherche un artiste sur l'accueil et clique sur '+'",
                        color = Color.Gray,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(artistes, key = { it.id }) { artiste ->
                    ArtisteCarte(
                        artiste = artiste,
                        onSupprimer = { onSupprimerArtiste(artiste) }
                    )
                }
            }
        }
    }
}

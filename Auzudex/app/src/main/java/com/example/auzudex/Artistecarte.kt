package com.example.auzudex

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@Composable
fun ArtisteCarte(artiste: Artiste){
    var esttourne by remember { mutableStateOf(false) }

    val rotation by animateFloatAsState(
        targetValue = if (esttourne) 180f else 0f,
        animationSpec = tween(300),
        label = "Animation de la carte"
    )
    Card(
        modifier = Modifier
            .fillMaxWidth().height(280.dp).clickable{esttourne = !esttourne}.graphicsLayer{
                rotationY=rotation
                cameraDistance= 14f * density
            },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF141417))
    ){
        if (rotation <= 90f){
            Box(modifier = Modifier.fillMaxSize()){
                AsyncImage(
                    model = artiste.photoUrl,
                    contentDescription = artiste.nom,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.4f))
                )
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp)
                ) {
                    Text(
                        text = artiste.nom,
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White
                    )
                    Text(
                        text = artiste.nom.uppercase(),
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White
                    )
                    Text(
                        text = artiste.genre,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFFF6B00)
                    )
                }

            }
        }else{
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer { rotationY = 180f}
                    .padding(20.dp),
                contentAlignment = Alignment.Center
            ){
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = artiste.nom,
                        style = MaterialTheme.typography.titleLarge,
                        color = Color(0xFFFF6B00)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = artiste.genre,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF9D4EDD)
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = artiste.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFFE4E4E7)
                    )

                }
            }
        }
    }

}
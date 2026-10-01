package com.example.auzudex

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp

@Composable
fun EcranInscription(
    onInscriptionReussie: () -> Unit,
    onRetour: () -> Unit
) {
    var pseudo by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var motDePasse by remember { mutableStateOf("") }
    var motDePasseVisible by remember { mutableStateOf(false) }
    var messageErreur by remember { mutableStateOf("") }

    val formulaireValide = pseudo.isNotBlank() && email.contains("@") && motDePasse.length >= 6

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF09090B))
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // En-tête
        Text(
            text = "⚡ AUZUDEX",
            style = MaterialTheme.typography.displaySmall,
            fontWeight = FontWeight.Black,
            color = Color(0xFFFF6B00)
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "CRÉER UN COMPTE",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Text(
            text = "Rejoins le club et commence à capturer tes DJs préférés.",
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFFA1A1AA)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Champ Pseudo
        OutlinedTextField(
            value = pseudo,
            onValueChange = { pseudo = it; messageErreur = "" },
            label = { Text("Pseudo de teufeur") },
            leadingIcon = {
                Icon(Icons.Default.Person, contentDescription = null, tint = Color(0xFFFF6B00))
            },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFFFF6B00),
                unfocusedBorderColor = Color(0xFF27272A),
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            ),
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Champ Email
        OutlinedTextField(
            value = email,
            onValueChange = { email = it; messageErreur = "" },
            label = { Text("Adresse email") },
            leadingIcon = {
                Icon(Icons.Default.Email, contentDescription = null, tint = Color(0xFFFF6B00))
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFFFF6B00),
                unfocusedBorderColor = Color(0xFF27272A),
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            ),
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Champ Mot de passe
        OutlinedTextField(
            value = motDePasse,
            onValueChange = { motDePasse = it; messageErreur = "" },
            label = { Text("Mot de passe (6 car. min)") },
            leadingIcon = {
                Icon(Icons.Default.Lock, contentDescription = null, tint = Color(0xFFFF6B00))
            },
            trailingIcon = {
                IconButton(onClick = { motDePasseVisible = !motDePasseVisible }) {
                    Icon(
                        imageVector = if (motDePasseVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                        contentDescription = "Basculer la visibilité",
                        tint = Color.Gray
                    )
                }
            },
            visualTransformation = if (motDePasseVisible) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFFFF6B00),
                unfocusedBorderColor = Color(0xFF27272A),
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            ),
            shape = RoundedCornerShape(12.dp)
        )

        if (messageErreur.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = messageErreur,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Bouton de validation
        Button(
            onClick = {
                if (formulaireValide) {
                    onInscriptionReussie()
                } else {
                    messageErreur = "Vérifie tes champs (email valide, mdp ≥ 6 car.)"
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6B00))
        ) {
            Text("VALIDER L'INSCRIPTION", fontWeight = FontWeight.Bold, color = Color.White)
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Bouton retour
        TextButton(onClick = onRetour) {
            Text("Retour à l'accueil", color = Color(0xFFA1A1AA))
        }
    }
}
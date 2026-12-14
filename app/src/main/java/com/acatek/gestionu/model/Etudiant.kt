package com.acatek.gestionu.model

import java.io.Serializable

// Modèle représentant un étudiant
data class Etudiant(
    val matricule: String,
    val nom: String,
    val prenom: String,
    val filiere: String,
    val niveau: String,
    val email: String,
    val telephone: String
) : Serializable

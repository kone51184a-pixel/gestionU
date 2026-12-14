package com.acatek.gestionu.data

import com.acatek.gestionu.model.Etudiant

// Source de données en mémoire (maquette - pas de base de données)
object DataSource {

    // Liste d'exemple d'étudiants
    val etudiants = mutableListOf(
        Etudiant("ETU-1001", "Koné", "Ali", "Génie Informatique", "L3", "ali.kone@gestionu.ml", "+223 90 00 00 01"),
        Etudiant("ETU-1002", "Traoré", "Fatoumata", "Gestion", "L2", "f.traore@gestionu.ml", "+223 90 00 00 02"),
        Etudiant("ETU-1003", "Diarra", "Moussa", "Réseaux", "L3", "m.diarra@gestionu.ml", "+223 90 00 00 03"),
        Etudiant("ETU-1004", "Coulibaly", "Aminata", "Comptabilité", "L1", "a.coulibaly@gestionu.ml", "+223 90 00 00 04"),
        Etudiant("ETU-1005", "Keïta", "Ibrahim", "Génie Informatique", "L2", "i.keita@gestionu.ml", "+223 90 00 00 05"),
        Etudiant("ETU-1006", "Diallo", "Mariam", "Marketing", "L3", "m.diallo@gestionu.ml", "+223 90 00 00 06"),
        Etudiant("ETU-1007", "Touré", "Oumar", "Réseaux", "L1", "o.toure@gestionu.ml", "+223 90 00 00 07"),
        Etudiant("ETU-1008", "Sidibé", "Awa", "Gestion", "L2", "a.sidibe@gestionu.ml", "+223 90 00 00 08")
    )

    // Comptes pour la connexion / inscription (maquette en mémoire)
    data class Compte(val email: String, val motDePasse: String, val nom: String)

    val comptes = mutableListOf(
        Compte("admin@gestionu.ml", "1234", "Administrateur")
    )

    // Recherche simple sur nom, prénom, matricule ou filière
    fun rechercher(query: String): List<Etudiant> {
        if (query.isBlank()) return etudiants
        val q = query.trim().lowercase()
        return etudiants.filter {
            it.nom.lowercase().contains(q) ||
            it.prenom.lowercase().contains(q) ||
            it.matricule.lowercase().contains(q) ||
            it.filiere.lowercase().contains(q)
        }
    }
}

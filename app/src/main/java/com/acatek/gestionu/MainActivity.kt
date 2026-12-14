package com.acatek.gestionu

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.acatek.gestionu.databinding.ActivityMainBinding
import com.acatek.gestionu.ui.AccueilFragment
import com.acatek.gestionu.ui.ConnexionFragment
import com.acatek.gestionu.ui.InscriptionFragment
import com.acatek.gestionu.ui.RechercheFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Écran d'accueil au démarrage
        if (savedInstanceState == null) {
            ouvrir(AccueilFragment())
        }

        // Navigation par la barre du bas
        binding.bottomNav.setOnItemSelectedListener { item ->
            val fragment: Fragment = when (item.itemId) {
                R.id.nav_accueil -> AccueilFragment()
                R.id.nav_connexion -> ConnexionFragment()
                R.id.nav_inscription -> InscriptionFragment()
                R.id.nav_recherche -> RechercheFragment()
                else -> AccueilFragment()
            }
            ouvrir(fragment)
            true
        }
    }

    private fun ouvrir(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.container, fragment)
            .commit()
    }
}

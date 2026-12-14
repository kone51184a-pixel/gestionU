package com.acatek.gestionu

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.acatek.gestionu.databinding.ActivityDetailEtudiantBinding
import com.acatek.gestionu.model.Etudiant

class DetailEtudiantActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailEtudiantBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailEtudiantBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.topAppBar.setNavigationOnClickListener { finish() }

        val etudiant = intent.getSerializableExtra(EXTRA_ETUDIANT) as? Etudiant
        if (etudiant != null) {
            binding.txtNomPrenom.text = etudiant.nom + " " + etudiant.prenom
            binding.txtInitiales.text = (etudiant.nom.take(1) + etudiant.prenom.take(1)).uppercase()
            binding.valMatricule.text = etudiant.matricule
            binding.valFiliere.text = etudiant.filiere
            binding.valNiveau.text = etudiant.niveau
            binding.valEmail.text = etudiant.email
            binding.valTelephone.text = etudiant.telephone
        }
    }

    companion object {
        private const val EXTRA_ETUDIANT = "extra_etudiant"
        fun nouvelIntent(context: Context, etudiant: Etudiant): Intent {
            return Intent(context, DetailEtudiantActivity::class.java).apply {
                putExtra(EXTRA_ETUDIANT, etudiant)
            }
        }
    }
}

package com.acatek.gestionu.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.acatek.gestionu.data.DataSource
import com.acatek.gestionu.databinding.FragmentConnexionBinding

class ConnexionFragment : Fragment() {

    private var _binding: FragmentConnexionBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentConnexionBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnConnexion.setOnClickListener {
            val email = binding.editEmail.text?.toString()?.trim() ?: ""
            val mdp = binding.editMotDePasse.text?.toString()?.trim() ?: ""

            if (email.isEmpty() || mdp.isEmpty()) {
                Toast.makeText(requireContext(), "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val compte = DataSource.comptes.find { it.email == email && it.motDePasse == mdp }
            if (compte != null) {
                Toast.makeText(requireContext(), "Bienvenue " + compte.nom + " !", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(requireContext(), "Email ou mot de passe incorrect", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

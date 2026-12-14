package com.acatek.gestionu.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.acatek.gestionu.data.DataSource
import com.acatek.gestionu.databinding.FragmentInscriptionBinding

class InscriptionFragment : Fragment() {

    private var _binding: FragmentInscriptionBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentInscriptionBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnInscription.setOnClickListener {
            val nom = binding.editNom.text?.toString()?.trim() ?: ""
            val email = binding.editEmail.text?.toString()?.trim() ?: ""
            val mdp = binding.editMotDePasse.text?.toString()?.trim() ?: ""

            if (nom.isEmpty() || email.isEmpty() || mdp.isEmpty()) {
                Toast.makeText(requireContext(), "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (DataSource.comptes.any { it.email == email }) {
                Toast.makeText(requireContext(), "Cet email est déjà utilisé", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            DataSource.comptes.add(DataSource.Compte(email, mdp, nom))
            Toast.makeText(requireContext(), "Inscription réussie ! Vous pouvez vous connecter.", Toast.LENGTH_LONG).show()
            binding.editNom.text?.clear()
            binding.editEmail.text?.clear()
            binding.editMotDePasse.text?.clear()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

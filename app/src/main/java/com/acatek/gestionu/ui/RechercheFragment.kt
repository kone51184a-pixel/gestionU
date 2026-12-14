package com.acatek.gestionu.ui

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.acatek.gestionu.DetailEtudiantActivity
import com.acatek.gestionu.data.DataSource
import com.acatek.gestionu.databinding.FragmentRechercheBinding

class RechercheFragment : Fragment() {

    private var _binding: FragmentRechercheBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: EtudiantAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRechercheBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = EtudiantAdapter(DataSource.etudiants) { etudiant ->
            // Ouvrir l'écran détail
            val intent = DetailEtudiantActivity.nouvelIntent(requireContext(), etudiant)
            startActivity(intent)
        }
        binding.recyclerEtudiants.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerEtudiants.adapter = adapter

        binding.editRecherche.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, a: Int, b: Int, c: Int) {}
            override fun onTextChanged(s: CharSequence?, a: Int, b: Int, c: Int) {
                adapter.maj(DataSource.rechercher(s?.toString() ?: ""))
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

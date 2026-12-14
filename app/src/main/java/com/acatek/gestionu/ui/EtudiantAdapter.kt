package com.acatek.gestionu.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.acatek.gestionu.databinding.ItemEtudiantBinding
import com.acatek.gestionu.model.Etudiant

class EtudiantAdapter(
    private var items: List<Etudiant>,
    private val onClick: (Etudiant) -> Unit
) : RecyclerView.Adapter<EtudiantAdapter.VH>() {

    inner class VH(val b: ItemEtudiantBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemEtudiantBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val e = items[position]
        holder.b.txtNomPrenom.text = e.nom + " " + e.prenom
        holder.b.txtInfos.text = e.matricule + " · " + e.filiere + " · " + e.niveau
        holder.b.txtInitiales.text = (e.nom.take(1) + e.prenom.take(1)).uppercase()
        holder.b.root.setOnClickListener { onClick(e) }
    }

    override fun getItemCount(): Int = items.size

    fun maj(nouveaux: List<Etudiant>) {
        items = nouveaux
        notifyDataSetChanged()
    }
}

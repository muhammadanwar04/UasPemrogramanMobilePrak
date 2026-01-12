package com.example.wisataindonesia.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.wisataindonesia.databinding.ItemWisataBinding
import com.example.wisataindonesia.model.Wisata
import com.example.wisataindonesia.ui.DetailActivity

class WisataAdapter(private val listWisata: List<Wisata>) : RecyclerView.Adapter<WisataAdapter.WisataViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WisataViewHolder {
        val binding = ItemWisataBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return WisataViewHolder(binding)
    }

    override fun onBindViewHolder(holder: WisataViewHolder, position: Int) {
        holder.bind(listWisata[position])
    }

    override fun getItemCount(): Int = listWisata.size

    inner class WisataViewHolder(private val binding: ItemWisataBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(wisata: Wisata) {
            binding.ivWisata.setImageResource(wisata.image) // DIAKTIFKAN KEMBALI
            binding.tvNamaWisata.text = wisata.name
            binding.tvLokasiWisata.text = wisata.location

            itemView.setOnClickListener {
                val intent = Intent(itemView.context, DetailActivity::class.java)
                intent.putExtra(DetailActivity.EXTRA_WISATA, wisata)
                itemView.context.startActivity(intent)
            }
        }
    }
}

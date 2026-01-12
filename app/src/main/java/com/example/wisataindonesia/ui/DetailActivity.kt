package com.example.wisataindonesia.ui

import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.wisataindonesia.databinding.ActivityDetailBinding
import com.example.wisataindonesia.model.Wisata

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // PERBAIKAN: Cara yang lebih aman untuk mengambil data Parcelable
        val wisata: Wisata? = if (Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra(EXTRA_WISATA, Wisata::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra<Wisata>(EXTRA_WISATA)
        }

        if (wisata != null) {
            supportActionBar?.title = wisata.name
            binding.collapsingToolbar.title = wisata.name // Tetap set untuk saat collapsed
            binding.ivDetailWisata.setImageResource(wisata.image)
            binding.tvDetailLokasiWisata.text = wisata.location
            binding.tvDetailDeskripsiWisata.text = wisata.description
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }

    companion object {
        const val EXTRA_WISATA = "extra_wisata"
    }
}

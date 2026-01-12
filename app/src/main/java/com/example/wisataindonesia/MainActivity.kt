package com.example.wisataindonesia

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.wisataindonesia.adapter.WisataAdapter
import com.example.wisataindonesia.data.DataWisata
import com.example.wisataindonesia.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rvWisata.setHasFixedSize(true)
        binding.rvWisata.layoutManager = LinearLayoutManager(this)
        val adapter = WisataAdapter(DataWisata.listWisata)
        binding.rvWisata.adapter = adapter
    }
}

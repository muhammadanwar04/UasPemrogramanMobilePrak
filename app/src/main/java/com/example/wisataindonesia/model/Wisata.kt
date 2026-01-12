package com.example.wisataindonesia.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Wisata(
    val name: String,
    val location: String,
    val description: String,
    val image: Int
) : Parcelable

package com.example.bioskopapp

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Film(
    val judul: String,
    val hargaPerTiket: Int
) : Parcelable
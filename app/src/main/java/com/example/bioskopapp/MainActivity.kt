package com.example.bioskopapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.bioskopapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnFilm1.setOnClickListener { pilihFilm(Film("Avengers: Endgame", 50000)) }
        binding.btnFilm2.setOnClickListener { pilihFilm(Film("Spider-Man: No Way Home", 50000)) }
        binding.btnFilm3.setOnClickListener { pilihFilm(Film("The Batman", 50000)) }
    }

    private fun pilihFilm(film: Film) {
        val intent = Intent(this, ChooseSeatActivity::class.java)
        intent.putExtra("FILM_OBJ", film)
        startActivity(intent)
    }
}
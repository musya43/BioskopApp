package com.example.bioskopapp

import android.app.Activity
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.bioskopapp.databinding.ActivityPaymentBinding

class PaymentActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPaymentBinding
    private var jumlah = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPaymentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val filmObj = intent.getParcelableExtra<Film>("FILM_OBJ") ?: Film("Tidak diketahui", 50000)
        jumlah = intent.getIntExtra("JUMLAH", 1)
        val nama = intent.getStringExtra("NAMA") ?: ""

        binding.tvFilm.text = "Film: ${filmObj.judul}"
        binding.tvHarga.text = "Harga per Tiket: Rp ${filmObj.hargaPerTiket}"

        updateTotal(filmObj)

        binding.btnPlus.setOnClickListener {
            if (jumlah < 10) {
                jumlah++
                updateTotal(filmObj)
            }
        }

        binding.btnMinus.setOnClickListener {
            if (jumlah > 1) {
                jumlah--
                updateTotal(filmObj)
            }
        }

        binding.btnBayar.setOnClickListener {
            val total = jumlah * filmObj.hargaPerTiket

            val intent = Intent(this, ConfirmationActivity::class.java)
            intent.putExtra("FILM_OBJ", filmObj)
            intent.putExtra("JUMLAH", jumlah)
            intent.putExtra("TOTAL", total)
            intent.putExtra("NAMA", nama)

            startActivity(intent)
            setResult(Activity.RESULT_OK)
            finish()
        }

        binding.btnBatal.setOnClickListener {
            val returnIntent = Intent()
            returnIntent.putExtra("HASIL", "Pembayaran dibatalkan")
            setResult(Activity.RESULT_CANCELED, returnIntent)
            finish()
        }
    }

    private fun updateTotal(filmObj: Film) {
        val total = jumlah * filmObj.hargaPerTiket
        binding.tvJumlah.text = jumlah.toString()
        binding.tvTotalHarga.text = "Total Harga: Rp $total"
    }
}
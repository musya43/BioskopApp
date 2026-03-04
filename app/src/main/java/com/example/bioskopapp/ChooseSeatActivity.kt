package com.example.bioskopapp

import android.app.Activity
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import com.example.bioskopapp.databinding.ActivityChooseSeatBinding

class ChooseSeatActivity : AppCompatActivity() {

    private lateinit var binding: ActivityChooseSeatBinding

    private val paymentLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                finish()
            } else if (result.resultCode == Activity.RESULT_CANCELED) {
                val pesan = result.data?.getStringExtra("HASIL") ?: "Pembayaran dibatalkan"
                Toast.makeText(this, pesan, Toast.LENGTH_SHORT).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChooseSeatBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val filmObj = intent.getParcelableExtra<Film>("FILM_OBJ") ?: Film("Tidak diketahui", 50000)
        binding.tvFilmTerpilih.text = "Film: ${filmObj.judul}"

        binding.btnLanjut.setOnClickListener {
            val nama = binding.etNamaPemesan.text.toString()
            val jumlahStr = binding.etJumlahTiket.text.toString()

            if (nama.isEmpty()) {
                Toast.makeText(this, "Masukkan nama pemesan", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (jumlahStr.isEmpty()) {
                Toast.makeText(this, "Masukkan jumlah tiket", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val jumlah = jumlahStr.toInt()

            if (jumlah <= 0 || jumlah > 10) {
                Toast.makeText(this, "Jumlah tiket harus antara 1 sampai 10", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent(this, PaymentActivity::class.java)
            intent.putExtra("FILM_OBJ", filmObj)
            intent.putExtra("JUMLAH", jumlah)
            intent.putExtra("NAMA", nama)
            paymentLauncher.launch(intent)
        }
    }
}
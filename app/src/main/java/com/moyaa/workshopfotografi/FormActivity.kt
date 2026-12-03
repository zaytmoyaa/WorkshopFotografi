package com.moyaa.workshopfotografi
import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class FormActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form)

        val teksHasil: TextView = findViewById(R.id.teks_hasil)
        val tombolKembali: Button = findViewById(R.id.tombol_kembali)

        // Menerima String dan Integer dari MainActivity.
        val nama = intent.getStringExtra(MainActivity.EXTRA_NAMA)
        val usia = intent.getIntExtra(MainActivity.EXTRA_USIA, -1)

        if (nama.isNullOrBlank() || (usia < 0)) {
            Toast.makeText(this, R.string.toast_data_tidak_ditemukan, Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        teksHasil.text = getString(R.string.pesan_berhasil, nama, usia)
        tombolKembali.setOnClickListener { finish() }
    }
}

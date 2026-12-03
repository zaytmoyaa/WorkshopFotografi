package com.moyaa.workshopfotografi

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class MainActivity : Activity() {

    companion object {
        const val EXTRA_NAMA = "com.example.workshopfotografi.NAMA"
        const val EXTRA_USIA = "com.example.workshopfotografi.USIA"
    }

    private lateinit var inputNama: EditText
    private lateinit var inputUsia: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        inputNama = findViewById(R.id.input_nama)
        inputUsia = findViewById(R.id.input_usia)
        val tombolKirim: Button = findViewById(R.id.tombol_kirim)
        val tombolInfo: Button = findViewById(R.id.tombol_info)

        tombolKirim.setOnClickListener { kirimDataKeForm() }
        tombolInfo.setOnClickListener { bukaInfoEvent() }
    }

    private fun kirimDataKeForm() {
        val nama = inputNama.text.toString().trim()
        val usiaTeks = inputUsia.text.toString().trim()
        var dataValid = true

        if (nama.isEmpty()) {
            inputNama.error = getString(R.string.error_nama_kosong)
            dataValid = false
        }

        if (usiaTeks.isEmpty()) {
            inputUsia.error = getString(R.string.error_usia_kosong)
            dataValid = false
        }

        if (!dataValid) {
            Toast.makeText(this, R.string.toast_data_belum_lengkap, Toast.LENGTH_SHORT).show()
            return
        }

        val usia = try {
            usiaTeks.toInt()
        } catch (_: NumberFormatException) {
            inputUsia.error = getString(R.string.error_usia_tidak_valid)
            Toast.makeText(this, R.string.toast_usia_tidak_valid, Toast.LENGTH_SHORT).show()
            return
        }

        if (usia < 0) {
            inputUsia.error = getString(R.string.error_usia_negatif)
            Toast.makeText(this, R.string.toast_usia_tidak_valid, Toast.LENGTH_SHORT).show()
            return
        }

        // Explicit Intent: mengirim String nama dan Integer usia ke FormActivity.
        val intent = Intent(this@MainActivity, FormActivity::class.java).apply {
            putExtra(EXTRA_NAMA, nama)
            putExtra(EXTRA_USIA, usia)
        }
        startActivity(intent)
    }

    private fun bukaInfoEvent() {
        // Implicit Intent untuk membuka halaman Instagram bertema fotografi.
        val intent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse(getString(R.string.url_info_event))
        )

        try {
            startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(this, R.string.toast_browser_tidak_ada, Toast.LENGTH_SHORT).show()
        }
    }
}

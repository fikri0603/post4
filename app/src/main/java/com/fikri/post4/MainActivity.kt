package com.fikri.post4

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {

    private lateinit var editNama: EditText
    private lateinit var editNik: EditText
    private lateinit var editKecamatan: EditText
    private lateinit var editKabupaten: EditText
    private lateinit var editDesa: EditText
    private lateinit var editRT: EditText
    private lateinit var editRW: EditText
    private lateinit var radioGroupGender: RadioGroup
    private lateinit var spinnerStatus: Spinner
    private lateinit var spinnerStatusPernikahan: Spinner
    private lateinit var btnSimpan: MaterialButton
    private lateinit var btnReset: MaterialButton
    private lateinit var txtOutput: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inisialisasi semua komponen
        editNama = findViewById(R.id.editNama)
        editNik = findViewById(R.id.editNik)
        editKecamatan = findViewById(R.id.editKecamatan)
        editKabupaten = findViewById(R.id.editKabupaten)
        editDesa = findViewById(R.id.editDesa)
        editRT = findViewById(R.id.editRT)
        editRW = findViewById(R.id.editRW)
        radioGroupGender = findViewById(R.id.radioGroupGender)
        spinnerStatus = findViewById(R.id.spinnerStatus)
        spinnerStatusPernikahan = findViewById(R.id.spinnerStatusPernikahan)
        btnSimpan = findViewById(R.id.btnSimpan)
        btnReset = findViewById(R.id.btnReset)
        txtOutput = findViewById(R.id.txtOutput)

        // Adapter untuk Spinner Status Keluarga
        ArrayAdapter.createFromResource(
            this,
            R.array.status_keluarga_array,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinnerStatus.adapter = adapter
        }

        // Adapter untuk Spinner Status Pernikahan
        ArrayAdapter.createFromResource(
            this,
            R.array.status_pernikahan_array,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinnerStatusPernikahan.adapter = adapter
        }

        // Tombol Simpan
        btnSimpan.setOnClickListener {
            val nama = editNama.text.toString().trim()
            val nik = editNik.text.toString().trim()
            val kec = editKecamatan.text.toString().trim()
            val kab = editKabupaten.text.toString().trim()
            val desa = editDesa.text.toString().trim()
            val rt = editRT.text.toString().trim()
            val rw = editRW.text.toString().trim()
            val status = spinnerStatus.selectedItem.toString()
            val statusPernikahan = spinnerStatusPernikahan.selectedItem.toString()

            // Validasi agar tidak kosong
            if (nama.isEmpty() || nik.isEmpty()) {
                Toast.makeText(this, "Nama dan NIK wajib diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val selectedId = radioGroupGender.checkedRadioButtonId
            val rb = findViewById<RadioButton?>(selectedId)
            val gender = rb?.text?.toString() ?: "Belum dipilih"

            // Output tampil di bawah tombol reset
            val output = """
                === Data Tersimpan ===
                Nama: $nama
                NIK: $nik
                Kecamatan: $kec
                Kabupaten: $kab
                Desa: $desa
                RT/RW: $rt/$rw
                Jenis Kelamin: $gender
                Status Keluarga: $status
                Status Pernikahan: $statusPernikahan
            """.trimIndent()

            txtOutput.text = output
            Toast.makeText(this, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show()
        }

        // Tombol Reset
        btnReset.setOnClickListener {
            editNama.setText("")
            editNik.setText("")
            editKecamatan.setText("")
            editKabupaten.setText("")
            editDesa.setText("")
            editRT.setText("")
            editRW.setText("")
            radioGroupGender.clearCheck()
            spinnerStatus.setSelection(0)
            spinnerStatusPernikahan.setSelection(0)
            txtOutput.text = ""
            Toast.makeText(this, "Data telah direset", Toast.LENGTH_SHORT).show()
        }
    }
}

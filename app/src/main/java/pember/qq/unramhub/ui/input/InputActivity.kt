package pember.qq.unramhub.ui.input

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import pember.qq.unramhub.R
import pember.qq.unramhub.data.database.DatabaseHelper
import java.text.SimpleDateFormat
import java.util.*

class InputActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_input)

        db = DatabaseHelper(this)

        // Binding View
        val etTitle = findViewById<TextInputEditText>(R.id.etTitle)
        val etLocation = findViewById<TextInputEditText>(R.id.etLocation)
        val etDesc = findViewById<TextInputEditText>(R.id.etDesc)
        val actCategory = findViewById<AutoCompleteTextView>(R.id.actCategory)
        val btnSave = findViewById<Button>(R.id.btnSave)

        // Inisialisasi Dropdown Kategori
        val categories = arrayOf(
            "Kekerasan/Pelecehan",
            "Kerusakan Fasilitas",
            "Bencana Darurat",
            "Barang Hilang/Temuan",
            "Lainnya"
        )
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, categories)
        actCategory.setAdapter(adapter)

        btnSave.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val location = etLocation.text.toString().trim()
            val category = actCategory.text.toString().trim()
            val desc = etDesc.text.toString().trim()
            val date = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(Date())

            // Validasi Sederhana
            if (title.isEmpty() || desc.isEmpty() || category.isEmpty() || location.isEmpty()) {
                Toast.makeText(this, "Mohon lengkapi semua data", Toast.LENGTH_SHORT).show()
            } else {
                // Pastikan DatabaseHelper.insertReport sudah mendukung parameter category
                try {
                    db.insertReport(title, desc, location, date, category)
                    Toast.makeText(this, "Laporan berhasil dikirim!", Toast.LENGTH_SHORT).show()
                    finish() // Kembali ke halaman sebelumnya
                } catch (e: Exception) {
                    Toast.makeText(this, "Gagal menyimpan: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
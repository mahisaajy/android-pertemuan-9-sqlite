package id.ac.stmi.androidpertemuan9new

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SqliteEditContactActivity : AppCompatActivity() {

    private lateinit var dbHelper: DBHelper
    private var idKontak: Int = -1 // Default nilai jika gagal mendapat ID

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sqlite_edit_contact)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        dbHelper = DBHelper(this)

        val etNama = findViewById<EditText>(R.id.etEditNama)
        val etNoHp = findViewById<EditText>(R.id.etEditNoHp)
        val etEmail = findViewById<EditText>(R.id.etEditEmail)
        val etAlamat = findViewById<EditText>(R.id.etEditAlamat)
        val btnUpdate = findViewById<Button>(R.id.btnUpdate)
        val btnHapus = findViewById<Button>(R.id.btnHapus)

        // 1. Ambil ID yang dikirim dari SqliteActivity
        idKontak = intent.getIntExtra("ID_KONTAK", -1)

        // 2. Jika ID valid, ambil data dari database dan tampilkan di EditText
        if (idKontak != -1) {
            val cursor = dbHelper.ambilKontakBerdasarkanId(idKontak)
            if (cursor.moveToFirst()) {
                etNama.setText(cursor.getString(cursor.getColumnIndexOrThrow("nama")))
                etNoHp.setText(cursor.getString(cursor.getColumnIndexOrThrow("no_hp")))
                etEmail.setText(cursor.getString(cursor.getColumnIndexOrThrow("email")))
                etAlamat.setText(cursor.getString(cursor.getColumnIndexOrThrow("alamat")))
            }
            cursor.close()
        }

        // 3. Tombol Update
        btnUpdate.setOnClickListener {
            val nama = etNama.text.toString().trim()
            val noHp = etNoHp.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val alamat = etAlamat.text.toString().trim()

            if (nama.isEmpty() || noHp.isEmpty()) {
                Toast.makeText(this, "Nama dan Nomor HP wajib diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val sukses = dbHelper.updateKontak(idKontak, nama, noHp, email, alamat)
            if (sukses) {
                Toast.makeText(this, "Kontak diperbarui!", Toast.LENGTH_SHORT).show()
                finish() // Tutup halaman
            } else {
                Toast.makeText(this, "Gagal memperbarui.", Toast.LENGTH_SHORT).show()
            }
        }

        // 4. Tombol Hapus
        btnHapus.setOnClickListener {
            val sukses = dbHelper.hapusKontak(idKontak)
            if (sukses) {
                Toast.makeText(this, "Kontak dihapus!", Toast.LENGTH_SHORT).show()
                finish() // Tutup halaman
            } else {
                Toast.makeText(this, "Gagal menghapus.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
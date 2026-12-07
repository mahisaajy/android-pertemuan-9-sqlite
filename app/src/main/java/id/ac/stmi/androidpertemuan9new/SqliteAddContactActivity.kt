package id.ac.stmi.androidpertemuan9new

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SqliteAddContactActivity : AppCompatActivity() {

    private lateinit var dbHelper: DBHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sqlite_add_contact)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        dbHelper = DBHelper(this)

        val etNama = findViewById<EditText>(R.id.etNama)
        val etNoHp = findViewById<EditText>(R.id.etNoHp)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etAlamat = findViewById<EditText>(R.id.etAlamat)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)

        btnSimpan.setOnClickListener {
            val nama = etNama.text.toString().trim()
            val noHp = etNoHp.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val alamat = etAlamat.text.toString().trim()

            if (nama.isEmpty() || noHp.isEmpty()) {
                Toast.makeText(this, "Nama dan Nomor HP wajib diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val sukses = dbHelper.tambahKontak(nama, noHp, email, alamat)

            if (sukses) {
                Toast.makeText(this, "Kontak berhasil disimpan!", Toast.LENGTH_SHORT).show()
                // Tutup activity ini dan kembali ke SqliteActivity
                finish()
            } else {
                Toast.makeText(this, "Gagal menyimpan kontak.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
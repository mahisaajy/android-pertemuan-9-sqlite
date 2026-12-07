package id.ac.stmi.androidpertemuan9new

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RoomAddActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_room_add)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val database = MemberDatabase.getDatabase(this)

        val etNama = findViewById<EditText>(R.id.etNama)
        val etTelepon = findViewById<EditText>(R.id.etNoHp) // Anggap ID nya sama dengan sebelumnya
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etAlamat = findViewById<EditText>(R.id.etAlamat)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)

        btnSimpan.setOnClickListener {
            val nama = etNama.text.toString().trim()
            val telepon = etTelepon.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val alamat = etAlamat.text.toString().trim()

            if (nama.isEmpty() || telepon.isEmpty()) {
                Toast.makeText(this, "Nama dan Telepon wajib diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Proses Insert ke Room
            val memberBaru = Member(nama = nama, telepon = telepon, email = email, alamat = alamat)
            database.memberDao().insert(memberBaru)

            Toast.makeText(this, "Member disimpan!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
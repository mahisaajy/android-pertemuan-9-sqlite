package id.ac.stmi.androidpertemuan9new

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RoomEditActivity : AppCompatActivity() {

    private lateinit var database: MemberDatabase
    private lateinit var memberAktif: Member // Menyimpan data member yang sedang diedit

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_room_edit)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        database = MemberDatabase.getDatabase(this)

        val etNama = findViewById<EditText>(R.id.etEditNama)
        val etTelepon = findViewById<EditText>(R.id.etEditNoHp)
        val etEmail = findViewById<EditText>(R.id.etEditEmail)
        val etAlamat = findViewById<EditText>(R.id.etEditAlamat)
        val btnUpdate = findViewById<Button>(R.id.btnUpdate)
        val btnHapus = findViewById<Button>(R.id.btnHapus)

        val idMember = intent.getIntExtra("ID_MEMBER", -1)

        if (idMember != -1) {
            // Ambil data 1 member dari Room
            memberAktif = database.memberDao().getMemberById(idMember)

            etNama.setText(memberAktif.nama)
            etTelepon.setText(memberAktif.telepon)
            etEmail.setText(memberAktif.email)
            etAlamat.setText(memberAktif.alamat)
        }

        btnUpdate.setOnClickListener {
            val nama = etNama.text.toString().trim()
            val telepon = etTelepon.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val alamat = etAlamat.text.toString().trim()

            if (nama.isEmpty() || telepon.isEmpty()) return@setOnClickListener

            // Update ke Room (Gunakan copy untuk mengubah data dengan ID yang sama)
            val memberUpdate = memberAktif.copy(nama = nama, telepon = telepon, email = email, alamat = alamat)
            database.memberDao().update(memberUpdate)

            Toast.makeText(this, "Member diupdate!", Toast.LENGTH_SHORT).show()
            finish()
        }

        btnHapus.setOnClickListener {
            // Hapus dari Room
            database.memberDao().delete(memberAktif)
            Toast.makeText(this, "Member dihapus!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
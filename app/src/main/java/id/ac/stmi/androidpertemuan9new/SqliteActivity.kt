package id.ac.stmi.androidpertemuan9new

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SqliteActivity : AppCompatActivity() {

    private lateinit var dbHelper: DBHelper
    private lateinit var lvKontak: ListView
    private lateinit var adapter: ArrayAdapter<String>
    private var daftarKontak = ArrayList<String>()

    private var daftarId = ArrayList<Int>() // Tambahan: untuk menyimpan ID masing-masing kontak

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sqlite)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        dbHelper = DBHelper(this)
        lvKontak = findViewById(R.id.lvKontak)
        val btnTambahKontak = findViewById<Button>(R.id.btnTambahKontak)

        // Setup ListView Adapter
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, daftarKontak)
        lvKontak.adapter = adapter

        btnTambahKontak.setOnClickListener {
            val intent = Intent(this, SqliteAddContactActivity::class.java)
            startActivity(intent)
        }


        ////
        // Tambahan: Aksi ketika salah satu kontak di klik
        lvKontak.setOnItemClickListener { _, _, position, _ ->
            val idKontak = daftarId[position] // Ambil ID berdasarkan posisi yang diklik
            val intent = Intent(this, SqliteEditContactActivity::class.java)
            intent.putExtra("ID_KONTAK", idKontak) // Kirim ID ke halaman Edit
            startActivity(intent)
        }


    }

    // Menggunakan onResume agar daftar diperbarui saat kembali dari halaman tambah kontak
    override fun onResume() {
        super.onResume()
        muatDataKontak()
    }

    private fun muatDataKontak() {
        daftarKontak.clear()

        ////
        daftarId.clear() // Kosongkan daftar ID sebelum dimuat ulang
        ////

        val cursor = dbHelper.ambilSemuaKontak()

        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getInt(cursor.getColumnIndexOrThrow("id"))
                val nama = cursor.getString(cursor.getColumnIndexOrThrow("nama"))
                val noHp = cursor.getString(cursor.getColumnIndexOrThrow("no_hp"))

                ////
                daftarId.add(id) // Simpan ID
                ////

                daftarKontak.add("$nama - $noHp")
            } while (cursor.moveToNext())
        }
        cursor.close()
        adapter.notifyDataSetChanged()
    }
}
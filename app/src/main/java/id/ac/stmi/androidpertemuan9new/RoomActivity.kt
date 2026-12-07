package id.ac.stmi.androidpertemuan9new

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RoomActivity : AppCompatActivity() {

    private lateinit var database: MemberDatabase
    private lateinit var adapter: ArrayAdapter<String>
    private var daftarMember = ArrayList<String>()
    private var daftarId = ArrayList<Int>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_room)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        database = MemberDatabase.getDatabase(this)

        val btnTambahMember = findViewById<Button>(R.id.btnTambahMember)
        val lvMember = findViewById<ListView>(R.id.lvMember)

        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, daftarMember)
        lvMember.adapter = adapter

        btnTambahMember.setOnClickListener {
            startActivity(Intent(this, RoomAddActivity::class.java))
        }

        lvMember.setOnItemClickListener { _, _, position, _ ->
            val intent = Intent(this, RoomEditActivity::class.java)
            intent.putExtra("ID_MEMBER", daftarId[position])
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        muatDataMember()
    }

    private fun muatDataMember() {
        daftarMember.clear()
        daftarId.clear()

        // Mengambil data menggunakan Room DAO
        val members = database.memberDao().getAllMembers()

        for (member in members) {
            daftarId.add(member.id)
            daftarMember.add("${member.nama}\n${member.telepon}")
        }

        adapter.notifyDataSetChanged()
    }
}
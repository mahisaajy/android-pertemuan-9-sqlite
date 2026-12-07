package id.ac.stmi.androidpertemuan9new

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnSqlite = findViewById<Button>(R.id.btnSqlite)
        val btnRoom = findViewById<Button>(R.id.btnRoom)

        // Button 1: Fitur Database SQLite
        btnSqlite.setOnClickListener {
            startActivity(Intent(this, SqliteActivity::class.java))
        }

        // Button 2: Fitur Room Database
        btnRoom.setOnClickListener {
            startActivity(Intent(this, RoomActivity::class.java))
        }
    }
}
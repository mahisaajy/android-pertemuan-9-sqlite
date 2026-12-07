package id.ac.stmi.androidpertemuan9new

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context) : SQLiteOpenHelper(context, "contacts.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase?) {
        val createTable = ("CREATE TABLE contacts ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "nama TEXT, "
                + "no_hp TEXT, "
                + "email TEXT, "
                + "alamat TEXT)")
        db?.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS contacts")
        onCreate(db)
    }

    fun tambahKontak(nama: String, noHp: String, email: String, alamat: String): Boolean {
        val db = this.writableDatabase
        val cv = ContentValues()
        cv.put("nama", nama)
        cv.put("no_hp", noHp)
        cv.put("email", email)
        cv.put("alamat", alamat)

        val result = db.insert("contacts", null, cv)
        db.close()
        return result != -1L
    }

    fun ambilSemuaKontak(): Cursor {
        val db = this.readableDatabase
        return db.rawQuery("SELECT * FROM contacts", null)
    }


    ////


    // Mengambil 1 kontak berdasarkan ID untuk ditampilkan di form edit
    fun ambilKontakBerdasarkanId(id: Int): Cursor {
        val db = this.readableDatabase
        return db.rawQuery("SELECT * FROM contacts WHERE id = ?", arrayOf(id.toString()))
    }

    // Mengupdate data kontak
    fun updateKontak(id: Int, nama: String, noHp: String, email: String, alamat: String): Boolean {
        val db = this.writableDatabase
        val cv = ContentValues()
        cv.put("nama", nama)
        cv.put("no_hp", noHp)
        cv.put("email", email)
        cv.put("alamat", alamat)

        val result = db.update("contacts", cv, "id=?", arrayOf(id.toString()))
        return result > 0
    }

    // Menghapus data kontak
    fun hapusKontak(id: Int): Boolean {
        val db = this.writableDatabase
        val result = db.delete("contacts", "id=?", arrayOf(id.toString()))
        return result > 0
    }
}
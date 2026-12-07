package id.ac.stmi.androidpertemuan9new

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "member")
data class Member(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nama: String,
    val telepon: String,
    val email: String,
    val alamat: String
)
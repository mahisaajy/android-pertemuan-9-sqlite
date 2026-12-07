package id.ac.stmi.androidpertemuan9new

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Member::class], version = 1)
abstract class MemberDatabase : RoomDatabase() {
    abstract fun memberDao(): MemberDao

    companion object {
        @Volatile
        private var INSTANCE: MemberDatabase? = null

        fun getDatabase(context: Context): MemberDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    MemberDatabase::class.java,
                    "room_db"
                )
                    .allowMainThreadQueries() // Diaktifkan agar mudah dipelajari (tanpa coroutine)
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
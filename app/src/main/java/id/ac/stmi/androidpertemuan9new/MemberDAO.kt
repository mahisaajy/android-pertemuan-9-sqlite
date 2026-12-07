package id.ac.stmi.androidpertemuan9new

import androidx.room.*

@Dao
interface MemberDao {
    @Insert
    fun insert(member: Member)

    @Update
    fun update(member: Member)

    @Delete
    fun delete(member: Member)

    @Query("SELECT * FROM member")
    fun getAllMembers(): List<Member>

    @Query("SELECT * FROM member WHERE id = :id LIMIT 1")
    fun getMemberById(id: Int): Member
}
package com.example.challengeself.storage.Room_db1

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update


@Dao
interface userDao{

    @Query("SELECT * FROM user_table ORDER BY id ASC")
    fun readAllData(): LiveData<List<user>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addUser(user: user)

   @Delete
   suspend fun deleteUser(user: user)

   @Update
   suspend fun updateUser(user: user)
}
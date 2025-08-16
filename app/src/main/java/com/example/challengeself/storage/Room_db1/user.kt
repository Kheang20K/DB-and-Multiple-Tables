package com.example.challengeself.storage.Room_db1

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "user_table")
data class user(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val firstName: String,
    val lastName: String,
    val age: Int
)
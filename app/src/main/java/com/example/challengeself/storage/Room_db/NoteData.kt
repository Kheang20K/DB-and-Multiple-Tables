package com.example.challengeself.storage.Room_db

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "notes")
data class NoteData(
    @PrimaryKey(autoGenerate = true) val id : Int = 0,
    val title: String,
    val content: String
)

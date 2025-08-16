package com.example.challengeself.philipp_storage.entity

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity
data class Subject (
    @PrimaryKey(autoGenerate = false)
//    val SubjectName: String
    val subjectName: String

)
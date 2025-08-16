package com.example.challengeself.philipp_storage.entity.relations

import androidx.room.Embedded
import androidx.room.Relation
import com.example.challengeself.philipp_storage.entity.Director
import com.example.challengeself.philipp_storage.entity.School
import com.example.challengeself.philipp_storage.entity.Student

data class SchoolAndDirector(

    @Embedded val school: School,
    @Relation(
        parentColumn = "schoolName",
        entityColumn = "schoolName"
    )

    val director: Director,


)
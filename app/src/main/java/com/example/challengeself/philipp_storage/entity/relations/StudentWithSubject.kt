package com.example.challengeself.philipp_storage.entity.relations

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation
import com.example.challengeself.philipp_storage.entity.Student
import com.example.challengeself.philipp_storage.entity.Subject

data class StudentWithSubject(

    @Embedded val student: Student,
    @Relation(
        parentColumn = "studentName",
        entityColumn = "subjectName",
        associateBy = Junction(StudentSubjectCrossRef::class)
    )
    val subjects: List<Subject>

)

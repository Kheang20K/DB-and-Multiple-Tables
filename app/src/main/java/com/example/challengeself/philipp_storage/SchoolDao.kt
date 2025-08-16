package com.example.challengeself.philipp_storage

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.challengeself.philipp_storage.entity.Director
import com.example.challengeself.philipp_storage.entity.School
import com.example.challengeself.philipp_storage.entity.Student
import com.example.challengeself.philipp_storage.entity.Subject
import com.example.challengeself.philipp_storage.entity.relations.SchoolAndDirector
import com.example.challengeself.philipp_storage.entity.relations.SchoolWithStudent
import com.example.challengeself.philipp_storage.entity.relations.StudentSubjectCrossRef
import com.example.challengeself.philipp_storage.entity.relations.StudentWithSubject
import com.example.challengeself.philipp_storage.entity.relations.SubjectWithStudent

@Dao
interface SchoolDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSchool(school: School)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDirector(director: Director)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStudent(student: Student)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSubject(subject: Subject)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStudentSubjectCrossRef(crossRef: StudentSubjectCrossRef)

    @Transaction
    @Query("SELECT * FROM school WHERE schoolName = :schoolName")
    suspend fun getSchoolAndDirectorWithSchoolName(schoolName: String): List<SchoolAndDirector>


    @Transaction
    @Query("SELECT * FROM school WHERE schoolName = :schoolName")
    suspend fun getSchoolWithStudents(schoolName: String): List<SchoolWithStudent>

    @Transaction
    @Query("SELECT * FROM subject WHERE subjectName = :subjectName")
    suspend fun getStudentOfSubject(subjectName: String): List<SubjectWithStudent>

    @Transaction
    @Query("SELECT * FROM student WHERE studentName = :studentName")
    suspend fun getSubjectOfStudent(studentName: String): List<StudentWithSubject>
}
//    @Transaction
//    @Query("SELECT * FROM studentsubjectcrossref WHERE studentName = :studentName")
//    suspend fun getSubjectOfStudent(studentName: String): List<StudentWithSubject>
//
//}
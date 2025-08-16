package com.example.challengeself.philipp_storage

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import com.example.challengeself.philipp_storage.entity.Director
import com.example.challengeself.philipp_storage.entity.School
import com.example.challengeself.philipp_storage.entity.Student
import com.example.challengeself.philipp_storage.entity.Subject
import com.example.challengeself.philipp_storage.entity.relations.StudentSubjectCrossRef

@Composable
fun MultipleTable(){





}
@Composable
fun AllData(){
    val dao = SchoolDataBase.getInstance(LocalContext.current).schoolDao

    val director = listOf(
        Director("Mike Litoris", "Jake Wharton School"),
        Director("Jack Goff", "Kotlin School"),
        Director("Chris P. Chicken", "JetBrains School")
    )
    val school = listOf(
        School("Jake Wharton School"),
        School("Kotlin School"),
        School("JetBrains School")
    )

    val subject = listOf(
        Subject("Dating for programmers"),
        Subject("Avoiding depression"),
        Subject("Bug Fix Meditation"),
        Subject("Logcat for Newbies"),
        Subject("How to use Google")
    )

    val student = listOf(
        Student("Beff Jezos", 2, "Kotlin School"),
        Student("Mark Suckerberg", 5, "Jake Wharton School"),
        Student("Gill Bates", 8, "Kotlin School"),
        Student("Donny Jepp", 1, "Kotlin School"),
        Student("Hom Tanks", 2, "JetBrains School")
    )

    val studentSubjectRelation = listOf(
        StudentSubjectCrossRef( "Beff Jezos", "Dating for programmers"),
        StudentSubjectCrossRef( "Ako Bee", "Avoiding depression"),
        StudentSubjectCrossRef( "DD Tom", "Bug Fix Meditation"),
        StudentSubjectCrossRef( "Ado Botton", "Logcat for Newbies"),
        StudentSubjectCrossRef( "Beff Jezos", "Logcats for Newbies"),

        )

    LaunchedEffect(Unit) {
        director.forEach { dao.insertDirector(it) }
        school.forEach { dao.insertSchool(it) }
        subject.forEach { dao.insertSubject(it) }
        student.forEach { dao.insertStudent(it) }
        studentSubjectRelation.forEach { dao.insertStudentSubjectCrossRef(it) }

    }

}

